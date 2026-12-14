package bi.cefore.rusi.paie.service;

import bi.cefore.rusi.audit.service.AuditService;
import bi.cefore.rusi.comptabilite.entity.PieceComptable;
import bi.cefore.rusi.comptabilite.service.ComptabilisationService;
import bi.cefore.rusi.comptabilite.service.ComptabilisationService.LigneGeneree;
import bi.cefore.rusi.referentiel.service.GenerateurNumeroService;
import bi.cefore.rusi.referentiel.service.ParametreService;
import bi.cefore.rusi.security.authorization.DataScopeService;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.util.JsonUtils;
import bi.cefore.rusi.shared.util.MoneyUtils;
import bi.cefore.rusi.shared.util.SecurityUtils;
import bi.cefore.rusi.tresorerie.service.TresorerieOperationService;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Date;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Moteur de paie : calcul reproductible des bulletins d'un lot (salaire de base issu de l'historique des rémunérations,
 * prorata entrée/sortie et absences non rémunérées, journaliers aux jours prestés, avantages, indemnités, primes,
 * heures supplémentaires, cotisations INSS salariales/patronales plafonnées, IPR par barème progressif, avances et prêts),
 * validation, comptabilisation (journal de paie) et paiement des salaires.
 */
@Service
public class MoteurPaieService {

    private static final BigDecimal TRENTE = BigDecimal.valueOf(30);
    private static final BigDecimal HEURES_MOIS = new BigDecimal("173.33");

    private final JdbcTemplate jdbc;
    private final GenerateurNumeroService numeros;
    private final ComptabilisationService compta;
    private final ParametreService parametres;
    private final TresorerieOperationService tresorerie;
    private final AuditService audit;
    private final DataScopeService scope;

    public MoteurPaieService(JdbcTemplate jdbc, GenerateurNumeroService numeros, ComptabilisationService compta, ParametreService parametres,
                             TresorerieOperationService tresorerie, AuditService audit, DataScopeService scope) {
        this.jdbc = jdbc;
        this.numeros = numeros;
        this.compta = compta;
        this.parametres = parametres;
        this.tresorerie = tresorerie;
        this.audit = audit;
        this.scope = scope;
    }

    /** Ligne de bulletin en cours de calcul. */
    private record Ligne(Long rubriqueId, String code, String libelle, String nature, BigDecimal base, BigDecimal taux, BigDecimal montant,
                         int ordre, boolean imposable, boolean cotisable, Long compteId) {
    }

    // ================================================================ calcul

    @Transactional
    public Map<String, Object> calculerLot(Long lotId) {
        Map<String, Object> lot = lot(lotId);
        String st = String.valueOf(lot.get("statut"));
        if (!"BROUILLON".equals(st) && !"CALCULE".equals(st)) {
            throw new BusinessException("LOT_PAIE", "Le lot est au statut " + st + " : recalcul impossible.");
        }
        Long entite = lng(lot.get("entite_id"));
        Map<String, Object> per = jdbc.queryForMap("SELECT * FROM periodes_paie WHERE id = ?", lot.get("periode_paie_id"));
        if (!"OUVERTE".equals(per.get("statut"))) {
            throw new BusinessException("PERIODE_PAIE", "La période de paie n'est pas ouverte.");
        }
        LocalDate debut = ((Date) per.get("date_debut")).toLocalDate();
        LocalDate fin = ((Date) per.get("date_fin")).toLocalDate();
        jdbc.update("DELETE FROM bulletins_paie_lignes WHERE bulletin_paie_id IN (SELECT id FROM bulletins_paie WHERE lot_paie_id = ? AND statut IN ('BROUILLON','CALCULE'))", lotId);
        jdbc.update("DELETE FROM cotisations_paie WHERE bulletin_paie_id IN (SELECT id FROM bulletins_paie WHERE lot_paie_id = ? AND statut IN ('BROUILLON','CALCULE'))", lotId);
        jdbc.update("DELETE FROM retenues_paie WHERE bulletin_paie_id IN (SELECT id FROM bulletins_paie WHERE lot_paie_id = ? AND statut IN ('BROUILLON','CALCULE'))", lotId);
        jdbc.update("UPDATE calculs_paie SET bulletin_paie_id = NULL WHERE lot_paie_id = ?", lotId);
        jdbc.update("DELETE FROM bulletins_paie WHERE lot_paie_id = ? AND statut IN ('BROUILLON','CALCULE')", lotId);
        Map<String, Map<String, Object>> rubriques = new HashMap<>();
        for (Map<String, Object> r : jdbc.queryForList("SELECT * FROM rubriques_paie WHERE (entite_id = ? OR entite_id IS NULL) AND deleted_at IS NULL AND est_actif = TRUE", entite)) {
            rubriques.put(String.valueOf(r.get("code")), r);
        }
        Long devise = lot.get("devise_id") != null ? lng(lot.get("devise_id")) : 1L;
        int dec = jdbc.queryForList("SELECT nombre_decimales FROM devises WHERE id = ?", Integer.class, devise).stream().findFirst().orElse(0);
        int nb = 0;
        BigDecimal tBrut = BigDecimal.ZERO;
        BigDecimal tRet = BigDecimal.ZERO;
        BigDecimal tNet = BigDecimal.ZERO;
        List<String> anomalies = new ArrayList<>();
        int version = jdbc.queryForObject("SELECT COALESCE(MAX(version_calcul),0) + 1 FROM calculs_paie WHERE lot_paie_id = ?", Integer.class, lotId);
        for (Map<String, Object> emp : jdbc.queryForList("SELECT e.*, cp.code AS categorie_code FROM employes e LEFT JOIN categories_personnel cp ON cp.id = e.categorie_personnel_id "
                + "WHERE e.entite_id = ? AND e.deleted_at IS NULL AND e.statut IN ('ACTIF','EN_CONGE') "
                + "AND (e.date_sortie IS NULL OR e.date_sortie >= ?) AND NOT EXISTS (SELECT 1 FROM bulletins_paie b WHERE b.employe_id = e.id AND b.lot_paie_id = ?) "
                + "ORDER BY e.matricule", entite, debut, lotId)) {
            Long empId = lng(emp.get("id"));
            try {
                Map<String, Object> res = calculerEmploye(entite, lotId, lng(lot.get("periode_paie_id")), emp, debut, fin, rubriques, devise, dec, version);
                tBrut = tBrut.add((BigDecimal) res.get("brut"));
                tRet = tRet.add((BigDecimal) res.get("retenues"));
                tNet = tNet.add((BigDecimal) res.get("net"));
                nb++;
            } catch (RuntimeException e) {
                anomalies.add(emp.get("matricule") + " " + emp.get("nom") + " : " + e.getMessage());
                jdbc.update("INSERT INTO calculs_paie (entite_id, lot_paie_id, employe_id, version_calcul, date_calcul, total_gains, total_retenues, net_calcule, "
                        + "resultat, message_erreur, calcule_par, created_at) VALUES (?,?,?,?,NOW(),0,0,0,'ERREUR',?,?,NOW())", entite, lotId, empId, version,
                        e.getMessage(), SecurityUtils.utilisateurIdCourant());
            }
        }
        jdbc.update("UPDATE lots_paie SET statut = 'CALCULE', nombre_employes = ?, total_brut = ?, total_retenues = ?, total_net = ?, updated_at = NOW() WHERE id = ?",
                nb, tBrut, tRet, tNet, lotId);
        audit.action("paie", "lots_paie", lotId, entite, "MODIFICATION", "Calcul de paie : " + nb + " bulletins, net " + tNet.toPlainString());
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("bulletins", nb);
        r.put("totalBrut", tBrut);
        r.put("totalRetenues", tRet);
        r.put("totalNet", tNet);
        r.put("anomalies", anomalies);
        return r;
    }

