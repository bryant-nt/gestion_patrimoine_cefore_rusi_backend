package bi.cefore.rusi.notification.service;

import bi.cefore.rusi.shared.event.EventPublisher;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Vérification périodique des règles d'alerte (budget, contrats, stocks, avances, erreurs applicatives) :
 * création des alertes et notification des utilisateurs habilités, sans doublon tant que l'alerte n'est pas traitée.
 */
@Service
public class AlerteScheduler {

    private static final Logger LOG = LoggerFactory.getLogger(AlerteScheduler.class);
    private final JdbcTemplate jdbc;
    private final EventPublisher events;

    public AlerteScheduler(JdbcTemplate jdbc, EventPublisher events) {
        this.jdbc = jdbc;
        this.events = events;
    }

    @Scheduled(cron = "0 15 6 * * *")
    @Transactional
    public void quotidien() {
        for (Map<String, Object> r : regles()) {
            try {
                switch (String.valueOf(r.get("code"))) {
                    case "BUDGET_SEUIL":
                        budget(r);
                        break;
                    case "CONTRAT_ECHEANCE":
                        contrats(r);
                        break;
                    case "STOCK_SEUIL":
                        stocks(r);
                        break;
                    case "AVANCE_ECHEANCE":
                        avances(r);
                        break;
                    default:
                        break;
                }
            } catch (RuntimeException e) {
                LOG.warn("Règle d'alerte {} : {}", r.get("code"), e.getMessage());
            }
        }
    }

    @Scheduled(cron = "0 0 * * * *")
    @Transactional
    public void horaire() {
        for (Map<String, Object> r : regles()) {
            if (!"ERREURS_APPLICATIVES".equals(r.get("code"))) {
                continue;
            }
            Long n = jdbc.queryForObject("SELECT COUNT(*) FROM journaux_applicatifs WHERE niveau IN ('ERROR','FATAL') AND date_evenement >= DATE_SUB(NOW(), INTERVAL 1 HOUR)",
                    Long.class);
            BigDecimal seuil = r.get("seuil_valeur") == null ? BigDecimal.valueOf(20) : (BigDecimal) r.get("seuil_valeur");
            if (n != null && n >= seuil.longValue()) {
                creer(r, null, "journaux_applicatifs", null, "Erreurs applicatives", n + " erreurs applicatives sur la dernière heure", "JOURNAUX_APPLICATIFS_CONSULTER");
            }
        }
    }

    private List<Map<String, Object>> regles() {
        return jdbc.queryForList("SELECT * FROM regles_alertes WHERE est_active = TRUE AND deleted_at IS NULL AND (date_fin IS NULL OR date_fin >= NOW())");
    }

    private void budget(Map<String, Object> r) {
        BigDecimal seuil = r.get("seuil_valeur") == null ? BigDecimal.valueOf(90) : (BigDecimal) r.get("seuil_valeur");
        for (Map<String, Object> l : jdbc.queryForList("SELECT * FROM v_execution_budgetaire WHERE taux_engagement >= ?", seuil)) {
            creer(r, ((Number) l.get("entite_id")).longValue(), "lignes_budgetaires", ((Number) l.get("ligne_budgetaire_id")).longValue(),
                    "Ligne budgétaire " + l.get("code") + " engagée à " + l.get("taux_engagement") + " %",
                    "La ligne « " + l.get("libelle") + " » a atteint " + l.get("taux_engagement") + " % d'engagement.", "BUDGET_EXECUTION_CONSULTER");
        }
    }

    private void contrats(Map<String, Object> r) {
        int jours = r.get("seuil_valeur") == null ? 30 : ((BigDecimal) r.get("seuil_valeur")).intValue();
        for (Map<String, Object> c : jdbc.queryForList("SELECT c.id, c.entite_id, c.numero_contrat, c.date_fin, e.nom, e.prenom FROM contrats_travail c "
                + "JOIN employes e ON e.id = c.employe_id WHERE c.statut = 'ACTIF' AND c.date_fin BETWEEN CURDATE() AND DATE_ADD(CURDATE(), INTERVAL ? DAY) "
                + "AND c.deleted_at IS NULL", jours)) {
            creer(r, ((Number) c.get("entite_id")).longValue(), "contrats_travail", ((Number) c.get("id")).longValue(),
                    "Contrat " + c.get("numero_contrat") + " à échéance", "Le contrat de " + c.get("prenom") + " " + c.get("nom") + " expire le " + c.get("date_fin") + ".",
                    "CONTRATS_TRAVAIL_CONSULTER");
        }
    }

