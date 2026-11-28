package bi.cefore.rusi.rh.service;

import bi.cefore.rusi.audit.service.AuditService;
import bi.cefore.rusi.referentiel.service.ParametreService;
import bi.cefore.rusi.security.authorization.DataScopeService;
import bi.cefore.rusi.shared.context.RequestContext;
import bi.cefore.rusi.shared.event.EventPublisher;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.util.DateUtils;
import bi.cefore.rusi.shared.util.MoneyUtils;
import bi.cefore.rusi.shared.util.SecurityUtils;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Date;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Ressources humaines : congés (soldes annuels, circuit de demande), prêts au personnel (échéancier),
 * fiche synthétique de l'employé et effectifs.
 */
@Service
public class RhOperationService {

    private final JdbcTemplate jdbc;
    private final ParametreService parametres;
    private final AuditService audit;
    private final DataScopeService scope;
    private final RequestContext ctx;
    private final EventPublisher events;

    public RhOperationService(JdbcTemplate jdbc, ParametreService parametres, AuditService audit, DataScopeService scope, RequestContext ctx, EventPublisher events) {
        this.jdbc = jdbc;
        this.parametres = parametres;
        this.audit = audit;
        this.scope = scope;
        this.ctx = ctx;
        this.events = events;
    }

    @Transactional
    public int initialiserSoldesConges(int annee) {
        Long entite = ctx.entiteId();
        scope.verifierEntite(entite);
        BigDecimal acquis = BigDecimal.valueOf(parametres.entier(entite, "JOURS_CONGE_ANNUEL", 20));
        int n = 0;
        for (Map<String, Object> e : jdbc.queryForList("SELECT id FROM employes WHERE entite_id = ? AND statut IN ('ACTIF','EN_CONGE') AND deleted_at IS NULL", entite)) {
            Long emp = ((Number) e.get("id")).longValue();
            Long existe = jdbc.queryForObject("SELECT COUNT(*) FROM conges WHERE employe_id = ? AND annee = ? AND type_conge = 'ANNUEL' AND deleted_at IS NULL",
                    Long.class, emp, annee);
            if (existe != null && existe > 0) {
                continue;
            }
            BigDecimal report = MoneyUtils.nz(jdbc.queryForList("SELECT jours_restants FROM conges WHERE employe_id = ? AND annee = ? AND type_conge = 'ANNUEL' "
                    + "AND deleted_at IS NULL", BigDecimal.class, emp, annee - 1).stream().findFirst().orElse(BigDecimal.ZERO));
            jdbc.update("INSERT INTO conges (entite_id, employe_id, annee, type_conge, solde_initial, jours_acquis, jours_pris, jours_reportes, jours_restants, "
                    + "date_derniere_maj, created_at) VALUES (?,?,?,'ANNUEL',?,?,0,?,?,NOW(),NOW())", entite, emp, annee, report, acquis, report, report.add(acquis));
            n++;
        }
        return n;
    }

    @Transactional
    public Map<String, Object> soumettreConge(Long demandeId) {
        Map<String, Object> d = demande(demandeId);
        statut(d, "BROUILLON", "REJETEE");
        LocalDate debut = ((Date) d.get("date_debut")).toLocalDate();
        LocalDate fin = ((Date) d.get("date_fin")).toLocalDate();
        if (fin.isBefore(debut)) {
            throw new BusinessException("CONGE", "La date de fin précède la date de début.");
        }
        BigDecimal jours = d.get("nombre_jours") == null || ((BigDecimal) d.get("nombre_jours")).signum() == 0
                ? BigDecimal.valueOf(DateUtils.joursOuvres(debut, fin)) : (BigDecimal) d.get("nombre_jours");
        Long chevauche = jdbc.queryForObject("SELECT COUNT(*) FROM demandes_conges WHERE employe_id = ? AND id <> ? AND statut IN ('SOUMISE','APPROUVEE') "
                + "AND date_debut <= ? AND date_fin >= ? AND deleted_at IS NULL", Long.class, d.get("employe_id"), demandeId, fin, debut);
        if (chevauche != null && chevauche > 0) {
            throw new BusinessException("CONGE", "Cette période chevauche une autre demande de congé.");
        }
        if ("ANNUEL".equals(d.get("type_conge"))) {
            BigDecimal solde = solde(((Number) d.get("employe_id")).longValue(), debut.getYear());
            if (solde.compareTo(jours) < 0) {
                throw new BusinessException("SOLDE_CONGE", "Solde de congés insuffisant : " + solde.toPlainString() + " jour(s) disponibles.");
            }
        }
        jdbc.update("UPDATE demandes_conges SET statut = 'SOUMISE', nombre_jours = ?, soumis_le = NOW(), updated_at = NOW() WHERE id = ?", jours, demandeId);
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("nombreJours", jours);
        return r;
    }