    private Map<String, Object> calculerEmploye(Long entite, Long lotId, Long periodeId, Map<String, Object> emp, LocalDate debut, LocalDate fin,
                                                Map<String, Map<String, Object>> rub, Long devise, int dec, int version) {
        Long empId = lng(emp.get("id"));
        List<BigDecimal> sal = jdbc.queryForList("SELECT nouveau_salaire_base FROM historique_remunerations WHERE employe_id = ? AND date_effet <= ? "
                + "AND deleted_at IS NULL ORDER BY date_effet DESC, id DESC LIMIT 1", BigDecimal.class, empId, fin);
        if (sal.isEmpty()) {
            throw new BusinessException("SALAIRE", "aucun salaire de base dans l'historique des rémunérations");
        }
        BigDecimal base = sal.get(0);
        Long contrat = jdbc.queryForList("SELECT id FROM contrats_travail WHERE employe_id = ? AND statut = 'ACTIF' AND date_debut <= ? "
                + "AND (date_fin IS NULL OR date_fin >= ?) AND deleted_at IS NULL ORDER BY date_debut DESC LIMIT 1", Long.class, empId, fin, debut)
                .stream().findFirst().orElse(null);
        String categorie = String.valueOf(emp.get("categorie_code"));
        BigDecimal joursTravailles = TRENTE;
        BigDecimal salaireBase;
        if ("JOURNALIER".equals(categorie)) {
            BigDecimal jours = jdbc.queryForObject("SELECT COUNT(*) FROM presences WHERE employe_id = ? AND date_presence BETWEEN ? AND ? "
                    + "AND statut IN ('PRESENT','RETARD','PARTIEL') AND deleted_at IS NULL", BigDecimal.class, empId, debut, fin);
            joursTravailles = MoneyUtils.nz(jours);
            salaireBase = base.multiply(joursTravailles);
        } else {
            LocalDate entree = emp.get("date_recrutement") == null ? null : ((Date) emp.get("date_recrutement")).toLocalDate();
            LocalDate sortie = emp.get("date_sortie") == null ? null : ((Date) emp.get("date_sortie")).toLocalDate();
            LocalDate d = entree != null && entree.isAfter(debut) ? entree : debut;
            LocalDate f = sortie != null && sortie.isBefore(fin) ? sortie : fin;
            long jours = Math.min(30, ChronoUnit.DAYS.between(d, f) + 1);
            if (d.equals(debut) && f.equals(fin)) {
                jours = 30;
            }
            BigDecimal absences = MoneyUtils.nz(jdbc.queryForObject("SELECT COALESCE(SUM(DATEDIFF(LEAST(a.date_fin, ?), GREATEST(a.date_debut, ?)) + 1), 0) "
                    + "FROM absences a JOIN types_absences t ON t.id = a.type_absence_id WHERE a.employe_id = ? AND a.date_debut <= ? AND a.date_fin >= ? "
                    + "AND t.impacte_paie = TRUE AND t.est_remuneree = FALSE AND a.statut IN ('APPROUVEE','JUSTIFIEE','NON_JUSTIFIEE') AND a.deleted_at IS NULL",
                    BigDecimal.class, fin, debut, empId, fin, debut));
            joursTravailles = BigDecimal.valueOf(Math.max(0, jours)).subtract(absences).max(BigDecimal.ZERO);
            salaireBase = base.multiply(joursTravailles).divide(TRENTE, 6, RoundingMode.HALF_UP);
        }
        List<Ligne> lignes = new ArrayList<>();
        lignes.add(ligne(rub, "SAL_BASE", null, salaireBase, base, null, dec));
        BigDecimal tauxHoraire = base.divide(HEURES_MOIS, 6, RoundingMode.HALF_UP);
        java.util.Set<String> rubriquesAgent = new java.util.HashSet<>();
        for (Map<String, Object> a : jdbc.queryForList("SELECT * FROM avantages_personnel WHERE employe_id = ? AND statut = 'ACTIF' AND nature_avantage = 'MONETAIRE' "
                + "AND date_debut <= ? AND (date_fin IS NULL OR date_fin >= ?) AND deleted_at IS NULL", empId, fin, debut)) {
            String code = a.get("rubrique_id") != null ? codeRubrique(rub, lng(a.get("rubrique_id"))) : codeAvantage(String.valueOf(a.get("type_avantage")));
            BigDecimal tauxBase = (BigDecimal) a.get("taux_base");
            if (tauxBase != null && tauxBase.signum() > 0) {
                // avantage exprimé en % du salaire de base (ex. indemnité de recherche 30 %)
                lignes.add(ligne(rub, code, String.valueOf(a.get("libelle")), MoneyUtils.pourcentage(salaireBase, tauxBase), salaireBase, tauxBase, dec));
            } else {
                lignes.add(ligne(rub, code, String.valueOf(a.get("libelle")), (BigDecimal) a.get("valeur"), null, null, dec));
            }
            rubriquesAgent.add(code);
        }
        // rubriques par défaut de la catégorie de personnel (liste de paie CEFORE-RUSI : ANAL 6 %, logement 60 %…),
        // sauf si l'agent a déjà un avantage sur la même rubrique (montant ou taux propre à l'agent)
        if (emp.get("categorie_personnel_id") != null) {
            for (Map<String, Object> d : jdbc.queryForList("SELECT rc.taux_defaut, rc.montant_defaut, r.code FROM rubriques_categories_personnel rc "
                    + "JOIN rubriques_paie r ON r.id = rc.rubrique_id WHERE rc.categorie_personnel_id = ? AND rc.deleted_at IS NULL AND r.deleted_at IS NULL "
                    + "AND r.est_actif = TRUE AND r.nature = 'GAIN' AND (rc.date_debut IS NULL OR rc.date_debut <= ?) AND (rc.date_fin IS NULL OR rc.date_fin >= ?) "
                    + "ORDER BY r.ordre_affichage", lng(emp.get("categorie_personnel_id")), fin, debut)) {
                String code = String.valueOf(d.get("code"));
                if (rubriquesAgent.contains(code) || !rub.containsKey(code)) {
                    continue;
                }
                BigDecimal taux = (BigDecimal) d.get("taux_defaut");
                BigDecimal montant = taux != null && taux.signum() > 0 ? MoneyUtils.pourcentage(salaireBase, taux) : MoneyUtils.nz((BigDecimal) d.get("montant_defaut"));
                if (montant.signum() > 0) {
                    lignes.add(ligne(rub, code, null, montant, taux != null && taux.signum() > 0 ? salaireBase : null, taux, dec));
                }
            }
        }
        for (Map<String, Object> i : jdbc.queryForList("SELECT * FROM indemnites_personnel WHERE employe_id = ? AND statut = 'APPROUVEE' AND deleted_at IS NULL "
                + "AND (periode_paie_id = ? OR (periode_paie_id IS NULL AND date_attribution BETWEEN ? AND ?))", empId, periodeId, debut, fin)) {
            lignes.add(ligne(rub, codeRubrique(rub, lng(i.get("rubrique_id"))), String.valueOf(i.get("libelle")), (BigDecimal) i.get("montant"), null, null, dec));
        }
        for (Map<String, Object> p : jdbc.queryForList("SELECT * FROM primes_personnel WHERE employe_id = ? AND statut = 'APPROUVEE' AND deleted_at IS NULL "
                + "AND (periode_paie_id = ? OR (periode_paie_id IS NULL AND date_attribution BETWEEN ? AND ?))", empId, periodeId, debut, fin)) {
            lignes.add(ligne(rub, codeRubrique(rub, lng(p.get("rubrique_id"))), String.valueOf(p.get("libelle")), (BigDecimal) p.get("montant"), null, null, dec));
        }
        for (Map<String, Object> h : jdbc.queryForList("SELECT * FROM heures_supplementaires WHERE employe_id = ? AND statut = 'APPROUVEE' AND deleted_at IS NULL "
                + "AND date_travail BETWEEN ? AND ?", empId, debut, fin)) {
            BigDecimal m = (BigDecimal) h.get("montant_estime");
            if (m == null || m.signum() == 0) {
                BigDecimal maj = h.get("taux_majoration") == null ? BigDecimal.valueOf(25) : (BigDecimal) h.get("taux_majoration");
                m = ((BigDecimal) h.get("nombre_heures")).multiply(tauxHoraire).multiply(BigDecimal.ONE.add(maj.divide(MoneyUtils.CENT, 6, RoundingMode.HALF_UP)));
            }
            lignes.add(ligne(rub, "HEURES_SUP", "Heures supplémentaires du " + h.get("date_travail"), m, (BigDecimal) h.get("nombre_heures"), null, dec));
        }
        BigDecimal brut = BigDecimal.ZERO;
        BigDecimal brutCotisable = BigDecimal.ZERO;
        BigDecimal brutImposable = BigDecimal.ZERO;
        BigDecimal primes = BigDecimal.ZERO;
        BigDecimal indemnites = BigDecimal.ZERO;
        for (Ligne l : lignes) {
            brut = brut.add(l.montant());
            if (l.cotisable()) {
                brutCotisable = brutCotisable.add(l.montant());
            }
            if (l.imposable()) {
                Object ti = rub.containsKey(l.code()) ? rub.get(l.code()).get("taux_imposable") : null;
                brutImposable = brutImposable.add(ti == null ? l.montant() : MoneyUtils.pourcentage(l.montant(), new BigDecimal(String.valueOf(ti))));
            }
            if (l.code().startsWith("PRIME") || "HEURES_SUP".equals(l.code())) {
                primes = primes.add(l.montant());
            } else if (!"SAL_BASE".equals(l.code())) {
                indemnites = indemnites.add(l.montant());
            }
        }
        // ---- cotisations sociales
        BigDecimal cotSal = BigDecimal.ZERO;
        List<Object[]> cotisations = new ArrayList<>();
        for (Map<String, Object> t : jdbc.queryForList("SELECT * FROM taux_cotisations WHERE (entite_id = ? OR entite_id IS NULL) AND est_actif = TRUE AND deleted_at IS NULL "
                + "AND date_debut <= ? AND (date_fin IS NULL OR date_fin >= ?)", entite, fin, debut)) {
            BigDecimal assiette = brutCotisable;
            if (t.get("rubriques_exclues") != null) {
                // assiette CEFORE-RUSI : brut moins les rubriques listées (ex. MFP : hors logement et allocations familiales)
                java.util.Set<String> exclues = new java.util.HashSet<>();
                for (String x : String.valueOf(t.get("rubriques_exclues")).split(",")) {
                    if (!x.isBlank()) {
                        exclues.add(x.trim().toUpperCase());
                    }
                }
                assiette = BigDecimal.ZERO;
                for (Ligne l : lignes) {
                    if ("GAIN".equals(l.nature()) && !exclues.contains(l.code().toUpperCase())) {
                        assiette = assiette.add(l.montant());
                    }
                }
            }
            if (t.get("plafond") != null && ((BigDecimal) t.get("plafond")).signum() > 0) {
                assiette = assiette.min((BigDecimal) t.get("plafond"));
            }
            BigDecimal ts = MoneyUtils.nz((BigDecimal) t.get("taux_salarial"));
            BigDecimal tp = MoneyUtils.nz((BigDecimal) t.get("taux_patronal"));
            BigDecimal ms = MoneyUtils.arrondir(MoneyUtils.pourcentage(assiette, ts), dec);
            BigDecimal mp = MoneyUtils.arrondir(MoneyUtils.pourcentage(assiette, tp), dec);
            String code = String.valueOf(t.get("code"));
            if (ms.signum() > 0) {
                String rc = rub.containsKey(code + "_SAL") ? code + "_SAL" : ("INSS_PENSION".equals(code) ? "INSS_PENSION_SAL" : code);
                lignes.add(new Ligne(rubId(rub, rc), rc, String.valueOf(t.get("libelle")) + " (part salariale)", "RETENUE", assiette, ts, ms, ordre(rub, rc, 100),
                        false, false, compte(rub, rc)));
                cotSal = cotSal.add(ms);
            }
            if (mp.signum() > 0) {
                String rc = "INSS_PENSION".equals(code) ? "INSS_PENSION_PAT" : ("INSS_RISQUES".equals(code) ? "INSS_RISQUE_PAT" : code + "_PAT");
                lignes.add(new Ligne(rubId(rub, rc), rc, String.valueOf(t.get("libelle")) + " (part patronale)", "COTISATION_PATRONALE", assiette, tp, mp,
                        ordre(rub, rc, 110), false, false, compte(rub, rc)));
            }
            cotisations.add(new Object[] {t.get("id"), t.get("organisme_id"), assiette, ts, ms, tp, mp});
        }
        // ---- impôt professionnel sur les rémunérations
        BigDecimal baseIpr = brutImposable.subtract(cotSal).max(BigDecimal.ZERO);
        BigDecimal ipr = MoneyUtils.arrondir(impot(entite, baseIpr, fin), dec);
        if (ipr.signum() > 0) {
            lignes.add(new Ligne(rubId(rub, "IPR"), "IPR", "Impôt professionnel sur les rémunérations", "RETENUE", baseIpr, null, ipr, ordre(rub, "IPR", 130),
                    false, false, compte(rub, "IPR")));
        }
        // ---- autres retenues
        BigDecimal autres = BigDecimal.ZERO;
        List<Object[]> retenues = new ArrayList<>();
        BigDecimal baseAvecAnal = BigDecimal.ZERO;
        for (Ligne l : lignes) {
            if ("SAL_BASE".equals(l.code()) || "ANAL".equals(l.code())) {
                baseAvecAnal = baseAvecAnal.add(l.montant());
            }
        }
        for (Map<String, Object> r : jdbc.queryForList("SELECT * FROM retenues_personnel WHERE employe_id = ? AND statut = 'APPROUVEE' AND deleted_at IS NULL "
                + "AND (periode_paie_id = ? OR (periode_paie_id IS NULL AND date_application BETWEEN ? AND ?) "
                + "OR (COALESCE(est_recurrente, FALSE) = TRUE AND periode_paie_id IS NULL AND date_application <= ?))", empId, periodeId, debut, fin, fin)) {
            String code = codeRubrique(rub, lng(r.get("rubrique_id")));
            BigDecimal tauxBase = (BigDecimal) r.get("taux_base");
            BigDecimal m = tauxBase != null && tauxBase.signum() > 0
                    ? MoneyUtils.arrondir(MoneyUtils.pourcentage(baseAvecAnal, tauxBase), dec) // ex. cotisation crédit 8 % du salaire de base avec ANAL
                    : (BigDecimal) r.get("montant");
            lignes.add(new Ligne(lng(r.get("rubrique_id")), code, String.valueOf(r.get("libelle")), "RETENUE", null, null, m, ordre(rub, code, 160), false, false, compte(rub, code)));
            autres = autres.add(m);
            retenues.add(new Object[] {lng(r.get("rubrique_id")), null, null, "AUTRE", String.valueOf(r.get("libelle")), m});
        }
        for (Map<String, Object> a : jdbc.queryForList("SELECT * FROM avances_salaire WHERE employe_id = ? AND statut IN ('APPROUVEE','DECAISSEE') AND deleted_at IS NULL "
                + "AND COALESCE(montant_restant, montant_accorde) > 0", empId)) {
            BigDecimal accorde = MoneyUtils.nz((BigDecimal) a.get("montant_accorde"));
            BigDecimal restant = a.get("montant_restant") == null ? accorde : (BigDecimal) a.get("montant_restant");
            int n = a.get("nombre_echeances") == null ? 1 : Math.max(1, ((Number) a.get("nombre_echeances")).intValue());
            BigDecimal ech = MoneyUtils.arrondir(accorde.divide(BigDecimal.valueOf(n), 6, RoundingMode.HALF_UP), dec).min(restant);
            lignes.add(new Ligne(rubId(rub, "AVANCE_SALAIRE"), "AVANCE_SALAIRE", "Remboursement avance " + a.get("numero_avance"), "RETENUE", null, null, ech,
                    ordre(rub, "AVANCE_SALAIRE", 140), false, false, compte(rub, "AVANCE_SALAIRE")));
            autres = autres.add(ech);
            retenues.add(new Object[] {rubId(rub, "AVANCE_SALAIRE"), a.get("id"), null, "AVANCE", "Avance " + a.get("numero_avance"), ech});
        }
        for (Map<String, Object> e : jdbc.queryForList("SELECT r.*, p.numero_pret FROM remboursements_prets r JOIN prets_personnel p ON p.id = r.pret_id "
                + "WHERE p.employe_id = ? AND r.statut IN ('A_PAYER','EN_RETARD') AND r.deleted_at IS NULL AND (r.periode_paie_id = ? OR r.date_echeance <= ?)",
                empId, periodeId, fin)) {
            BigDecimal m = MoneyUtils.nz((BigDecimal) e.get("montant_capital")).add(MoneyUtils.nz((BigDecimal) e.get("montant_interet")));
            lignes.add(new Ligne(rubId(rub, "PRET"), "PRET", "Échéance prêt " + e.get("numero_pret") + " n°" + e.get("numero_echeance"), "RETENUE", null, null, m,
                    ordre(rub, "PRET", 150), false, false, compte(rub, "PRET")));
            autres = autres.add(m);
            retenues.add(new Object[] {rubId(rub, "PRET"), null, e.get("id"), "PRET", "Prêt " + e.get("numero_pret"), m});
        }
        BigDecimal totalRetenues = cotSal.add(ipr).add(autres);
        BigDecimal net = brut.subtract(totalRetenues);
        if (net.signum() < 0) {
            throw new BusinessException("NET_NEGATIF", "net à payer négatif (" + net.toPlainString() + ") : vérifiez les retenues");
        }
        String numero = numeros.prochainNumero(entite, "bulletins_paie");
        jdbc.update("INSERT INTO bulletins_paie (entite_id, employe_id, periode_paie_id, lot_paie_id, contrat_id, numero_bulletin, date_calcul, salaire_base, "
                        + "total_primes, total_indemnites, total_avantages, salaire_brut, total_cotisations_salariales, total_impots, total_autres_retenues, total_retenues, "
                        + "salaire_net, devise_id, jours_travailles, jours_absence, statut, created_at, created_by) "
                        + "VALUES (?,?,?,?,?,?,NOW(),?,?,?,0,?,?,?,?,?,?,?,?,?,'CALCULE',NOW(),?)", entite, empId, periodeId, lotId, contrat, numero,
                MoneyUtils.arrondir(salaireBase, dec), primes, indemnites, brut, cotSal, ipr, autres, totalRetenues, net, devise, joursTravailles,
                TRENTE.subtract(joursTravailles).max(BigDecimal.ZERO), SecurityUtils.utilisateurIdCourant());
        Long bulletinId = jdbc.queryForObject("SELECT id FROM bulletins_paie WHERE entite_id = ? AND numero_bulletin = ?", Long.class, entite, numero);
        for (Ligne l : lignes) {
            if (l.montant().signum() == 0 || l.rubriqueId() == null) {
                continue;
            }
            jdbc.update("INSERT INTO bulletins_paie_lignes (bulletin_paie_id, rubrique_id, code_rubrique, libelle, nature, base_calcul, taux, quantite, montant, "
                    + "ordre_affichage, created_at) VALUES (?,?,?,?,?,?,?,1,?,?,NOW())", bulletinId, l.rubriqueId(), l.code(), tronquer(l.libelle(), 150), l.nature(),
                    MoneyUtils.nz(l.base()), l.taux(), l.montant(), l.ordre());
        }
        for (Object[] c : cotisations) {
            jdbc.update("INSERT INTO cotisations_paie (entite_id, bulletin_paie_id, taux_cotisation_id, organisme_id, base_cotisation, taux_salarial, montant_salarial, "
                    + "taux_patronal, montant_patronal, devise_id, created_at) VALUES (?,?,?,?,?,?,?,?,?,?,NOW())", entite, bulletinId, c[0], c[1], c[2], c[3], c[4], c[5], c[6], devise);
        }
        for (Object[] r : retenues) {
            if (r[0] == null) {
                continue;
            }
            jdbc.update("INSERT INTO retenues_paie (entite_id, bulletin_paie_id, rubrique_id, avance_salaire_id, remboursement_pret_id, type_retenue, libelle, montant, "
                    + "devise_id, statut, created_at) VALUES (?,?,?,?,?,?,?,?,?,'CALCULEE',NOW())", entite, bulletinId, r[0], r[1], r[2], r[3], tronquer((String) r[4], 150), r[5], devise);
        }
        Map<String, Object> details = new LinkedHashMap<>();
        details.put("salaireBaseContractuel", base);
        details.put("joursTravailles", joursTravailles);
        details.put("brutCotisable", brutCotisable);
        details.put("baseIpr", baseIpr);
        jdbc.update("INSERT INTO calculs_paie (entite_id, lot_paie_id, employe_id, bulletin_paie_id, version_calcul, date_calcul, details_calcul, total_gains, "
                + "total_retenues, net_calcule, resultat, calcule_par, created_at) VALUES (?,?,?,?,?,NOW(),?,?,?,?,'REUSSI',?,NOW())", entite, lotId, empId, bulletinId,
                version, JsonUtils.versJson(details), brut, totalRetenues, net, SecurityUtils.utilisateurIdCourant());
        Map<String, Object> r = new HashMap<>();
        r.put("brut", brut);
        r.put("retenues", totalRetenues);
        r.put("net", net);
        return r;
    }

