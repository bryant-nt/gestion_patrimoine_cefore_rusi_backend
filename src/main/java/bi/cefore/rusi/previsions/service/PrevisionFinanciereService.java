package bi.cefore.rusi.previsions.service;

import bi.cefore.rusi.comptabilite.entity.PieceComptable;
import bi.cefore.rusi.comptabilite.service.ComptabilisationService;
import bi.cefore.rusi.comptabilite.service.ComptabilisationService.LigneGeneree;
import bi.cefore.rusi.referentiel.service.ParametreService;
import bi.cefore.rusi.security.authorization.DataScopeService;
import bi.cefore.rusi.shared.context.RequestContext;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.tresorerie.service.TresorerieOperationService;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Prévisions financières : échéancier d'emprunt (annuités constantes ou amortissement constant), paiement d'échéance,
 * recalcul des totaux des états prévisionnels, synthèse de rentabilité (VAN, TRI, délai de récupération).
 */
@Service
public class PrevisionFinanciereService {

    private final JdbcTemplate jdbc;
    private final DataScopeService scope;
    private final RequestContext ctx;
    private final ComptabilisationService compta;
    private final TresorerieOperationService tresorerie;
    private final ParametreService parametres;

    public PrevisionFinanciereService(JdbcTemplate jdbc, DataScopeService scope, RequestContext ctx, ComptabilisationService compta,
                                      TresorerieOperationService tresorerie, ParametreService parametres) {
        this.jdbc = jdbc;
        this.scope = scope;
        this.ctx = ctx;
        this.compta = compta;
        this.tresorerie = tresorerie;
        this.parametres = parametres;
    }

    /** Paramètres d'un échéancier. */
    public record EcheancierRequest(Long sourceFinancementId, Long projetPrevisionId, String referenceEmprunt, BigDecimal capital, BigDecimal tauxAnnuelPourcent,
                                    int nombreEcheances, int periodiciteMois, LocalDate premiereEcheance, String methode, BigDecimal fraisParEcheance, Long deviseId) {
    }

    /** Paiement d'une échéance. */
    public record PaiementEcheanceRequest(LocalDate datePaiement, Long compteBancaireId, Long caisseId) {
    }

    public List<Map<String, Object>> simuler(EcheancierRequest r) {
        if (r.capital() == null || r.capital().signum() <= 0 || r.nombreEcheances() <= 0) {
            throw new BusinessException("ECHEANCIER", "Capital et nombre d'échéances obligatoires.");
        }
        int per = r.periodiciteMois() <= 0 ? 1 : r.periodiciteMois();
        BigDecimal i = (r.tauxAnnuelPourcent() == null ? BigDecimal.ZERO : r.tauxAnnuelPourcent()).divide(BigDecimal.valueOf(100), 12, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(per)).divide(BigDecimal.valueOf(12), 12, RoundingMode.HALF_UP);
        int n = r.nombreEcheances();
        boolean constant = "AMORTISSEMENT_CONSTANT".equalsIgnoreCase(r.methode());
        BigDecimal annuite;
        if (i.signum() == 0) {
            annuite = r.capital().divide(BigDecimal.valueOf(n), 2, RoundingMode.HALF_UP);
        } else {
            BigDecimal f = BigDecimal.ONE.add(i).pow(-n, MathContext.DECIMAL64);
            annuite = r.capital().multiply(i).divide(BigDecimal.ONE.subtract(f), 2, RoundingMode.HALF_UP);
        }
        BigDecimal frais = r.fraisParEcheance() == null ? BigDecimal.ZERO : r.fraisParEcheance();
        BigDecimal restant = r.capital();
        LocalDate d0 = r.premiereEcheance() == null ? LocalDate.now().plusMonths(per) : r.premiereEcheance();
        List<Map<String, Object>> out = new ArrayList<>();
        for (int k = 1; k <= n; k++) {
            BigDecimal interet = restant.multiply(i).setScale(2, RoundingMode.HALF_UP);
            BigDecimal capital = k == n ? restant : (constant ? r.capital().divide(BigDecimal.valueOf(n), 2, RoundingMode.HALF_UP) : annuite.subtract(interet));
            Map<String, Object> e = new LinkedHashMap<>();
            e.put("numeroEcheance", k);
            e.put("dateEcheance", d0.plusMonths((long) per * (k - 1)));
            e.put("capitalInitial", restant);
            e.put("capital", capital);
            e.put("interets", interet);
            e.put("frais", frais);
            e.put("montantTotal", capital.add(interet).add(frais));
            restant = restant.subtract(capital);
            e.put("soldeRestant", restant);
            out.add(e);
        }
        return out;
    }

