package bi.cefore.rusi.projets.service;

import bi.cefore.rusi.comptabilite.entity.PieceComptable;
import bi.cefore.rusi.comptabilite.service.ComptabilisationService;
import bi.cefore.rusi.comptabilite.service.ComptabilisationService.LigneGeneree;
import bi.cefore.rusi.referentiel.service.ParametreService;
import bi.cefore.rusi.security.authorization.DataScopeService;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.tresorerie.service.TresorerieOperationService;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Suivi des projets et financements : tableau de bord physique et financier, réception des tranches des bailleurs
 * (trésorerie + écriture comptable), mise à jour de l'exécution des activités.
 */
@Service
public class ProjetSuiviService {

    private final JdbcTemplate jdbc;
    private final DataScopeService scope;
    private final ComptabilisationService compta;
    private final TresorerieOperationService tresorerie;
    private final ParametreService parametres;

    public ProjetSuiviService(JdbcTemplate jdbc, DataScopeService scope, ComptabilisationService compta, TresorerieOperationService tresorerie,
                              ParametreService parametres) {
        this.jdbc = jdbc;
        this.scope = scope;
        this.compta = compta;
        this.tresorerie = tresorerie;
        this.parametres = parametres;
    }

    /** Réception d'une tranche. */
    public record ReceptionTrancheRequest(LocalDate dateReception, BigDecimal montant, Long compteBancaireId, Long caisseId, Long compteProduitId, String reference) {
    }

    public Map<String, Object> tableauDeBord(Long projetId) {
        Map<String, Object> p = jdbc.queryForMap("SELECT * FROM projets WHERE id = ? AND deleted_at IS NULL", projetId);
        scope.verifierEntite(((Number) p.get("entite_id")).longValue());
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("projet", p);
        BigDecimal budget = p.get("budget_revise") != null && ((BigDecimal) p.get("budget_revise")).signum() > 0 ? (BigDecimal) p.get("budget_revise")
                : (BigDecimal) p.get("budget_initial");
        BigDecimal depenses = jdbc.queryForObject("SELECT COALESCE(SUM(debit - credit),0) FROM v_grand_livre WHERE projet_id = ? AND classe IN ('2','6')", BigDecimal.class, projetId);
        BigDecimal financements = jdbc.queryForObject("SELECT COALESCE(SUM(montant_convention),0) FROM conventions_financement WHERE projet_id = ? AND deleted_at IS NULL "
                + "AND statut NOT IN ('ANNULEE','REJETEE')", BigDecimal.class, projetId);
        BigDecimal recus = jdbc.queryForObject("SELECT COALESCE(SUM(t.montant_recu),0) FROM tranches_financement t JOIN conventions_financement c ON c.id = t.convention_financement_id "
                + "WHERE c.projet_id = ? AND t.deleted_at IS NULL", BigDecimal.class, projetId);
        Map<String, Object> f = new LinkedHashMap<>();
        f.put("budget", budget);
        f.put("depenses", depenses);
        f.put("tauxExecutionFinanciere", taux(depenses, budget));
        f.put("financementsConventionnes", financements);
        f.put("financementsRecus", recus);
        f.put("tauxMobilisation", taux(recus, financements));
        f.put("tresorerieProjet", recus.subtract(depenses));
        r.put("financier", f);
        List<Map<String, Object>> activites = jdbc.queryForList("SELECT id, code, libelle, budget_prevu, budget_execute, cible, realisation, statut, date_fin_prevue "
                + "FROM activites_projet WHERE projet_id = ? AND deleted_at IS NULL ORDER BY code", projetId);
        r.put("activites", activites);
        long terminees = activites.stream().filter(a -> "TERMINEE".equals(a.get("statut"))).count();
        r.put("tauxExecutionPhysique", activites.isEmpty() ? BigDecimal.ZERO
                : BigDecimal.valueOf(terminees * 100).divide(BigDecimal.valueOf(activites.size()), 2, RoundingMode.HALF_UP));
        r.put("conventions", jdbc.queryForList("SELECT c.id, c.numero_convention, c.libelle, t.nom AS bailleur, c.montant_convention, c.date_fin, c.statut, "
                + "(SELECT COALESCE(SUM(montant_recu),0) FROM tranches_financement x WHERE x.convention_financement_id = c.id AND x.deleted_at IS NULL) AS recu "
                + "FROM conventions_financement c JOIN tiers t ON t.id = c.bailleur_id WHERE c.projet_id = ? AND c.deleted_at IS NULL", projetId));
        r.put("depensesParMois", jdbc.queryForList("SELECT DATE_FORMAT(date_comptable, '%Y-%m') AS mois, SUM(debit - credit) AS montant FROM v_grand_livre WHERE projet_id = ? "
                + "AND classe IN ('2','6') GROUP BY DATE_FORMAT(date_comptable, '%Y-%m') ORDER BY mois", projetId));
        r.put("depensesEligibles", jdbc.queryForMap("SELECT COALESCE(SUM(montant_total),0) AS total, COALESCE(SUM(montant_eligible),0) AS eligible, "
                + "COALESCE(SUM(montant_non_eligible),0) AS non_eligible, COALESCE(SUM(montant_rembourse),0) AS rembourse FROM depenses_eligibles WHERE projet_id = ? "
                + "AND deleted_at IS NULL", projetId));
        return r;
    }

