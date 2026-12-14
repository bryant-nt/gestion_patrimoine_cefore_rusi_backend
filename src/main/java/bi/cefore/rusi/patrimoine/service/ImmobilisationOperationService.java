package bi.cefore.rusi.patrimoine.service;

import bi.cefore.rusi.comptabilite.entity.PieceComptable;
import bi.cefore.rusi.comptabilite.service.ComptabilisationService;
import bi.cefore.rusi.comptabilite.service.ComptabilisationService.LigneGeneree;
import bi.cefore.rusi.referentiel.service.GenerateurNumeroService;
import bi.cefore.rusi.referentiel.service.ParametreService;
import bi.cefore.rusi.security.authorization.DataScopeService;
import bi.cefore.rusi.shared.context.RequestContext;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.util.MoneyUtils;
import bi.cefore.rusi.shared.util.SecurityUtils;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Immobilisations : mise en service, plan d'amortissement (linéaire avec prorata temporis ou dégressif),
 * comptabilisation des dotations, cession / mise au rebut avec sortie de l'actif.
 */
@Service
public class ImmobilisationOperationService {

    private final JdbcTemplate jdbc;
    private final ComptabilisationService compta;
    private final ParametreService parametres;
    private final GenerateurNumeroService numeros;
    private final DataScopeService scope;
    private final RequestContext ctx;

    public ImmobilisationOperationService(JdbcTemplate jdbc, ComptabilisationService compta, ParametreService parametres, GenerateurNumeroService numeros,
                                          DataScopeService scope, RequestContext ctx) {
        this.jdbc = jdbc;
        this.compta = compta;
        this.parametres = parametres;
        this.numeros = numeros;
        this.scope = scope;
        this.ctx = ctx;
    }

    @Transactional
    public Map<String, Object> mettreEnService(Long id, LocalDate dateMiseService) {
        Map<String, Object> im = immo(id);
        if (!"BROUILLON".equals(im.get("statut")) && !"ACQUIS".equals(im.get("statut"))) {
            throw new BusinessException("IMMOBILISATION", "Immobilisation déjà en service.");
        }
        Map<String, Object> cat = jdbc.queryForMap("SELECT * FROM categories_immobilisations WHERE id = ?", im.get("categorie_immobilisation_id"));
        LocalDate d = dateMiseService != null ? dateMiseService : (im.get("date_mise_service") != null ? ((Date) im.get("date_mise_service")).toLocalDate() : LocalDate.now());
        Integer duree = im.get("duree_amortissement") != null ? ((Number) im.get("duree_amortissement")).intValue()
                : (cat.get("duree_amortissement_mois") == null ? 60 : ((Number) cat.get("duree_amortissement_mois")).intValue());
        String methode = im.get("methode_amortissement") != null ? String.valueOf(im.get("methode_amortissement"))
                : (cat.get("methode_amortissement") == null ? "LINEAIRE" : String.valueOf(cat.get("methode_amortissement")));
        jdbc.update("UPDATE immobilisations SET statut = 'EN_SERVICE', date_mise_service = ?, date_debut_amortissement = COALESCE(date_debut_amortissement, ?), "
                        + "duree_amortissement = ?, methode_amortissement = ?, compte_comptable_id = COALESCE(compte_comptable_id, ?), "
                        + "compte_amortissement_id = COALESCE(compte_amortissement_id, ?), compte_dotations_id = COALESCE(compte_dotations_id, ?), "
                        + "valeur_comptable_nette = valeur_acquisition, updated_at = NOW() WHERE id = ?", d, d, duree, methode, cat.get("compte_immobilisation_id"),
                cat.get("compte_amortissement_id"), cat.get("compte_charge_id"), id);
        im = immo(id);
        Long entite = lng(im.get("entite_id"));
        String num = null;
        if (im.get("facture_fournisseur_id") == null && im.get("fournisseur_id") != null && im.get("compte_comptable_id") != null) {
            String lib = "Acquisition " + im.get("code_immobilisation") + " — " + im.get("designation");
            BigDecimal v = (BigDecimal) im.get("valeur_acquisition");
            PieceComptable p = compta.generer(entite, "JOURNAL_IMMOBILISATION", ((Date) im.get("date_acquisition")).toLocalDate(), lib, "IMMOBILISATION", "patrimoine",
                    "immobilisations", id, List.of(LigneGeneree.debit(lng(im.get("compte_comptable_id")), null, lib, v),
                            LigneGeneree.credit(parametres.compteParNumero("402"), lng(im.get("fournisseur_id")), lib, v)));
            num = p.getNumeroPiece();
        }
        Map<String, Object> r = new LinkedHashMap<>(genererPlan(id));
        r.put("pieceAcquisition", num);
        return r;
    }