    @Transactional
    public int genererEcheancier(EcheancierRequest r) {
        Long entite = ctx.entiteId();
        scope.verifierEntite(entite);
        if (r.referenceEmprunt() == null || r.referenceEmprunt().isBlank()) {
            throw new BusinessException("REFERENCE", "Référence de l'emprunt obligatoire.");
        }
        Long payees = jdbc.queryForObject("SELECT COUNT(*) FROM emprunts_echeances WHERE entite_id = ? AND reference_emprunt = ? AND statut = 'PAYEE' AND deleted_at IS NULL",
                Long.class, entite, r.referenceEmprunt());
        if (payees != null && payees > 0) {
            throw new BusinessException("ECHEANCIER", "Des échéances de cet emprunt sont déjà payées : l'échéancier ne peut pas être régénéré.");
        }
        jdbc.update("UPDATE emprunts_echeances SET deleted_at = NOW() WHERE entite_id = ? AND reference_emprunt = ? AND deleted_at IS NULL", entite, r.referenceEmprunt());
        List<Map<String, Object>> lignes = simuler(r);
        for (Map<String, Object> e : lignes) {
            jdbc.update("INSERT INTO emprunts_echeances (entite_id, source_financement_id, projet_prevision_id, reference_emprunt, numero_echeance, date_echeance, "
                    + "capital_initial, capital_a_rembourser, interets_a_payer, frais, montant_total, montant_paye, solde_restant, devise_id, statut, created_at) "
                    + "VALUES (?,?,?,?,?,?,?,?,?,?,?,0,?,?,'A_PAYER',NOW())", entite, r.sourceFinancementId(), r.projetPrevisionId(), r.referenceEmprunt(),
                    e.get("numeroEcheance"), e.get("dateEcheance"), e.get("capitalInitial"), e.get("capital"), e.get("interets"), e.get("frais"), e.get("montantTotal"),
                    e.get("soldeRestant"), r.deviseId());
        }
        return lignes.size();
    }

    @Transactional
    public Map<String, Object> payerEcheance(Long echeanceId, PaiementEcheanceRequest req) {
        Map<String, Object> e = jdbc.queryForMap("SELECT e.*, s.tiers_id FROM emprunts_echeances e LEFT JOIN sources_financement s ON s.id = e.source_financement_id "
                + "WHERE e.id = ? AND e.deleted_at IS NULL", echeanceId);
        Long entite = ((Number) e.get("entite_id")).longValue();
        scope.verifierEntite(entite);
        if ("PAYEE".equals(e.get("statut"))) {
            throw new BusinessException("ECHEANCE", "Échéance déjà payée.");
        }
        LocalDate date = req.datePaiement() == null ? LocalDate.now() : req.datePaiement();
        TresorerieOperationService.Tresor tr = tresorerie.tresor(entite, req.compteBancaireId(), req.caisseId());
        BigDecimal capital = (BigDecimal) e.get("capital_a_rembourser");
        BigDecimal interets = (BigDecimal) e.get("interets_a_payer");
        BigDecimal frais = e.get("frais") == null ? BigDecimal.ZERO : (BigDecimal) e.get("frais");
        BigDecimal total = capital.add(interets).add(frais);
        Long tiers = e.get("tiers_id") == null ? null : ((Number) e.get("tiers_id")).longValue();
        String lib = "Échéance " + e.get("numero_echeance") + " emprunt " + e.get("reference_emprunt");
        List<LigneGeneree> l = new ArrayList<>();
        if (capital.signum() > 0) {
            l.add(LigneGeneree.debit(parametres.compteParNumero("162"), tiers, lib + " — capital", capital));
        }
        if (interets.add(frais).signum() > 0) {
            l.add(LigneGeneree.debit(parametres.compteParNumero("671"), null, lib + " — intérêts et frais", interets.add(frais)));
        }
        l.add(LigneGeneree.credit(tr.compteComptableId(), null, lib, total));
        PieceComptable p = compta.genererSurJournal(entite, tr.journalId(), date, lib, "REMBOURSEMENT_EMPRUNT", "previsions", "emprunts_echeances", echeanceId, l);
        tresorerie.mouvement(entite, tr, null, "DECAISSEMENT", "SORTIE", date, total, lib, String.valueOf(e.get("reference_emprunt")), p.getId());
        jdbc.update("UPDATE emprunts_echeances SET montant_paye = ?, date_paiement = ?, statut = 'PAYEE', updated_at = NOW() WHERE id = ?", total, date, echeanceId);
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("pieceComptableId", p.getId());
        r.put("numeroPiece", p.getNumeroPiece());
        return r;
    }