    /** Barème progressif IPR (tranches de baremes_paie_lignes, barème de type IMPOT actif). */
    BigDecimal impot(Long entite, BigDecimal base, LocalDate date) {
        List<Long> b = jdbc.queryForList("SELECT id FROM baremes_paie WHERE (entite_id = ? OR entite_id IS NULL) AND type_bareme = 'IMPOT' AND statut = 'ACTIF' "
                + "AND date_debut_application <= ? AND (date_fin_application IS NULL OR date_fin_application >= ?) AND deleted_at IS NULL ORDER BY date_debut_application DESC LIMIT 1",
                Long.class, entite, date, date);
        if (b.isEmpty()) {
            return BigDecimal.ZERO;
        }
        BigDecimal total = BigDecimal.ZERO;
        for (Map<String, Object> t : jdbc.queryForList("SELECT * FROM baremes_paie_lignes WHERE bareme_id = ? AND deleted_at IS NULL ORDER BY borne_inferieure", b.get(0))) {
            BigDecimal inf = MoneyUtils.nz((BigDecimal) t.get("borne_inferieure"));
            BigDecimal sup = (BigDecimal) t.get("borne_superieure");
            if (base.compareTo(inf) <= 0) {
                break;
            }
            BigDecimal tranche = (sup == null ? base : base.min(sup)).subtract(inf);
            total = total.add(MoneyUtils.pourcentage(tranche, MoneyUtils.nz((BigDecimal) t.get("taux")))).add(MoneyUtils.nz((BigDecimal) t.get("montant_fixe")))
                    .subtract(MoneyUtils.nz((BigDecimal) t.get("montant_deduction")));
        }
        return total.max(BigDecimal.ZERO);
    }