    /**
     * Plan d'amortissement annuel. Linéaire : prorata temporis la première année (mois entiers).
     * Dégressif : coefficient 1,5 (≤ 4 ans), 2 (5–6 ans) ou 2,5 (> 6 ans), bascule en linéaire quand il devient plus favorable.
     */
    @Transactional
    public Map<String, Object> genererPlan(Long id) {
        Map<String, Object> im = immo(id);
        Long entite = lng(im.get("entite_id"));
        jdbc.update("DELETE FROM amortissements WHERE immobilisation_id = ? AND statut = 'PREVU'", id);
        jdbc.update("UPDATE plans_amortissement SET statut = 'REMPLACE', updated_at = NOW() WHERE immobilisation_id = ? AND statut = 'ACTIF'", id);
        BigDecimal base = ((BigDecimal) im.get("valeur_acquisition")).subtract(MoneyUtils.nz((BigDecimal) im.get("valeur_residuelle")));
        BigDecimal dejaAmorti = MoneyUtils.nz(jdbc.queryForObject("SELECT COALESCE(SUM(montant_periode),0) FROM amortissements WHERE immobilisation_id = ? "
                + "AND statut = 'COMPTABILISE'", BigDecimal.class, id));
        int dureeMois = im.get("duree_amortissement") == null ? 60 : ((Number) im.get("duree_amortissement")).intValue();
        String methode = im.get("methode_amortissement") == null ? "LINEAIRE" : String.valueOf(im.get("methode_amortissement")).toUpperCase();
        if ("NON_AMORTISSABLE".equals(methode) || dureeMois <= 0) {
            // terrains et biens non amortissables (catégorie IC-TER) : aucun plan d'amortissement
            Map<String, Object> r = new LinkedHashMap<>();
            r.put("planId", null);
            r.put("methode", "NON_AMORTISSABLE");
            r.put("annuites", new ArrayList<>());
            return r;
        }
        LocalDate debut = im.get("date_debut_amortissement") != null ? ((Date) im.get("date_debut_amortissement")).toLocalDate()
                : ((Date) im.get("date_acquisition")).toLocalDate();
        LocalDate fin = debut.plusMonths(dureeMois).minusDays(1);
        int dec = jdbc.queryForList("SELECT nombre_decimales FROM devises WHERE id = ?", Integer.class, im.get("devise_id")).stream().findFirst().orElse(0);
        BigDecimal annees = BigDecimal.valueOf(dureeMois).divide(BigDecimal.valueOf(12), 6, RoundingMode.HALF_UP);
        BigDecimal tauxLin = BigDecimal.ONE.divide(annees, 8, RoundingMode.HALF_UP);
        BigDecimal coef = annees.compareTo(BigDecimal.valueOf(4)) <= 0 ? new BigDecimal("1.5") : (annees.compareTo(BigDecimal.valueOf(6)) <= 0 ? new BigDecimal("2") : new BigDecimal("2.5"));
        boolean degressif = methode.startsWith("DEGRESSIF");
        String code = "PA-" + im.get("code_immobilisation");
        Long exercice = lng(im.get("exercice_comptable_id"));
        jdbc.update("INSERT INTO plans_amortissement (entite_id, immobilisation_id, exercice_comptable_id, code_plan, libelle, methode_amortissement, base_amortissable, "
                        + "valeur_residuelle, duree_mois, taux_annuel, date_debut, date_fin_prevue, periodicite, montant_amortissement_previsionnel, statut, cree_par, created_at) "
                        + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,'ANNUELLE',?,'ACTIF',?,NOW())", entite, id, exercice, code + "-" + System.currentTimeMillis() % 100000,
                "Plan d'amortissement " + im.get("designation"), degressif ? "DEGRESSIF" : "LINEAIRE", base, MoneyUtils.nz((BigDecimal) im.get("valeur_residuelle")),
                dureeMois, (degressif ? tauxLin.multiply(coef) : tauxLin).multiply(MoneyUtils.CENT).setScale(4, RoundingMode.HALF_UP), debut, fin, base,
                SecurityUtils.utilisateurIdCourant() == null ? 1L : SecurityUtils.utilisateurIdCourant());
        Long planId = jdbc.queryForObject("SELECT MAX(id) FROM plans_amortissement WHERE immobilisation_id = ?", Long.class, id);
        List<Map<String, Object>> lignes = new ArrayList<>();
        BigDecimal cumul = dejaAmorti;
        LocalDate p = debut;
        int moisRestants = dureeMois;
        while (cumul.compareTo(base) < 0 && moisRestants > 0) {
            LocalDate finAnnee = LocalDate.of(p.getYear(), 12, 31);
            LocalDate finPer = finAnnee.isAfter(fin) ? fin : finAnnee;
            int mois = (finPer.getYear() - p.getYear()) * 12 + finPer.getMonthValue() - p.getMonthValue() + 1;
            mois = Math.min(mois, moisRestants);
            BigDecimal vnc = base.subtract(cumul);
            BigDecimal dot;
            BigDecimal lin = base.multiply(tauxLin).multiply(BigDecimal.valueOf(mois)).divide(BigDecimal.valueOf(12), 6, RoundingMode.HALF_UP);
            if (degressif) {
                BigDecimal deg = vnc.multiply(tauxLin).multiply(coef).multiply(BigDecimal.valueOf(mois)).divide(BigDecimal.valueOf(12), 6, RoundingMode.HALF_UP);
                BigDecimal linRestant = vnc.multiply(BigDecimal.valueOf(mois)).divide(BigDecimal.valueOf(moisRestants), 6, RoundingMode.HALF_UP);
                dot = deg.max(linRestant);
            } else {
                dot = lin;
            }
            dot = MoneyUtils.arrondir(dot.min(vnc), dec);
            if (moisRestants - mois <= 0) {
                dot = vnc;
            }
            cumul = cumul.add(dot);
            Long exo = jdbc.queryForList("SELECT id FROM exercices_comptables WHERE entite_id = ? AND date_debut <= ? AND date_fin >= ? AND deleted_at IS NULL LIMIT 1",
                    Long.class, entite, finPer, finPer).stream().findFirst().orElse(null);
            jdbc.update("INSERT INTO amortissements (entite_id, immobilisation_id, plan_amortissement_id, exercice_comptable_id, date_amortissement, date_debut_periode, "
                            + "date_fin_periode, base_amortissable, montant_periode, cumul_amortissements, valeur_comptable_nette, devise_id, statut, calcule_par, created_at) "
                            + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,'PREVU',?,NOW())", entite, id, planId, exo, finPer, p, finPer, base, dot, cumul,
                    ((BigDecimal) im.get("valeur_acquisition")).subtract(cumul), im.get("devise_id"),
                    SecurityUtils.utilisateurIdCourant() == null ? 1L : SecurityUtils.utilisateurIdCourant());
            Map<String, Object> l = new LinkedHashMap<>();
            l.put("annee", finPer.getYear());
            l.put("dotation", dot);
            l.put("cumul", cumul);
            l.put("vnc", ((BigDecimal) im.get("valeur_acquisition")).subtract(cumul));
            lignes.add(l);
            moisRestants -= mois;
            p = finPer.plusDays(1);
        }
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("planId", planId);
        r.put("methode", degressif ? "DEGRESSIF" : "LINEAIRE");
        r.put("annuites", lignes);
        return r;
    }

    /** Comptabilise les dotations prévues jusqu'à la date indiquée (journal des immobilisations). */
    @Transactional
    public Map<String, Object> comptabiliserDotations(LocalDate jusquAu) {
        Long entite = ctx.entiteId();
        scope.verifierEntite(entite);
        LocalDate d = jusquAu == null ? LocalDate.now() : jusquAu;
        List<Map<String, Object>> rows = jdbc.queryForList("SELECT a.*, i.compte_amortissement_id, i.compte_dotations_id, i.code_immobilisation, i.valeur_acquisition "
                + "FROM amortissements a JOIN immobilisations i ON i.id = a.immobilisation_id WHERE a.entite_id = ? AND a.statut = 'PREVU' AND a.date_fin_periode <= ? "
                + "AND a.deleted_at IS NULL ORDER BY a.date_fin_periode", entite, d);
        if (rows.isEmpty()) {
            throw new BusinessException("AMORTISSEMENT", "Aucune dotation à comptabiliser jusqu'au " + d + ".");
        }
        Map<LocalDate, List<Map<String, Object>>> parDate = new LinkedHashMap<>();
        for (Map<String, Object> r : rows) {
            parDate.computeIfAbsent(((Date) r.get("date_fin_periode")).toLocalDate(), k -> new ArrayList<>()).add(r);
        }
        int n = 0;
        List<String> pieces = new ArrayList<>();
        for (Map.Entry<LocalDate, List<Map<String, Object>>> e : parDate.entrySet()) {
            List<LigneGeneree> lignes = new ArrayList<>();
            for (Map<String, Object> r : e.getValue()) {
                BigDecimal m = (BigDecimal) r.get("montant_periode");
                Long dot = r.get("compte_dotations_id") != null ? lng(r.get("compte_dotations_id")) : parametres.compte(entite, "COMPTE_DOTATION_AMORTISSEMENT");
                Long amo = lng(r.get("compte_amortissement_id"));
                if (amo == null) {
                    throw new BusinessException("AMORTISSEMENT", "Compte d'amortissement manquant pour " + r.get("code_immobilisation"));
                }
                String lib = "Dotation " + e.getKey().getYear() + " — " + r.get("code_immobilisation");
                lignes.add(LigneGeneree.debit(dot, null, lib, m));
                lignes.add(LigneGeneree.credit(amo, null, lib, m));
            }
            PieceComptable p = compta.generer(entite, "JOURNAL_IMMOBILISATION", e.getKey(), "Dotations aux amortissements " + e.getKey().getYear(), "AMORTISSEMENT",
                    "patrimoine", "amortissements", 0L, lignes);
            pieces.add(p.getNumeroPiece());
            for (Map<String, Object> r : e.getValue()) {
                jdbc.update("UPDATE amortissements SET statut = 'COMPTABILISE', piece_comptable_id = ?, exercice_comptable_id = ?, periode_comptable_id = ?, "
                        + "valide_par = ?, date_validation = CURDATE(), updated_at = NOW() WHERE id = ?", p.getId(), p.getExerciceComptableId(), p.getPeriodeComptableId(),
                        SecurityUtils.utilisateurIdCourant(), r.get("id"));
                jdbc.update("UPDATE immobilisations SET valeur_comptable_nette = ?, updated_at = NOW() WHERE id = ?", r.get("valeur_comptable_nette"), r.get("immobilisation_id"));
                n++;
            }
        }
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("dotationsComptabilisees", n);
        r.put("pieces", pieces);
        return r;
    }

    /** Cession ou mise au rebut : sortie de l'actif, reprise des amortissements, constatation de la VNC et du prix. */
    @Transactional
    public Map<String, Object> ceder(Long id, LocalDate date, BigDecimal prix, String motif, Long acquereurId) {
        Map<String, Object> im = immo(id);
        if (!"EN_SERVICE".equals(im.get("statut"))) {
            throw new BusinessException("IMMOBILISATION", "Seule une immobilisation en service peut être cédée.");
        }
        Long entite = lng(im.get("entite_id"));
        LocalDate d = date == null ? LocalDate.now() : date;
        BigDecimal valeur = (BigDecimal) im.get("valeur_acquisition");
        BigDecimal cumul = MoneyUtils.nz(jdbc.queryForObject("SELECT COALESCE(SUM(montant_periode),0) FROM amortissements WHERE immobilisation_id = ? AND statut = 'COMPTABILISE'",
                BigDecimal.class, id));
        BigDecimal vnc = valeur.subtract(cumul);
        BigDecimal p = MoneyUtils.nz(prix);
        String lib = "Sortie " + im.get("code_immobilisation") + " — " + (motif == null ? "cession" : motif);
        List<LigneGeneree> lignes = new ArrayList<>();
        if (cumul.signum() > 0) {
            lignes.add(LigneGeneree.debit(lng(im.get("compte_amortissement_id")), null, lib, cumul));
        }
        if (vnc.signum() > 0) {
            lignes.add(LigneGeneree.debit(parametres.compteParNumero("649"), null, "VNC des immobilisations cédées", vnc));
        }
        lignes.add(LigneGeneree.credit(lng(im.get("compte_comptable_id")), null, lib, valeur));
        if (p.signum() > 0) {
            lignes.add(LigneGeneree.debit(parametres.compte(entite, "COMPTE_ATTENTE"), null, "Prix de cession à encaisser", p));
            lignes.add(LigneGeneree.credit(parametres.compteParNumero("749"), null, "Produit de cession", p));
        }
        PieceComptable piece = compta.generer(entite, "JOURNAL_IMMOBILISATION", d, lib, "CESSION", "patrimoine", "immobilisations", id, lignes);
        Long exo = piece.getExerciceComptableId();
        jdbc.update("INSERT INTO sorties_immobilisations (entite_id, immobilisation_id, exercice_comptable_id, numero_sortie, date_sortie, motif_sortie, description_motif, "
                        + "valeur_acquisition, cumul_amortissements, valeur_comptable_nette, prix_cession, devise_id, acquereur_id, piece_comptable_id, autorise_par, "
                        + "date_autorisation, execute_par, statut, created_at) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,CURDATE(),?,'VALIDEE',NOW())", entite, id, exo,
                numeros.prochainNumero(entite, "sorties_immobilisations"), d, p.signum() > 0 ? "CESSION" : "REBUT", motif, valeur, cumul, vnc, p, im.get("devise_id"),
                acquereurId, piece.getId(), SecurityUtils.utilisateurIdCourant(), SecurityUtils.utilisateurIdCourant());
        jdbc.update("DELETE FROM amortissements WHERE immobilisation_id = ? AND statut = 'PREVU'", id);
        jdbc.update("UPDATE immobilisations SET statut = 'SORTIE', valeur_comptable_nette = 0, updated_at = NOW() WHERE id = ?", id);
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("valeurNetteComptable", vnc);
        r.put("plusOuMoinsValue", p.subtract(vnc));
        r.put("numeroPiece", piece.getNumeroPiece());
        return r;
    }

    private Map<String, Object> immo(Long id) {
        List<Map<String, Object>> rs = jdbc.queryForList("SELECT * FROM immobilisations WHERE id = ? AND deleted_at IS NULL", id);
        if (rs.isEmpty()) {
            throw new BusinessException("IMMOBILISATION", "Immobilisation introuvable.");
        }
        scope.verifierEntite(lng(rs.get(0).get("entite_id")));
        return rs.get(0);
    }

    static Long lng(Object o) {
        return o == null ? null : ((Number) o).longValue();
    }
}