    /** Recalcule les totaux des états prévisionnels d'un projet de prévision. */
    @Transactional
    public void recalculer(Long projetPrevisionId) {
        Map<String, Object> pp = jdbc.queryForMap("SELECT entite_id FROM projets_previsions WHERE id = ?", projetPrevisionId);
        scope.verifierEntite(((Number) pp.get("entite_id")).longValue());
        jdbc.update("UPDATE projets_previsions SET cout_total_estime = (SELECT COALESCE(SUM(montant_total),0) FROM projets_previsions_couts c WHERE c.projet_prevision_id = ? "
                + "AND c.deleted_at IS NULL) + (SELECT COALESCE(SUM(cout_total),0) FROM investissements i WHERE i.projet_prevision_id = ? AND i.deleted_at IS NULL) "
                + "WHERE id = ?", projetPrevisionId, projetPrevisionId, projetPrevisionId);
        jdbc.update("UPDATE plans_tresorerie_previsionnels pt SET total_encaissements = (SELECT COALESCE(SUM(montant_prevu),0) FROM plans_tresorerie_previsionnels_lignes l "
                + "WHERE l.plan_tresorerie_id = pt.id AND l.type_mouvement = 'ENCAISSEMENT' AND l.deleted_at IS NULL), "
                + "total_decaissements = (SELECT COALESCE(SUM(montant_prevu),0) FROM plans_tresorerie_previsionnels_lignes l WHERE l.plan_tresorerie_id = pt.id "
                + "AND l.type_mouvement = 'DECAISSEMENT' AND l.deleted_at IS NULL) WHERE pt.projet_prevision_id = ?", projetPrevisionId);
        jdbc.update("UPDATE plans_tresorerie_previsionnels SET solde_final_previsionnel = solde_initial + total_encaissements - total_decaissements "
                + "WHERE projet_prevision_id = ?", projetPrevisionId);
        jdbc.update("UPDATE comptes_resultat_previsionnels cr SET total_produits = (SELECT COALESCE(SUM(montant_previsionnel),0) FROM comptes_resultat_previsionnels_lignes l "
                + "WHERE l.compte_resultat_previsionnel_id = cr.id AND l.type_ligne = 'PRODUIT' AND l.deleted_at IS NULL), total_charges = (SELECT COALESCE(SUM(montant_previsionnel),0) "
                + "FROM comptes_resultat_previsionnels_lignes l WHERE l.compte_resultat_previsionnel_id = cr.id AND l.type_ligne = 'CHARGE' AND l.deleted_at IS NULL) "
                + "WHERE cr.projet_prevision_id = ?", projetPrevisionId);
        jdbc.update("UPDATE comptes_resultat_previsionnels SET resultat_previsionnel = total_produits - total_charges WHERE projet_prevision_id = ?", projetPrevisionId);
        jdbc.update("UPDATE bilans_previsionnels b SET total_actif = (SELECT COALESCE(SUM(montant_previsionnel),0) FROM bilans_previsionnels_lignes l WHERE l.bilan_previsionnel_id = b.id "
                + "AND l.type_poste = 'ACTIF' AND l.deleted_at IS NULL), total_passif = (SELECT COALESCE(SUM(montant_previsionnel),0) FROM bilans_previsionnels_lignes l "
                + "WHERE l.bilan_previsionnel_id = b.id AND l.type_poste = 'PASSIF' AND l.deleted_at IS NULL) WHERE b.projet_prevision_id = ?", projetPrevisionId);
        jdbc.update("UPDATE plans_financement pf SET montant_total_financement = (SELECT COALESCE(SUM(montant_prevu),0) FROM plans_financement_lignes l "
                + "WHERE l.plan_financement_id = pf.id AND l.deleted_at IS NULL) WHERE pf.projet_prevision_id = ?", projetPrevisionId);
        jdbc.update("UPDATE plans_financement SET montant_ecart = montant_total_projet - montant_total_financement WHERE projet_prevision_id = ?", projetPrevisionId);
        jdbc.update("UPDATE besoins_financement SET montant_restant = montant_total - montant_finance WHERE projet_prevision_id = ?", projetPrevisionId);
    }