    @Transactional
    public void approuverConge(Long demandeId) {
        Map<String, Object> d = demande(demandeId);
        statut(d, "SOUMISE");
        Long emp = ((Number) d.get("employe_id")).longValue();
        LocalDate debut = ((Date) d.get("date_debut")).toLocalDate();
        BigDecimal jours = (BigDecimal) d.get("nombre_jours");
        String type = String.valueOf(d.get("type_conge"));
        List<Long> c = jdbc.queryForList("SELECT id FROM conges WHERE employe_id = ? AND annee = ? AND type_conge = ? AND deleted_at IS NULL", Long.class, emp,
                debut.getYear(), type);
        Long congeId;
        if (c.isEmpty()) {
            jdbc.update("INSERT INTO conges (entite_id, employe_id, annee, type_conge, solde_initial, jours_acquis, jours_pris, jours_reportes, jours_restants, "
                    + "date_derniere_maj, created_at) VALUES (?,?,?,?,0,0,0,0,0,NOW(),NOW())", d.get("entite_id"), emp, debut.getYear(), type);
            congeId = jdbc.queryForObject("SELECT MAX(id) FROM conges WHERE employe_id = ?", Long.class, emp);
        } else {
            congeId = c.get(0);
        }
        jdbc.update("UPDATE conges SET jours_pris = jours_pris + ?, jours_restants = jours_restants - ?, date_derniere_maj = NOW(), updated_at = NOW() WHERE id = ?",
                jours, jours, congeId);
        jdbc.update("UPDATE demandes_conges SET statut = 'APPROUVEE', conge_id = ?, approuve_par = ?, date_approbation = NOW(), updated_at = NOW() WHERE id = ?",
                congeId, SecurityUtils.utilisateurIdCourant(), demandeId);
        notifierEmploye(emp, ((Number) d.get("entite_id")).longValue(), "Congé approuvé", "Votre demande de congé du " + d.get("date_debut") + " au "
                + d.get("date_fin") + " est approuvée.");
        audit.action("rh", "demandes_conges", demandeId, ((Number) d.get("entite_id")).longValue(), "APPROBATION", "Congé approuvé (" + jours + " j)");
    }

    @Transactional
    public void rejeterConge(Long demandeId, String motif) {
        Map<String, Object> d = demande(demandeId);
        statut(d, "SOUMISE");
        jdbc.update("UPDATE demandes_conges SET statut = 'REJETEE', motif_rejet = ?, approuve_par = ?, date_approbation = NOW(), updated_at = NOW() WHERE id = ?",
                motif, SecurityUtils.utilisateurIdCourant(), demandeId);
        notifierEmploye(((Number) d.get("employe_id")).longValue(), ((Number) d.get("entite_id")).longValue(), "Congé refusé",
                "Votre demande de congé a été refusée : " + motif);
    }

    public BigDecimal solde(Long employeId, int annee) {
        return MoneyUtils.nz(jdbc.queryForList("SELECT jours_restants FROM conges WHERE employe_id = ? AND annee = ? AND type_conge = 'ANNUEL' AND deleted_at IS NULL",
                BigDecimal.class, employeId, annee).stream().findFirst().orElse(BigDecimal.ZERO));
    }

