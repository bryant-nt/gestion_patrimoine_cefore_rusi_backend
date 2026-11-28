package bi.cefore.rusi.reporting.service;

import bi.cefore.rusi.security.authorization.DataScopeService;
import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.context.RequestContext;
import bi.cefore.rusi.shared.util.SecurityUtils;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

/**
 * Tableau de bord de direction : indicateurs clés et séries statistiques par domaine, filtrés selon les
 * permissions de l'utilisateur, l'entité et l'exercice sélectionnés.
 */
@Service
public class DashboardService {

    private static final Logger LOG = LoggerFactory.getLogger(DashboardService.class);
    private final JdbcTemplate jdbc;
    private final RequestContext ctx;
    private final DataScopeService scope;
    private final PermissionChecker perm;

    public DashboardService(JdbcTemplate jdbc, RequestContext ctx, DataScopeService scope, PermissionChecker perm) {
        this.jdbc = jdbc;
        this.ctx = ctx;
        this.scope = scope;
        this.perm = perm;
    }

    public Map<String, Object> tableauDeBord() {
        Long e = ctx.entiteId();
        scope.verifierEntite(e);
        Long exC = ctx.exerciceComptableId();
        Long exB = ctx.exerciceBudgetaireId();
        Map<String, Object> r = new LinkedHashMap<>();
        Map<String, Object> kpi = new LinkedHashMap<>();
        r.put("kpi", kpi);
        if (perm.a("PIECES_COMPTABLES_CONSULTER") || perm.a("COMPTABILITE_ETATS_CONSULTER")) {
            bloc(kpi, "resultat", () -> jdbc.queryForObject("SELECT COALESCE(SUM(CASE WHEN classe = '7' THEN credit - debit WHEN classe = '6' THEN credit - debit ELSE 0 END),0) "
                    + "FROM v_grand_livre WHERE entite_id = ?" + (exC == null ? "" : " AND exercice_comptable_id = " + exC.longValue()), BigDecimal.class, e));
            bloc(kpi, "produits", () -> jdbc.queryForObject("SELECT COALESCE(SUM(credit - debit),0) FROM v_grand_livre WHERE classe = '7' AND entite_id = ?"
                    + (exC == null ? "" : " AND exercice_comptable_id = " + exC.longValue()), BigDecimal.class, e));
            bloc(kpi, "charges", () -> jdbc.queryForObject("SELECT COALESCE(SUM(debit - credit),0) FROM v_grand_livre WHERE classe = '6' AND entite_id = ?"
                    + (exC == null ? "" : " AND exercice_comptable_id = " + exC.longValue()), BigDecimal.class, e));
            bloc(kpi, "piecesEnAttente", () -> jdbc.queryForObject("SELECT COUNT(*) FROM pieces_comptables WHERE entite_id = ? AND deleted_at IS NULL "
                    + "AND statut IN ('BROUILLON','SOUMISE','CONTROLEE','APPROUVEE')", Long.class, e));
            bloc(r, "chargesProduitsParMois", () -> jdbc.queryForList("SELECT DATE_FORMAT(date_comptable, '%Y-%m') AS mois, "
                    + "SUM(CASE WHEN classe = '6' THEN debit - credit ELSE 0 END) AS charges, SUM(CASE WHEN classe = '7' THEN credit - debit ELSE 0 END) AS produits "
                    + "FROM v_grand_livre WHERE entite_id = ?" + (exC == null ? " AND date_comptable >= DATE_SUB(CURDATE(), INTERVAL 12 MONTH)" : " AND exercice_comptable_id = " + exC.longValue())
                    + " GROUP BY DATE_FORMAT(date_comptable, '%Y-%m') ORDER BY mois", e));
            bloc(r, "repartitionCharges", () -> jdbc.queryForList("SELECT LEFT(v.numero_compte, 2) AS racine, MAX(c.libelle) AS libelle, SUM(v.debit - v.credit) AS montant "
                    + "FROM v_grand_livre v LEFT JOIN comptes_comptables c ON c.numero_compte = LEFT(v.numero_compte, 2) WHERE v.classe = '6' AND v.entite_id = ?"
                    + (exC == null ? "" : " AND v.exercice_comptable_id = " + exC.longValue()) + " GROUP BY LEFT(v.numero_compte, 2) ORDER BY montant DESC", e));
        }
        if (perm.a("MOUVEMENTS_TRESORERIE_CONSULTER") || perm.a("PAIEMENTS_CONSULTER")) {
            bloc(kpi, "tresorerie", () -> {
                BigDecimal b = jdbc.queryForObject("SELECT COALESCE(SUM(solde_initial),0) FROM comptes_bancaires WHERE entite_id = ? AND deleted_at IS NULL", BigDecimal.class, e);
                BigDecimal c = jdbc.queryForObject("SELECT COALESCE(SUM(solde_initial),0) FROM caisses WHERE (entite_id = ? OR entite_id IS NULL) AND deleted_at IS NULL",
                        BigDecimal.class, e);
                BigDecimal m = jdbc.queryForObject("SELECT COALESCE(SUM(CASE WHEN sens = 'ENTREE' THEN montant ELSE -montant END),0) FROM mouvements_tresorerie "
                        + "WHERE entite_id = ? AND statut <> 'ANNULE' AND deleted_at IS NULL", BigDecimal.class, e);
                return b.add(c).add(m);
            });
            bloc(kpi, "ordresAPayer", () -> jdbc.queryForObject("SELECT COALESCE(SUM(montant),0) FROM ordres_paiement WHERE entite_id = ? AND statut IN ('BROUILLON','AUTORISE') "
                    + "AND deleted_at IS NULL", BigDecimal.class, e));
            bloc(r, "fluxTresorerie", () -> jdbc.queryForList("SELECT DATE_FORMAT(date_mouvement, '%Y-%m') AS mois, SUM(CASE WHEN sens = 'ENTREE' THEN montant ELSE 0 END) AS entrees, "
                    + "SUM(CASE WHEN sens = 'SORTIE' THEN montant ELSE 0 END) AS sorties FROM mouvements_tresorerie WHERE entite_id = ? AND statut <> 'ANNULE' "
                    + "AND date_mouvement >= DATE_SUB(CURDATE(), INTERVAL 12 MONTH) GROUP BY DATE_FORMAT(date_mouvement, '%Y-%m') ORDER BY mois", e));
        }
        if (perm.a("BUDGET_EXECUTION_CONSULTER") || perm.a("BUDGETS_CONSULTER")) {
            String fb = exB == null ? "" : " AND b.exercice_budgetaire_id = " + exB.longValue();
            bloc(kpi, "budget", () -> jdbc.queryForMap("SELECT COALESCE(SUM(CASE WHEN lb.montant_revise > 0 THEN lb.montant_revise ELSE lb.montant_initial END),0) AS dotation, "
                    + "COALESCE(SUM(lb.montant_engage),0) AS engage, COALESCE(SUM(lb.montant_liquide),0) AS liquide, COALESCE(SUM(lb.montant_paye),0) AS paye "
                    + "FROM lignes_budgetaires lb JOIN budgets b ON b.id = lb.budget_id WHERE b.entite_id = ? AND lb.deleted_at IS NULL AND b.deleted_at IS NULL" + fb, e));
            bloc(r, "budgetParProgramme", () -> jdbc.queryForList("SELECT COALESCE(pg.libelle, 'Hors programme') AS programme, "
                    + "SUM(CASE WHEN lb.montant_revise > 0 THEN lb.montant_revise ELSE lb.montant_initial END) AS dotation, SUM(lb.montant_engage) AS engage, "
                    + "SUM(lb.montant_paye) AS paye FROM lignes_budgetaires lb JOIN budgets b ON b.id = lb.budget_id LEFT JOIN programmes_budgetaires pg "
                    + "ON pg.id = lb.programme_budgetaire_id WHERE b.entite_id = ? AND lb.deleted_at IS NULL" + fb + " GROUP BY COALESCE(pg.libelle, 'Hors programme')", e));
        }
        if (perm.a("EMPLOYES_CONSULTER")) {
            bloc(kpi, "effectif", () -> jdbc.queryForObject("SELECT COUNT(*) FROM employes WHERE entite_id = ? AND statut IN ('ACTIF','EN_CONGE') AND deleted_at IS NULL",
                    Long.class, e));
            bloc(r, "effectifParCategorie", () -> jdbc.queryForList("SELECT COALESCE(cp.libelle, 'Non classé') AS categorie, COUNT(*) AS nombre FROM employes em "
                    + "LEFT JOIN categories_personnel cp ON cp.id = em.categorie_personnel_id WHERE em.entite_id = ? AND em.statut IN ('ACTIF','EN_CONGE') "
                    + "AND em.deleted_at IS NULL GROUP BY COALESCE(cp.libelle, 'Non classé')", e));
        }
        if (perm.a("LOTS_PAIE_CONSULTER")) {
            bloc(kpi, "masseSalariale", () -> jdbc.queryForObject("SELECT COALESCE(SUM(total_brut),0) FROM lots_paie WHERE id = (SELECT MAX(id) FROM lots_paie "
                    + "WHERE entite_id = ? AND statut IN ('CALCULE','VALIDE') AND deleted_at IS NULL)", BigDecimal.class, e));
            bloc(r, "masseSalarialeParMois", () -> jdbc.queryForList("SELECT p.libelle AS periode, SUM(l.total_brut) AS brut, SUM(l.total_net) AS net FROM lots_paie l "
                    + "JOIN periodes_paie p ON p.id = l.periode_paie_id WHERE l.entite_id = ? AND l.statut IN ('CALCULE','VALIDE') AND l.deleted_at IS NULL "
                    + "GROUP BY p.id, p.libelle ORDER BY p.id DESC LIMIT 12", e));
        }
        if (perm.a("FACTURES_FOURNISSEURS_CONSULTER")) {
            bloc(kpi, "dettesFournisseurs", () -> jdbc.queryForObject("SELECT COALESCE(SUM(montant_restant),0) FROM factures_fournisseurs WHERE entite_id = ? "
                    + "AND statut IN ('COMPTABILISEE','PARTIELLEMENT_PAYEE') AND deleted_at IS NULL", BigDecimal.class, e));
            bloc(r, "topFournisseurs", () -> jdbc.queryForList("SELECT t.nom AS fournisseur, SUM(f.montant_ttc) AS montant FROM factures_fournisseurs f JOIN tiers t "
                    + "ON t.id = f.fournisseur_id WHERE f.entite_id = ? AND f.deleted_at IS NULL GROUP BY t.nom ORDER BY montant DESC LIMIT 6", e));
        }
        if (perm.a("FACTURES_CLIENTS_CONSULTER")) {
            bloc(kpi, "creancesClients", () -> jdbc.queryForObject("SELECT COALESCE(SUM(montant_restant),0) FROM factures_clients WHERE entite_id = ? "
                    + "AND statut IN ('VALIDEE','PARTIELLEMENT_PAYEE') AND deleted_at IS NULL", BigDecimal.class, e));
        }
        if (perm.a("COMMANDES_ACHAT_CONSULTER")) {
            bloc(kpi, "commandesEnCours", () -> jdbc.queryForObject("SELECT COUNT(*) FROM commandes_achat WHERE entite_id = ? "
                    + "AND statut IN ('BROUILLON','VALIDEE','PARTIELLEMENT_RECUE') AND deleted_at IS NULL", Long.class, e));
        }
        if (perm.a("IMMOBILISATIONS_CONSULTER")) {
            bloc(kpi, "patrimoineNet", () -> jdbc.queryForObject("SELECT COALESCE(SUM(valeur_comptable_nette),0) FROM immobilisations WHERE entite_id = ? "
                    + "AND statut = 'EN_SERVICE' AND deleted_at IS NULL", BigDecimal.class, e));
        }
        bloc(kpi, "alertes", () -> jdbc.queryForObject("SELECT COUNT(*) FROM alertes WHERE (entite_id = ? OR entite_id IS NULL) AND statut IN ('NOUVELLE','EN_COURS') "
                + "AND deleted_at IS NULL", Long.class, e));
        bloc(kpi, "notificationsNonLues", () -> jdbc.queryForObject("SELECT COUNT(*) FROM notifications WHERE utilisateur_id = ? AND date_lecture IS NULL AND deleted_at IS NULL",
                Long.class, SecurityUtils.utilisateurIdCourant()));
        bloc(r, "dernieresAlertes", () -> jdbc.queryForList("SELECT id, titre, niveau_gravite, module_source, date_generation FROM alertes WHERE (entite_id = ? OR entite_id IS NULL) "
                + "AND statut IN ('NOUVELLE','EN_COURS') AND deleted_at IS NULL ORDER BY id DESC LIMIT 6", e));
        bloc(r, "activiteRecente", () -> jdbc.queryForList("SELECT h.action, h.module, h.table_concernee, h.description_action, h.date_action, "
                + "CONCAT(COALESCE(u.prenom,''), ' ', COALESCE(u.nom,'')) AS utilisateur FROM historique_audit h LEFT JOIN utilisateurs u ON u.id = h.utilisateur_id "
                + "WHERE h.entite_id = ? ORDER BY h.id DESC LIMIT 8", e));
        return r;
    }

    private static void bloc(Map<String, Object> cible, String cle, Supplier<Object> calcul) {
        try {
            cible.put(cle, calcul.get());
        } catch (RuntimeException ex) {
            LOG.debug("Indicateur {} indisponible : {}", cle, ex.getMessage());
            cible.put(cle, null);
        }
    }
}