    // ================================================================ validation, comptabilisation, paiement

    @Transactional
    public void validerLot(Long lotId) {
        Map<String, Object> lot = lot(lotId);
        if (!"CALCULE".equals(lot.get("statut")) && !"EN_VALIDATION".equals(lot.get("statut"))) {
            throw new BusinessException("LOT_PAIE", "Le lot doit être calculé avant validation.");
        }
        jdbc.update("UPDATE bulletins_paie SET statut = 'VALIDE', valide_par = ?, date_validation = NOW(), updated_at = NOW() WHERE lot_paie_id = ? AND statut = 'CALCULE'",
                SecurityUtils.utilisateurIdCourant(), lotId);
        jdbc.update("UPDATE lots_paie SET statut = 'VALIDE', valide_par = ?, date_validation = NOW(), updated_at = NOW() WHERE id = ?", SecurityUtils.utilisateurIdCourant(), lotId);
        jdbc.update("UPDATE retenues_paie SET statut = 'VALIDEE' WHERE bulletin_paie_id IN (SELECT id FROM bulletins_paie WHERE lot_paie_id = ?)", lotId);
        Map<String, Object> per = jdbc.queryForMap("SELECT * FROM periodes_paie WHERE id = ?", lot.get("periode_paie_id"));
        jdbc.update("UPDATE primes_personnel SET statut = 'INTEGREE_PAIE' WHERE statut = 'APPROUVEE' AND employe_id IN (SELECT employe_id FROM bulletins_paie WHERE lot_paie_id = ?) "
                + "AND (periode_paie_id = ? OR (periode_paie_id IS NULL AND date_attribution BETWEEN ? AND ?))", lotId, per.get("id"), per.get("date_debut"), per.get("date_fin"));
        jdbc.update("UPDATE indemnites_personnel SET statut = 'INTEGREE_PAIE' WHERE statut = 'APPROUVEE' AND employe_id IN (SELECT employe_id FROM bulletins_paie WHERE lot_paie_id = ?) "
                + "AND (periode_paie_id = ? OR (periode_paie_id IS NULL AND date_attribution BETWEEN ? AND ?))", lotId, per.get("id"), per.get("date_debut"), per.get("date_fin"));
        jdbc.update("UPDATE retenues_personnel SET statut = 'INTEGREE_PAIE' WHERE statut = 'APPROUVEE' AND COALESCE(est_recurrente, FALSE) = FALSE AND employe_id IN (SELECT employe_id FROM bulletins_paie WHERE lot_paie_id = ?) "
                + "AND (periode_paie_id = ? OR (periode_paie_id IS NULL AND date_application BETWEEN ? AND ?))", lotId, per.get("id"), per.get("date_debut"), per.get("date_fin"));
        jdbc.update("UPDATE heures_supplementaires SET statut = 'PAYEE' WHERE statut = 'APPROUVEE' AND employe_id IN (SELECT employe_id FROM bulletins_paie WHERE lot_paie_id = ?) "
                + "AND date_travail BETWEEN ? AND ?", lotId, per.get("date_debut"), per.get("date_fin"));
        for (Map<String, Object> r : jdbc.queryForList("SELECT * FROM retenues_paie WHERE bulletin_paie_id IN (SELECT id FROM bulletins_paie WHERE lot_paie_id = ?)", lotId)) {
            if (r.get("avance_salaire_id") != null) {
                jdbc.update("UPDATE avances_salaire SET montant_rembourse = montant_rembourse + ?, montant_restant = COALESCE(montant_restant, montant_accorde) - ?, "
                        + "statut = CASE WHEN COALESCE(montant_restant, montant_accorde) - ? <= 0 THEN 'REMBOURSEE' ELSE statut END WHERE id = ?",
                        r.get("montant"), r.get("montant"), r.get("montant"), r.get("avance_salaire_id"));
            }
            if (r.get("remboursement_pret_id") != null) {
                jdbc.update("UPDATE remboursements_prets SET statut = 'PAYE', montant_paye = ?, date_paiement = CURDATE(), periode_paie_id = ? WHERE id = ?",
                        r.get("montant"), per.get("id"), r.get("remboursement_pret_id"));
            }
        }
        audit.action("paie", "lots_paie", lotId, lng(lot.get("entite_id")), "VALIDATION", "Lot de paie validé");
    }