    /** Synthèse de rentabilité sur les flux nets annuels du plan de trésorerie prévisionnel. */
    public Map<String, Object> synthese(Long projetPrevisionId, BigDecimal tauxActualisationPourcent) {
        Map<String, Object> pp = jdbc.queryForMap("SELECT * FROM projets_previsions WHERE id = ?", projetPrevisionId);
        scope.verifierEntite(((Number) pp.get("entite_id")).longValue());
        BigDecimal investissement = jdbc.queryForObject("SELECT COALESCE(SUM(cout_total),0) FROM investissements WHERE projet_prevision_id = ? AND deleted_at IS NULL",
                BigDecimal.class, projetPrevisionId);
        List<Map<String, Object>> flux = jdbc.queryForList("SELECT YEAR(l.date_prevue) AS annee, SUM(CASE WHEN l.type_mouvement = 'ENCAISSEMENT' THEN l.montant_prevu ELSE 0 END) "
                + "AS encaissements, SUM(CASE WHEN l.type_mouvement = 'DECAISSEMENT' THEN l.montant_prevu ELSE 0 END) AS decaissements FROM plans_tresorerie_previsionnels_lignes l "
                + "JOIN plans_tresorerie_previsionnels p ON p.id = l.plan_tresorerie_id WHERE p.projet_prevision_id = ? AND l.deleted_at IS NULL AND p.deleted_at IS NULL "
                + "GROUP BY YEAR(l.date_prevue) ORDER BY annee", projetPrevisionId);
        double t = (tauxActualisationPourcent == null ? 10 : tauxActualisationPourcent.doubleValue()) / 100.0;
        double[] cf = new double[flux.size() + 1];
        cf[0] = -investissement.doubleValue();
        for (int k = 0; k < flux.size(); k++) {
            Map<String, Object> f = flux.get(k);
            double net = ((BigDecimal) f.get("encaissements")).subtract((BigDecimal) f.get("decaissements")).doubleValue();
            f.put("fluxNet", BigDecimal.valueOf(net).setScale(2, RoundingMode.HALF_UP));
            cf[k + 1] = net;
        }
        double van = npv(cf, t);
        Double tri = irr(cf);
        Integer delai = null;
        double cumul = cf[0];
        for (int k = 1; k < cf.length; k++) {
            cumul += cf[k];
            if (cumul >= 0) {
                delai = k;
                break;
            }
        }
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("projet", pp.get("libelle"));
        r.put("investissementInitial", investissement);
        r.put("tauxActualisation", t * 100);
        r.put("flux", flux);
        r.put("van", BigDecimal.valueOf(van).setScale(2, RoundingMode.HALF_UP));
        r.put("tri", tri == null ? null : BigDecimal.valueOf(tri * 100).setScale(2, RoundingMode.HALF_UP));
        r.put("indiceProfitabilite", investissement.signum() == 0 ? null
                : BigDecimal.valueOf((van + investissement.doubleValue()) / investissement.doubleValue()).setScale(3, RoundingMode.HALF_UP));
        r.put("delaiRecuperationAnnees", delai);
        r.put("decision", van >= 0 ? "RENTABLE" : "NON_RENTABLE");
        return r;
    }

    private static double npv(double[] cf, double t) {
        double v = 0;
        for (int k = 0; k < cf.length; k++) {
            v += cf[k] / Math.pow(1 + t, k);
        }
        return v;
    }

    private static Double irr(double[] cf) {
        double lo = -0.99;
        double hi = 10;
        double flo = npv(cf, lo);
        double fhi = npv(cf, hi);
        if (Double.isNaN(flo) || flo * fhi > 0) {
            return null;
        }
        for (int k = 0; k < 200; k++) {
            double mid = (lo + hi) / 2;
            double fm = npv(cf, mid);
            if (Math.abs(fm) < 1e-6) {
                return mid;
            }
            if (flo * fm < 0) {
                hi = mid;
            } else {
                lo = mid;
                flo = fm;
            }
        }
        return (lo + hi) / 2;
    }
}