    private void stocks(Map<String, Object> r) {
        for (Map<String, Object> a : jdbc.queryForList("SELECT a.id, a.entite_id, a.code, a.designation, a.stock_minimum, "
                + "(SELECT COALESCE(SUM(CASE WHEN m.type_mouvement IN ('ENTREE','RETOUR','AJUSTEMENT_PLUS') THEN l.quantite "
                + "WHEN m.type_mouvement IN ('SORTIE','AJUSTEMENT_MOINS') THEN -l.quantite ELSE 0 END),0) FROM mouvements_stock_lignes l "
                + "JOIN mouvements_stock m ON m.id = l.mouvement_stock_id WHERE l.article_id = a.id AND m.statut = 'VALIDE') AS quantite "
                + "FROM articles a WHERE a.est_stockable = TRUE AND a.stock_minimum > 0 AND a.deleted_at IS NULL")) {
            if (((BigDecimal) a.get("quantite")).compareTo((BigDecimal) a.get("stock_minimum")) <= 0) {
                creer(r, ((Number) a.get("entite_id")).longValue(), "articles", ((Number) a.get("id")).longValue(), "Stock bas : " + a.get("designation"),
                        "Quantité " + a.get("quantite") + " ≤ minimum " + a.get("stock_minimum") + ".", "ARTICLES_CONSULTER");
            }
        }
    }

    private void avances(Map<String, Object> r) {
        for (Map<String, Object> a : jdbc.queryForList("SELECT id, entite_id, numero_avance, objet FROM avances WHERE statut = 'VALIDEE' AND date_echeance_justification < CURDATE() "
                + "AND montant_justifie + montant_rembourse < montant_accorde AND deleted_at IS NULL")) {
            creer(r, ((Number) a.get("entite_id")).longValue(), "avances", ((Number) a.get("id")).longValue(), "Avance " + a.get("numero_avance") + " non justifiée",
                    "L'avance « " + a.get("objet") + " » a dépassé sa date de justification.", "AVANCES_CONSULTER");
        }
    }

    private void creer(Map<String, Object> regle, Long entite, String table, Long id, String titre, String message, String permission) {
        Long existe = jdbc.queryForObject("SELECT COUNT(*) FROM alertes WHERE regle_alerte_id = ? AND table_source = ? AND "
                + (id == null ? "enregistrement_id IS NULL" : "enregistrement_id = " + id.longValue())
                + " AND statut IN ('NOUVELLE','EN_COURS') AND date_generation >= DATE_SUB(NOW(), INTERVAL 1 DAY)", Long.class, regle.get("id"), table);
        if (existe != null && existe > 0) {
            return;
        }
        jdbc.update("INSERT INTO alertes (entite_id, regle_alerte_id, code_alerte, titre, message, module_source, table_source, enregistrement_id, niveau_gravite, statut, "
                + "date_generation, created_at) VALUES (?,?,?,?,?,?,?,?,?,'NOUVELLE',NOW(),NOW())", entite, regle.get("id"), regle.get("code"),
                titre.length() > 200 ? titre.substring(0, 200) : titre, message, regle.get("module"), table, id, regle.get("niveau_gravite"));
        for (Long u : jdbc.queryForList("SELECT DISTINCT ur.utilisateur_id FROM utilisateur_roles ur JOIN role_permissions rp ON rp.role_id = ur.role_id "
                + "JOIN permissions p ON p.id = rp.permission_id WHERE (p.code = ? OR ur.role_id = 1) AND ur.deleted_at IS NULL "
                + "AND (ur.entite_id IS NULL OR ur.entite_id = ?)", Long.class, permission, entite)) {
            events.notifier(u, entite, "AVERTISSEMENT", titre, message, "/notification/alertes");
        }
    }
}