    /**
     * Écriture de paie : charges (661/663/664) contre dettes sociales (431), fiscales (4471), avances (421) et net dû au personnel (422 par salarié).
     */
    @Transactional
    public Map<String, Object> comptabiliserLot(Long lotId) {
        Map<String, Object> lot = lot(lotId);
        if (!"VALIDE".equals(lot.get("statut"))) {
            throw new BusinessException("LOT_PAIE", "Seul un lot validé peut être comptabilisé.");
        }
        Long existe = jdbc.queryForObject("SELECT COUNT(*) FROM generations_comptables WHERE source_table = 'lots_paie' AND source_id = ?", Long.class, lotId);
        if (existe != null && existe > 0) {
            throw new BusinessException("LOT_PAIE", "Ce lot est déjà comptabilisé.");
        }
        Long entite = lng(lot.get("entite_id"));
        Map<Long, BigDecimal> debits = new LinkedHashMap<>();
        Map<Long, BigDecimal> credits = new LinkedHashMap<>();
        for (Map<String, Object> l : jdbc.queryForList("SELECT bl.nature, bl.montant, r.compte_comptable_id FROM bulletins_paie_lignes bl "
                + "JOIN bulletins_paie b ON b.id = bl.bulletin_paie_id JOIN rubriques_paie r ON r.id = bl.rubrique_id WHERE b.lot_paie_id = ? AND b.statut = 'VALIDE'", lotId)) {
            String nature = String.valueOf(l.get("nature"));
            BigDecimal m = (BigDecimal) l.get("montant");
            Long cpt = lng(l.get("compte_comptable_id"));
            if ("GAIN".equals(nature)) {
                debits.merge(cpt != null ? cpt : parametres.compte(entite, "COMPTE_SALAIRES"), m, BigDecimal::add);
            } else if ("RETENUE".equals(nature)) {
                credits.merge(cpt != null ? cpt : parametres.compte(entite, "COMPTE_PERSONNEL_DU"), m, BigDecimal::add);
            } else if ("COTISATION_PATRONALE".equals(nature)) {
                debits.merge(cpt != null ? cpt : parametres.compte(entite, "COMPTE_CHARGES_SOCIALES"), m, BigDecimal::add);
                credits.merge(parametres.compte(entite, "COMPTE_INSS"), m, BigDecimal::add);
            }
        }
        List<LigneGeneree> lignes = new ArrayList<>();
        Map<String, Object> per = jdbc.queryForMap("SELECT * FROM periodes_paie WHERE id = ?", lot.get("periode_paie_id"));
        String lib = "Paie " + per.get("libelle");
        for (Map.Entry<Long, BigDecimal> e : debits.entrySet()) {
            lignes.add(LigneGeneree.debit(e.getKey(), null, lib, e.getValue()));
        }
        for (Map.Entry<Long, BigDecimal> e : credits.entrySet()) {
            lignes.add(LigneGeneree.credit(e.getKey(), null, lib, e.getValue()));
        }
        Long compteNet = parametres.compte(entite, "COMPTE_PERSONNEL_DU");
        BigDecimal totalNet = BigDecimal.ZERO;
        for (Map<String, Object> b : jdbc.queryForList("SELECT b.salaire_net, e.tiers_id, e.matricule, e.nom FROM bulletins_paie b JOIN employes e ON e.id = b.employe_id "
                + "WHERE b.lot_paie_id = ? AND b.statut = 'VALIDE'", lotId)) {
            lignes.add(LigneGeneree.credit(compteNet, lng(b.get("tiers_id")), "Net à payer " + b.get("matricule") + " " + b.get("nom"), (BigDecimal) b.get("salaire_net")));
            totalNet = totalNet.add((BigDecimal) b.get("salaire_net"));
        }
        LocalDate date = ((Date) per.get("date_fin")).toLocalDate();
        PieceComptable p = compta.generer(entite, "JOURNAL_PAIE", date, lib, "PAIE", "paie", "lots_paie", lotId, lignes);
        audit.action("paie", "lots_paie", lotId, entite, "VALIDATION", "Paie comptabilisée : pièce " + p.getNumeroPiece());
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("pieceId", p.getId());
        r.put("numeroPiece", p.getNumeroPiece());
        r.put("totalNet", totalNet);
        return r;
    }