    /** Accord d'un prêt au personnel et génération de l'échéancier à annuités constantes. */
    @Transactional
    public Map<String, Object> accorderPret(Long pretId, BigDecimal montantAccorde, LocalDate premiereEcheance) {
        Map<String, Object> p = jdbc.queryForMap("SELECT * FROM prets_personnel WHERE id = ?", pretId);
        scope.verifierEntite(((Number) p.get("entite_id")).longValue());
        if (!"DEMANDE".equals(p.get("statut"))) {
            throw new BusinessException("PRET", "Le prêt a déjà été traité.");
        }
        BigDecimal capital = montantAccorde != null ? montantAccorde : (BigDecimal) p.get("montant_demande");
        int n = ((Number) p.get("nombre_echeances")).intValue();
        BigDecimal tauxAnnuel = MoneyUtils.nz((BigDecimal) p.get("taux_interet"));
        BigDecimal i = tauxAnnuel.divide(BigDecimal.valueOf(1200), 10, RoundingMode.HALF_UP);
        BigDecimal annuite;
        if (i.signum() == 0) {
            annuite = capital.divide(BigDecimal.valueOf(n), 0, RoundingMode.HALF_UP);
        } else {
            double ii = i.doubleValue();
            annuite = BigDecimal.valueOf(capital.doubleValue() * ii / (1 - Math.pow(1 + ii, -n))).setScale(0, RoundingMode.HALF_UP);
        }
        LocalDate d = premiereEcheance != null ? premiereEcheance : LocalDate.now().plusMonths(1).withDayOfMonth(28);
        BigDecimal restant = capital;
        BigDecimal interets = BigDecimal.ZERO;
        jdbc.update("DELETE FROM remboursements_prets WHERE pret_id = ?", pretId);
        for (int k = 1; k <= n; k++) {
            BigDecimal interet = restant.multiply(i).setScale(0, RoundingMode.HALF_UP);
            BigDecimal cap = k == n ? restant : annuite.subtract(interet).min(restant);
            restant = restant.subtract(cap);
            interets = interets.add(interet);
            jdbc.update("INSERT INTO remboursements_prets (entite_id, pret_id, numero_echeance, date_echeance, montant_capital, montant_interet, montant_paye, "
                    + "solde_restant, statut, created_at) VALUES (?,?,?,?,?,?,0,?,'A_PAYER',NOW())", p.get("entite_id"), pretId, k, d, cap, interet, restant);
            d = d.plusMonths(1);
        }
        jdbc.update("UPDATE prets_personnel SET statut = 'APPROUVE', montant_accorde = ?, montant_interets = ?, montant_total = ?, date_accord = CURDATE(), "
                + "date_premiere_echeance = ?, approuve_par = ?, updated_at = NOW() WHERE id = ?", capital, interets, capital.add(interets),
                premiereEcheance != null ? premiereEcheance : LocalDate.now().plusMonths(1).withDayOfMonth(28), SecurityUtils.utilisateurIdCourant(), pretId);
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("mensualite", annuite);
        r.put("totalInterets", interets);
        r.put("echeances", n);
        return r;
    }

    public Map<String, Object> ficheEmploye(Long employeId) {
        Map<String, Object> e = jdbc.queryForMap("SELECT e.*, cp.libelle AS categorie, fp.libelle AS fonction FROM employes e "
                + "LEFT JOIN categories_personnel cp ON cp.id = e.categorie_personnel_id LEFT JOIN fonctions_personnel fp ON fp.id = e.fonction_personnel_id WHERE e.id = ?", employeId);
        scope.verifierEntite(((Number) e.get("entite_id")).longValue());
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("employe", e);
        r.put("contratActif", jdbc.queryForList("SELECT c.*, t.libelle AS type_contrat FROM contrats_travail c JOIN types_contrats t ON t.id = c.type_contrat_id "
                + "WHERE c.employe_id = ? AND c.statut = 'ACTIF' AND c.deleted_at IS NULL ORDER BY c.date_debut DESC LIMIT 1", employeId).stream().findFirst().orElse(null));
        r.put("salaireActuel", jdbc.queryForList("SELECT nouveau_salaire_base FROM historique_remunerations WHERE employe_id = ? AND date_effet <= CURDATE() "
                + "AND deleted_at IS NULL ORDER BY date_effet DESC LIMIT 1", BigDecimal.class, employeId).stream().findFirst().orElse(null));
        r.put("historiqueRemunerations", jdbc.queryForList("SELECT * FROM historique_remunerations WHERE employe_id = ? AND deleted_at IS NULL ORDER BY date_effet DESC", employeId));
        r.put("affectation", jdbc.queryForList("SELECT a.*, s.nom AS service, p.libelle AS poste FROM affectations_personnel a JOIN services s ON s.id = a.service_id "
                + "LEFT JOIN postes p ON p.id = a.poste_id WHERE a.employe_id = ? AND (a.date_fin IS NULL OR a.date_fin >= CURDATE()) AND a.deleted_at IS NULL "
                + "ORDER BY a.date_debut DESC LIMIT 1", employeId).stream().findFirst().orElse(null));
        r.put("conges", jdbc.queryForList("SELECT * FROM conges WHERE employe_id = ? AND deleted_at IS NULL ORDER BY annee DESC", employeId));
        r.put("derniersBulletins", jdbc.queryForList("SELECT b.id, b.numero_bulletin, p.libelle AS periode, b.salaire_brut, b.salaire_net, b.statut FROM bulletins_paie b "
                + "JOIN periodes_paie p ON p.id = b.periode_paie_id WHERE b.employe_id = ? ORDER BY p.annee DESC, p.mois DESC LIMIT 12", employeId));
        return r;
    }