    public List<Map<String, Object>> portefeuille(Long entiteId) {
        scope.verifierEntite(entiteId);
        return jdbc.queryForList("SELECT p.id, p.code, p.libelle, p.statut, p.date_debut, p.date_fin_prevue, "
                + "CASE WHEN p.budget_revise > 0 THEN p.budget_revise ELSE p.budget_initial END AS budget, "
                + "(SELECT COALESCE(SUM(g.debit - g.credit),0) FROM v_grand_livre g WHERE g.projet_id = p.id AND g.classe IN ('2','6')) AS depenses "
                + "FROM projets p WHERE p.entite_id = ? AND p.deleted_at IS NULL ORDER BY p.code", entiteId);
    }

    @Transactional
    public Map<String, Object> recevoirTranche(Long trancheId, ReceptionTrancheRequest req) {
        Map<String, Object> t = jdbc.queryForMap("SELECT t.*, c.bailleur_id, c.projet_id, c.numero_convention FROM tranches_financement t "
                + "JOIN conventions_financement c ON c.id = t.convention_financement_id WHERE t.id = ? AND t.deleted_at IS NULL", trancheId);
        Long entite = ((Number) t.get("entite_id")).longValue();
        scope.verifierEntite(entite);
        if ("RECUE".equals(t.get("statut"))) {
            throw new BusinessException("TRANCHE", "Cette tranche a déjà été reçue.");
        }
        BigDecimal montant = req.montant() != null ? req.montant() : (BigDecimal) t.get("montant_prevu");
        if (montant == null || montant.signum() <= 0) {
            throw new BusinessException("MONTANT", "Montant reçu invalide.");
        }
        LocalDate date = req.dateReception() == null ? LocalDate.now() : req.dateReception();
        Long cb = req.compteBancaireId() != null ? req.compteBancaireId() : (t.get("compte_bancaire_id") == null ? null : ((Number) t.get("compte_bancaire_id")).longValue());
        TresorerieOperationService.Tresor tr = tresorerie.tresor(entite, cb, req.caisseId());
        Long produit = req.compteProduitId() != null ? req.compteProduitId() : parametres.compteParNumero("761");
        Long bailleur = ((Number) t.get("bailleur_id")).longValue();
        Long projet = t.get("projet_id") == null ? null : ((Number) t.get("projet_id")).longValue();
        String lib = "Tranche " + t.get("numero_tranche") + " — convention " + t.get("numero_convention");
        PieceComptable p = compta.genererSurJournal(entite, tr.journalId(), date, lib, "FINANCEMENT", "projets", "tranches_financement", trancheId,
                List.of(LigneGeneree.debit(tr.compteComptableId(), null, lib, montant).avecProjet(projet),
                        LigneGeneree.credit(produit, bailleur, lib, montant).avecProjet(projet)));
        tresorerie.mouvement(entite, tr, null, "ENCAISSEMENT", "ENTREE", date, montant, lib, req.reference(), p.getId());
        Long op = tr.compteBancaireId() == null ? null
                : jdbc.queryForObject("SELECT MAX(id) FROM operations_bancaires WHERE piece_comptable_id = ?", Long.class, p.getId());
        jdbc.update("UPDATE tranches_financement SET montant_recu = ?, date_reception = ?, compte_bancaire_id = ?, operation_bancaire_id = ?, piece_comptable_id = ?, "
                + "statut = 'RECUE', updated_at = NOW() WHERE id = ?", montant, date, tr.compteBancaireId(), op, p.getId(), trancheId);
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("pieceComptableId", p.getId());
        r.put("numeroPiece", p.getNumeroPiece());
        return r;
    }

    @Transactional
    public void majActivite(Long activiteId, BigDecimal realisation, String statut) {
        Map<String, Object> a = jdbc.queryForMap("SELECT entite_id FROM activites_projet WHERE id = ?", activiteId);
        scope.verifierEntite(((Number) a.get("entite_id")).longValue());
        BigDecimal execute = jdbc.queryForObject("SELECT COALESCE(SUM(montant_total),0) FROM depenses_eligibles WHERE activite_projet_id = ? AND deleted_at IS NULL",
                BigDecimal.class, activiteId);
        jdbc.update("UPDATE activites_projet SET realisation = COALESCE(?, realisation), statut = COALESCE(?, statut), budget_execute = ?, "
                + "date_debut_reelle = COALESCE(date_debut_reelle, CASE WHEN ? IN ('EN_COURS','TERMINEE') THEN CURDATE() END), "
                + "date_fin_reelle = CASE WHEN ? = 'TERMINEE' THEN CURDATE() ELSE date_fin_reelle END, updated_at = NOW() WHERE id = ?", realisation, statut, execute,
                statut, statut, activiteId);
    }

    private static BigDecimal taux(BigDecimal a, BigDecimal b) {
        return b == null || b.signum() == 0 ? BigDecimal.ZERO : a.multiply(BigDecimal.valueOf(100)).divide(b, 2, RoundingMode.HALF_UP);
    }
}