    /**
     * Paiement des salaires d'un lot par virement (ou caisse) : écriture 422 / 521 et suivi par bulletin.
     */
    @Transactional
    public Map<String, Object> payerLot(Long lotId, Long compteBancaireId, Long caisseId, LocalDate date) {
        Map<String, Object> lot = lot(lotId);
        if (!"VALIDE".equals(lot.get("statut"))) {
            throw new BusinessException("LOT_PAIE", "Seul un lot validé peut être payé.");
        }
        Long entite = lng(lot.get("entite_id"));
        TresorerieOperationService.Tresor t = tresorerie.tresor(entite, compteBancaireId, caisseId);
        LocalDate d = date == null ? LocalDate.now() : date;
        Long compteNet = parametres.compte(entite, "COMPTE_PERSONNEL_DU");
        List<LigneGeneree> lignes = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;
        List<Map<String, Object>> bulletins = jdbc.queryForList("SELECT b.*, e.tiers_id, e.matricule FROM bulletins_paie b JOIN employes e ON e.id = b.employe_id "
                + "WHERE b.lot_paie_id = ? AND b.statut = 'VALIDE'", lotId);
        if (bulletins.isEmpty()) {
            throw new BusinessException("LOT_PAIE", "Aucun bulletin validé à payer.");
        }
        for (Map<String, Object> b : bulletins) {
            BigDecimal net = (BigDecimal) b.get("salaire_net");
            lignes.add(LigneGeneree.debit(compteNet, lng(b.get("tiers_id")), "Salaire " + b.get("matricule"), net));
            total = total.add(net);
        }
        String lib = "Paiement des salaires — lot " + lot.get("numero_lot");
        lignes.add(LigneGeneree.credit(t.compteComptableId(), null, lib, total));
        PieceComptable p = compta.genererSurJournal(entite, t.journalId(), d, lib, "PAIEMENT_SALAIRES", "paie", "lots_paie", lotId, lignes);
        tresorerie.mouvement(entite, t, null, "PAIEMENT_SALAIRES", "SORTIE", d, total, lib, String.valueOf(lot.get("numero_lot")), p.getId());
        Long mode = jdbc.queryForList("SELECT id FROM modes_paiement WHERE code = ? LIMIT 1", Long.class, caisseId != null ? "ESPECES" : "VIREMENT").stream().findFirst().orElse(null);
        for (Map<String, Object> b : bulletins) {
            jdbc.update("INSERT INTO paiements_salaires (entite_id, bulletin_paie_id, employe_id, numero_paiement, date_paiement, montant_a_payer, montant_paye, devise_id, "
                            + "mode_paiement_id, compte_bancaire_id, statut, execute_par, created_at) VALUES (?,?,?,?,?,?,?,?,?,?,'PAYE',?,NOW())", entite, b.get("id"),
                    b.get("employe_id"), numeros.prochainNumero(entite, "paiements_salaires"), d, b.get("salaire_net"), b.get("salaire_net"), b.get("devise_id"), mode,
                    compteBancaireId, SecurityUtils.utilisateurIdCourant());
        }
        jdbc.update("UPDATE bulletins_paie SET statut = 'PAYE', updated_at = NOW() WHERE lot_paie_id = ? AND statut = 'VALIDE'", lotId);
        audit.action("paie", "lots_paie", lotId, entite, "VALIDATION", "Salaires payés : " + total.toPlainString());
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("bulletinsPayes", bulletins.size());
        r.put("total", total);
        r.put("numeroPiece", p.getNumeroPiece());
        return r;
    }