    public Map<String, Object> effectifs() {
        Long entite = ctx.entiteId();
        scope.verifierEntite(entite);
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("parStatut", jdbc.queryForList("SELECT statut, COUNT(*) AS nombre FROM employes WHERE entite_id = ? AND deleted_at IS NULL GROUP BY statut", entite));
        r.put("parCategorie", jdbc.queryForList("SELECT COALESCE(cp.libelle, 'Non classé') AS categorie, COUNT(*) AS nombre FROM employes e "
                + "LEFT JOIN categories_personnel cp ON cp.id = e.categorie_personnel_id WHERE e.entite_id = ? AND e.deleted_at IS NULL AND e.statut <> 'SORTI' "
                + "GROUP BY COALESCE(cp.libelle, 'Non classé')", entite));
        r.put("parSexe", jdbc.queryForList("SELECT COALESCE(sexe, 'N/R') AS sexe, COUNT(*) AS nombre FROM employes WHERE entite_id = ? AND deleted_at IS NULL "
                + "AND statut <> 'SORTI' GROUP BY COALESCE(sexe, 'N/R')", entite));
        r.put("contratsAEcheance", jdbc.queryForList("SELECT c.numero_contrat, c.date_fin, e.matricule, e.nom, e.prenom FROM contrats_travail c JOIN employes e "
                + "ON e.id = c.employe_id WHERE c.entite_id = ? AND c.statut = 'ACTIF' AND c.date_fin BETWEEN CURDATE() AND DATE_ADD(CURDATE(), INTERVAL 60 DAY) "
                + "AND c.deleted_at IS NULL ORDER BY c.date_fin", entite));
        r.put("congesEnCours", jdbc.queryForList("SELECT d.date_debut, d.date_fin, d.type_conge, e.nom, e.prenom FROM demandes_conges d JOIN employes e ON e.id = d.employe_id "
                + "WHERE d.entite_id = ? AND d.statut = 'APPROUVEE' AND CURDATE() BETWEEN d.date_debut AND d.date_fin AND d.deleted_at IS NULL", entite));
        return r;
    }

    private void notifierEmploye(Long employeId, Long entite, String titre, String message) {
        List<Long> u = jdbc.queryForList("SELECT utilisateur_id FROM employes WHERE id = ? AND utilisateur_id IS NOT NULL", Long.class, employeId);
        if (!u.isEmpty()) {
            events.notifier(u.get(0), entite, "INFO", titre, message, "/rh/demandes-conges");
        }
    }

    private Map<String, Object> demande(Long id) {
        List<Map<String, Object>> rs = jdbc.queryForList("SELECT * FROM demandes_conges WHERE id = ? AND deleted_at IS NULL", id);
        if (rs.isEmpty()) {
            throw new BusinessException("CONGE", "Demande de congé introuvable.");
        }
        scope.verifierEntite(((Number) rs.get(0).get("entite_id")).longValue());
        return rs.get(0);
    }

    private static void statut(Map<String, Object> row, String... ok) {
        String s = String.valueOf(row.get("statut"));
        for (String o : ok) {
            if (o.equals(s)) {
                return;
            }
        }
        throw new BusinessException("STATUT_INVALIDE", "Opération impossible au statut « " + s + " ».");
    }
}