    /**
     * Livre de paie / récapitulatif par rubrique.
     */
    public Map<String, Object> recapitulatif(Long lotId) {
        Map<String, Object> lot = lot(lotId);
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("lot", lot);
        r.put("bulletins", jdbc.queryForList("SELECT b.id, b.numero_bulletin, e.matricule, CONCAT(e.nom, ' ', e.prenom) AS employe, b.salaire_base, b.salaire_brut, "
                + "b.total_cotisations_salariales, b.total_impots, b.total_autres_retenues, b.salaire_net, b.statut FROM bulletins_paie b JOIN employes e ON e.id = b.employe_id "
                + "WHERE b.lot_paie_id = ? ORDER BY e.matricule", lotId));
        r.put("parRubrique", jdbc.queryForList("SELECT bl.code_rubrique, MAX(bl.libelle) AS libelle, bl.nature, SUM(bl.montant) AS total, COUNT(*) AS nombre "
                + "FROM bulletins_paie_lignes bl JOIN bulletins_paie b ON b.id = bl.bulletin_paie_id WHERE b.lot_paie_id = ? GROUP BY bl.code_rubrique, bl.nature "
                + "ORDER BY MIN(bl.ordre_affichage)", lotId));
        r.put("anomalies", jdbc.queryForList("SELECT c.message_erreur, e.matricule, e.nom FROM calculs_paie c JOIN employes e ON e.id = c.employe_id "
                + "WHERE c.lot_paie_id = ? AND c.resultat = 'ERREUR' AND c.version_calcul = (SELECT MAX(version_calcul) FROM calculs_paie WHERE lot_paie_id = ?)", lotId, lotId));
        return r;
    }

    // ================================================================ outils

    private Ligne ligne(Map<String, Map<String, Object>> rub, String code, String libelle, BigDecimal montant, BigDecimal base, BigDecimal taux, int dec) {
        Map<String, Object> r = rub.get(code);
        if (r == null) {
            r = rub.get("SAL_BASE".equals(code) ? code : "IND_FONCTION");
        }
        if (r == null) {
            throw new BusinessException("RUBRIQUE", "rubrique de paie introuvable : " + code);
        }
        return new Ligne(lng(r.get("id")), String.valueOf(r.get("code")), libelle == null ? String.valueOf(r.get("libelle")) : libelle,
                String.valueOf(r.get("nature")), base, taux, MoneyUtils.arrondir(montant, dec), ((Number) r.get("ordre_affichage")).intValue(),
                vrai(r.get("est_imposable")), vrai(r.get("est_cotisable")), lng(r.get("compte_comptable_id")));
    }

    private static String codeRubrique(Map<String, Map<String, Object>> rub, Long id) {
        for (Map<String, Object> r : rub.values()) {
            if (id != null && id.equals(lng(r.get("id")))) {
                return String.valueOf(r.get("code"));
            }
        }
        return "IND_FONCTION";
    }

    private static String codeAvantage(String type) {
        switch (type) {
            case "LOGEMENT":
                return "IND_LOGEMENT";
            case "TRANSPORT":
            case "VEHICULE":
                return "IND_TRANSPORT";
            case "TELEPHONE":
                return "IND_COMMUNICATION";
            default:
                return "IND_FONCTION";
        }
    }

    private static Long rubId(Map<String, Map<String, Object>> rub, String code) {
        Map<String, Object> r = rub.get(code);
        return r == null ? null : lng(r.get("id"));
    }

    private static Long compte(Map<String, Map<String, Object>> rub, String code) {
        Map<String, Object> r = rub.get(code);
        return r == null ? null : lng(r.get("compte_comptable_id"));
    }

    private static int ordre(Map<String, Map<String, Object>> rub, String code, int def) {
        Map<String, Object> r = rub.get(code);
        return r == null || r.get("ordre_affichage") == null ? def : ((Number) r.get("ordre_affichage")).intValue();
    }

    private Map<String, Object> lot(Long id) {
        List<Map<String, Object>> rs = jdbc.queryForList("SELECT * FROM lots_paie WHERE id = ? AND deleted_at IS NULL", id);
        if (rs.isEmpty()) {
            throw new BusinessException("LOT_PAIE", "Lot de paie introuvable.");
        }
        scope.verifierEntite(lng(rs.get(0).get("entite_id")));
        return rs.get(0);
    }

    private static boolean vrai(Object o) {
        if (o instanceof Boolean) {
            return (Boolean) o;
        }
        return o instanceof Number && ((Number) o).intValue() != 0;
    }

    private static String tronquer(String s, int n) {
        return s == null ? null : (s.length() > n ? s.substring(0, n) : s);
    }

    static Long lng(Object o) {
        return o == null ? null : ((Number) o).longValue();
    }
}
