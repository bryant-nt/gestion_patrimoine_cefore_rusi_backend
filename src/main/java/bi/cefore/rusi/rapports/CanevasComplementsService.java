package bi.cefore.rusi.rapports;

import bi.cefore.rusi.comptabilite.service.EtatsComptablesService.Contexte;
import bi.cefore.rusi.shared.exception.BusinessException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Canevas ajoutés à partir des fichiers remis par CEFORE-RUSI :
 * <ul>
 *   <li>INV-01..03 : registre maître de l'inventaire, registre PF &amp; MP, référentiel des codes analytiques ;</li>
 *   <li>PAI-04..08 : liste de paie (FORMATEURS ET ADMIN), cotisations sociales, annexe du net par banque, récapitulatif par banque,
 *       remboursement du crédit CEFORE-RUSI (fichier SALAIRE) ;</li>
 *   <li>CAN-01..06 : cantine — rapport journalier, rapport mensuel, catalogue et stock, journal des ventes, encaissements, facture.</li>
 * </ul>
 * Une ligne dont le premier élément commence par « § » est un titre de section (non numéroté, en gras dans le modèle).
 */
@Service
@Transactional(readOnly = true)
public class CanevasComplementsService {

    private static final DateTimeFormatter FR = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final BigDecimal CENT = BigDecimal.valueOf(100);
    /** Mouvements de stock qui augmentent / diminuent le stock (comme STO-01). */
    private static final String E = "'ENTREE','RETOUR','AJUSTEMENT_PLUS'";
    private static final String S = "'SORTIE','AJUSTEMENT_MOINS'";
    /** Articles de la cantine : catégorie CANT ou sous-catégorie de CANT. */
    private static final String CANTINE = "(SELECT ca.id FROM categories_articles ca LEFT JOIN categories_articles cp ON cp.id = ca.categorie_parent_id "
            + "WHERE ca.code = 'CANT' OR cp.code = 'CANT')";
    /** Factures prises en compte dans le chiffre d'affaires (validées, payées…). */
    private static final String FACT_OK = "f.statut NOT IN ('BROUILLON','SOUMISE','ANNULEE','REJETEE')";
    private static final String NOM_EMP = "COALESCE(e.nom_complet, TRIM(CONCAT(COALESCE(e.nom,''), ' ', COALESCE(e.prenom,''))))";

    private final JdbcTemplate jdbc;

    public CanevasComplementsService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public static boolean gere(String code) {
        return code.startsWith("INV-") || code.startsWith("CAN-") || List.of("PAI-04", "PAI-05", "PAI-06", "PAI-07", "PAI-08").contains(code);
    }

    public List<List<Object>> lignes(String code, Contexte c, CanevasService.Parametres p, List<String> precisions, Map<String, Object> cellules) {
        return switch (code) {
            case "INV-01" -> inv01(c, precisions, false);
            case "INV-02" -> inv01(c, precisions, true);
            case "INV-03" -> inv03(c);
            case "PAI-04" -> pai04(c, p, precisions);
            case "PAI-05" -> pai05(c, p, precisions);
            case "PAI-06" -> pai06(c, p, precisions);
            case "PAI-07" -> pai07(c, p, precisions);
            case "PAI-08" -> pai08(c, p, precisions);
            case "CAN-01" -> can01(c, p, precisions);
            case "CAN-02" -> can02(c, p, precisions);
            case "CAN-03" -> can03(c, precisions);
            case "CAN-04" -> can04(c);
            case "CAN-05" -> can05(c);
            case "CAN-06" -> can06(p, precisions, cellules);
            default -> throw new BusinessException("CANEVAS", "Canevas non pris en charge : " + code);
        };
    }

    // ================================================================== Inventaire (codes analytiques)

    /** Stock d'un article à une date, par entrepôt (entrée → entrepôt de destination, sortie → entrepôt source). */
    private Map<Long, Map<String, BigDecimal>> stocks(Long entite, LocalDate date) {
        Map<Long, Map<String, BigDecimal>> out = new HashMap<>();
        for (Map<String, Object> r : q("SELECT l.article_id, COALESCE(ed.libelle, es.libelle, '—') AS entrepot, "
                + "SUM(CASE WHEN m.type_mouvement IN (" + E + ") THEN l.quantite WHEN m.type_mouvement IN (" + S + ") THEN -l.quantite ELSE 0 END) AS q "
                + "FROM mouvements_stock_lignes l JOIN mouvements_stock m ON m.id = l.mouvement_stock_id "
                + "LEFT JOIN entrepots ed ON ed.id = CASE WHEN m.type_mouvement IN (" + E + ") THEN m.entrepot_destination_id END "
                + "LEFT JOIN entrepots es ON es.id = CASE WHEN m.type_mouvement IN (" + S + ") THEN m.entrepot_source_id END "
                + "WHERE m.entite_id = ? AND m.statut = 'VALIDE' AND m.deleted_at IS NULL AND l.deleted_at IS NULL AND m.date_mouvement <= ? "
                + "GROUP BY l.article_id, COALESCE(ed.libelle, es.libelle, '—')", entite, date)) {
            out.computeIfAbsent(lng(r.get("article_id")), k -> new TreeMap<>()).merge(String.valueOf(r.get("entrepot")), bd(r.get("q")), BigDecimal::add);
        }
        return out;
    }

    /** Dernier coût d'entrée connu à une date (sinon prix d'achat de référence). */
    private Map<Long, BigDecimal> couts(Long entite, LocalDate date) {
        Map<Long, BigDecimal> out = new HashMap<>();
        for (Map<String, Object> r : q("SELECT l.article_id, l.cout_unitaire FROM mouvements_stock_lignes l JOIN mouvements_stock m ON m.id = l.mouvement_stock_id "
                + "WHERE m.entite_id = ? AND m.statut = 'VALIDE' AND m.deleted_at IS NULL AND l.deleted_at IS NULL AND m.type_mouvement IN (" + E + ") "
                + "AND l.cout_unitaire > 0 AND m.date_mouvement <= ? ORDER BY m.date_mouvement, m.id, l.id", entite, date)) {
            out.put(lng(r.get("article_id")), bd(r.get("cout_unitaire")));
        }
        return out;
    }

    private static BigDecimal total(Map<String, BigDecimal> parEntrepot) {
        return parEntrepot == null ? BigDecimal.ZERO : parEntrepot.values().stream().reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private static String lieux(Map<String, BigDecimal> parEntrepot) {
        if (parEntrepot == null) {
            return null;
        }
        List<String> l = new ArrayList<>();
        parEntrepot.forEach((k, v) -> {
            if (v.signum() > 0) {
                l.add(k);
            }
        });
        return l.isEmpty() ? null : String.join(", ", l);
    }

    /** INV-01 registre maître (immobilisations + stocks hors PF/MP) ; INV-02 registre des produits finis et matières premières. */
    private List<List<Object>> inv01(Contexte c, List<String> precisions, boolean pfMp) {
        precisions.add("Situation au " + c.fin().format(FR));
        List<Object[]> lignes = new ArrayList<>();
        if (!pfMp) {
            for (Map<String, Object> r : q("SELECT i.id, COALESCE(NULLIF(i.numero_inventaire,''), i.code_immobilisation) AS code, i.designation, i.valeur_acquisition, "
                    + "i.etat_bien, i.statut, ci.code AS cat_code, ci.libelle AS cat_libelle, "
                    + "(SELECT COALESCE(a.lieu_affectation, s.nom) FROM affectations_immobilisations a LEFT JOIN services s ON s.id = a.service_id "
                    + " WHERE a.immobilisation_id = i.id AND a.deleted_at IS NULL ORDER BY a.date_affectation DESC, a.id DESC LIMIT 1) AS localisation "
                    + "FROM immobilisations i LEFT JOIN categories_immobilisations ci ON ci.id = i.categorie_immobilisation_id "
                    + "WHERE i.entite_id = ? AND i.deleted_at IS NULL AND (i.date_acquisition IS NULL OR i.date_acquisition <= ?) ORDER BY code", c.entiteId(), c.fin())) {
                String[] cs = categorie(s(r.get("cat_libelle")), "Immobilisations");
                String etat = humain(r.get("etat_bien"));
                String st = s(r.get("statut"));
                if (st.startsWith("CED") || st.startsWith("REFORM") || st.startsWith("SORT")) {
                    etat = joindre(etat, humain(st));
                }
                BigDecimal v = bd(r.get("valeur_acquisition"));
                lignes.add(new Object[] {r.get("code"), cs[0], cs[1], r.get("designation"), "Unité", BigDecimal.ONE, v, v, r.get("localisation"), etat});
            }
        }
        Map<Long, Map<String, BigDecimal>> stocks = stocks(c.entiteId(), c.fin());
        Map<Long, BigDecimal> couts = couts(c.entiteId(), c.fin());
        Map<Long, List<String>> lots = new HashMap<>();
        if (pfMp) {
            for (Map<String, Object> r : q("SELECT article_id, numero_lot FROM lots_stock WHERE entite_id = ? AND deleted_at IS NULL AND quantite_disponible > 0 "
                    + "ORDER BY numero_lot", c.entiteId())) {
                lots.computeIfAbsent(lng(r.get("article_id")), k -> new ArrayList<>()).add(s(r.get("numero_lot")));
            }
        }
        for (Map<String, Object> r : q("SELECT a.id, COALESCE(NULLIF(a.code_analytique,''), a.code) AS code, a.code_analytique, a.designation, a.prix_achat_reference, "
                + "a.stock_minimum, ca.code AS cat_code, ca.libelle AS cat_libelle, cp.code AS parent_code, cp.libelle AS parent_libelle, u.libelle AS unite "
                + "FROM articles a LEFT JOIN categories_articles ca ON ca.id = a.categorie_article_id LEFT JOIN categories_articles cp ON cp.id = ca.categorie_parent_id "
                + "LEFT JOIN unites_mesure u ON u.id = a.unite_mesure_id WHERE a.entite_id = ? AND a.deleted_at IS NULL ORDER BY code", c.entiteId())) {
            String racine = s(r.get("parent_code")).isEmpty() ? s(r.get("cat_code")).split("-")[0] : s(r.get("parent_code"));
            boolean estPfMp = "PF".equals(racine) || "MP".equals(racine);
            if (estPfMp != pfMp) {
                continue;
            }
            Long id = lng(r.get("id"));
            BigDecimal qte = total(stocks.get(id));
            if (qte.signum() == 0 && s(r.get("code_analytique")).isEmpty()) {
                continue; // article sans stock et sans code d'inventaire : hors registre
            }
            BigDecimal pu = couts.getOrDefault(id, bd(r.get("prix_achat_reference")));
            String categorie = s(r.get("parent_libelle")).isEmpty() ? s(r.get("cat_libelle")) : s(r.get("parent_libelle"));
            String sous = s(r.get("parent_libelle")).isEmpty() ? null : s(r.get("cat_libelle"));
            String lieu = lieux(stocks.get(id));
            if (pfMp && lots.containsKey(id)) {
                lieu = joindre(lieu, "lots " + String.join(", ", lots.get(id)));
            }
            BigDecimal min = bd(r.get("stock_minimum"));
            String etat = qte.signum() <= 0 ? "Rupture de stock" : (min.signum() > 0 && qte.compareTo(min) <= 0 ? "Sous le seuil d'alerte" : "Stock disponible");
            lignes.add(new Object[] {r.get("code"), vide(categorie), vide(sous), r.get("designation"), r.get("unite"), qte, pu,
                    qte.multiply(pu).setScale(0, RoundingMode.HALF_UP), lieu, etat});
        }
        List<List<Object>> out = new ArrayList<>();
        for (Object[] l : lignes) {
            out.add(Arrays.asList(l));
        }
        return out;
    }

    /** « Immobilisations corporelles — Bâtiments et constructions » → [catégorie, sous-catégorie]. */
    private static String[] categorie(String libelle, String defaut) {
        int i = libelle.indexOf(" — ");
        if (i > 0) {
            return new String[] {libelle.substring(0, i), libelle.substring(i + 3)};
        }
        return new String[] {defaut, libelle.isEmpty() ? null : libelle};
    }

    /** INV-03 : référentiel des codes analytiques avec le prochain code libre et le nombre de biens / articles codés. */
    private List<List<Object>> inv03(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT ci.code, NULL AS cat, ci.libelle AS sous, NULL AS description, "
                + "(SELECT COUNT(*) FROM immobilisations i WHERE i.categorie_immobilisation_id = ci.id AND i.entite_id = ? AND i.deleted_at IS NULL) AS nb, "
                + "(SELECT MAX(i.numero_inventaire) FROM immobilisations i WHERE i.entite_id = ? AND i.numero_inventaire LIKE CONCAT(ci.code, '-%')) AS dernier "
                + "FROM categories_immobilisations ci WHERE ci.code LIKE '%-%' "
                + "UNION ALL SELECT ca.code, cp.libelle, ca.libelle, ca.description, "
                + "(SELECT COUNT(*) FROM articles a WHERE a.categorie_article_id = ca.id AND a.entite_id = ? AND a.deleted_at IS NULL), "
                + "(SELECT MAX(a.code_analytique) FROM articles a WHERE a.entite_id = ? AND a.code_analytique LIKE CONCAT(ca.code, '-%')) "
                + "FROM categories_articles ca JOIN categories_articles cp ON cp.id = ca.categorie_parent_id WHERE ca.code LIKE '%-%' ORDER BY 1",
                c.entiteId(), c.entiteId(), c.entiteId(), c.entiteId())) {
            String code = s(r.get("code"));
            String[] cs = r.get("cat") == null ? categorie(s(r.get("sous")), "") : new String[] {s(r.get("cat")), s(r.get("sous"))};
            int n = 0;
            String dernier = s(r.get("dernier"));
            if (dernier.matches(".*-\\d+$")) {
                n = Integer.parseInt(dernier.substring(dernier.lastIndexOf('-') + 1));
            }
            String[] k = code.split("-", 2);
            out.add(Arrays.asList(cs[0], k[0], cs[1], k.length > 1 ? k[1] : null, String.format("%s-%03d", code, n + 1), vide(r.get("description")),
                    bd(r.get("nb"))));
        }
        return out;
    }

    // ================================================================== Paie (fichier SALAIRE)

    private Long periode(Contexte c, CanevasService.Parametres p, List<String> precisions) {
        Long periode = p.periodePaieId();
        if (periode == null) {
            periode = jdbc.queryForList("SELECT id FROM periodes_paie WHERE entite_id = ? AND deleted_at IS NULL AND date_debut <= ? ORDER BY date_debut DESC LIMIT 1",
                    Long.class, c.entiteId(), c.fin()).stream().findFirst().orElse(null);
        }
        if (periode == null) {
            precisions.add("Aucune période de paie");
            return null;
        }
        precisions.add("Période de paie : " + jdbc.queryForList("SELECT COALESCE(libelle, code) FROM periodes_paie WHERE id = ?", String.class, periode)
                .stream().findFirst().orElse("#" + periode));
        return periode;
    }

    /** Bulletins de la période : en-tête + montants par code de rubrique (et assiette des cotisations / de l'IPR). */
    private List<Map<String, Object>> bulletins(Long periode) {
        List<Map<String, Object>> out = new ArrayList<>();
        if (periode == null) {
            return out;
        }
        Map<Long, Map<String, Object>> parId = new LinkedHashMap<>();
        for (Map<String, Object> b : q("SELECT b.id, b.employe_id, e.matricule, " + NOM_EMP + " AS nom, b.salaire_base, b.salaire_brut, b.total_cotisations_salariales, "
                + "b.total_impots, b.total_autres_retenues, b.salaire_net, "
                + "(SELECT bq.code FROM tiers_bancaires tb JOIN banques bq ON bq.id = tb.banque_id WHERE tb.tiers_id = e.tiers_id AND tb.deleted_at IS NULL "
                + " ORDER BY tb.est_principal DESC, tb.id LIMIT 1) AS banque, "
                + "(SELECT tb.numero_compte FROM tiers_bancaires tb WHERE tb.tiers_id = e.tiers_id AND tb.deleted_at IS NULL ORDER BY tb.est_principal DESC, tb.id LIMIT 1) AS compte "
                + "FROM bulletins_paie b JOIN employes e ON e.id = b.employe_id WHERE b.periode_paie_id = ? AND b.deleted_at IS NULL "
                + "AND b.statut <> 'ANNULE' ORDER BY nom", periode)) {
            Map<String, Object> m = new LinkedHashMap<>(b);
            m.put("montants", new HashMap<String, BigDecimal>());
            m.put("bases", new HashMap<String, BigDecimal>());
            parId.put(lng(b.get("id")), m);
            out.add(m);
        }
        if (parId.isEmpty()) {
            return out;
        }
        for (Map<String, Object> l : q("SELECT bl.bulletin_paie_id, bl.code_rubrique, bl.montant, bl.base_calcul FROM bulletins_paie_lignes bl "
                + "JOIN bulletins_paie b ON b.id = bl.bulletin_paie_id WHERE b.periode_paie_id = ? AND b.deleted_at IS NULL", periode)) {
            Map<String, Object> m = parId.get(lng(l.get("bulletin_paie_id")));
            if (m == null) {
                continue;
            }
            String code = s(l.get("code_rubrique"));
            montants(m).merge(code, bd(l.get("montant")), BigDecimal::add);
            if (l.get("base_calcul") != null) {
                bases(m).put(code, bd(l.get("base_calcul")));
            }
        }
        return out;
    }

    @SuppressWarnings("unchecked")
    private static Map<String, BigDecimal> montants(Map<String, Object> b) {
        return (Map<String, BigDecimal>) b.get("montants");
    }

    @SuppressWarnings("unchecked")
    private static Map<String, BigDecimal> bases(Map<String, Object> b) {
        return (Map<String, BigDecimal>) b.get("bases");
    }

    private static BigDecimal m(Map<String, Object> b, String... codes) {
        BigDecimal t = BigDecimal.ZERO;
        for (String c : codes) {
            t = t.add(montants(b).getOrDefault(c, BigDecimal.ZERO));
        }
        return t;
    }

    private static final String[] GAINS_LISTE = {"SAL_BASE", "ANAL", "IND_LOGEMENT", "IND_DEPLACEMENT", "IND_TRANSPORT", "IND_RECHERCHE", "PRIME_ENCOURAGEMENT",
        "PRIME_FONCTION", "IND_FONCTION", "IND_COMMUNICATION", "ALLOC_FAMILIALES", "IND_RISQUE"};

    /** PAI-04 : liste de paie du personnel (feuille FORMATEURS ET ADMIN). */
    private List<List<Object>> pai04(Contexte c, CanevasService.Parametres p, List<String> precisions) {
        List<List<Object>> out = new ArrayList<>();
        BigDecimal autres = BigDecimal.ZERO;
        for (Map<String, Object> b : bulletins(periode(c, p, precisions))) {
            BigDecimal brut = bd(b.get("salaire_brut"));
            BigDecimal listes = m(b, GAINS_LISTE);
            autres = autres.add(brut.subtract(listes));
            BigDecimal base = m(b, "SAL_BASE");
            out.add(Arrays.asList(b.get("nom"), base, base.add(m(b, "ANAL")), m(b, "IND_LOGEMENT"), m(b, "IND_DEPLACEMENT", "IND_TRANSPORT"), m(b, "IND_RECHERCHE"),
                    m(b, "PRIME_ENCOURAGEMENT"), m(b, "PRIME_FONCTION", "IND_FONCTION"), m(b, "IND_COMMUNICATION"), m(b, "ALLOC_FAMILIALES"), m(b, "IND_RISQUE"),
                    brut, m(b, "MFP_SAL"), m(b, "MFP_PAT"), m(b, "INSS_PENSION_SAL"), m(b, "INSS_PENSION_PAT"), m(b, "INSS_RISQUE_PAT"),
                    bases(b).getOrDefault("IPR", BigDecimal.ZERO), bd(b.get("total_impots")), bd(b.get("total_autres_retenues")), bd(b.get("salaire_net"))));
        }
        if (autres.signum() != 0) {
            precisions.add("Autres gains (heures supplémentaires, primes diverses) compris dans le salaire brut : " + autres.setScale(0, RoundingMode.HALF_UP).toPlainString());
        }
        return out;
    }

    /** PAI-05 : cotisations sociales et IPR (assiettes MFP, INSS, IPR). */
    private List<List<Object>> pai05(Contexte c, CanevasService.Parametres p, List<String> precisions) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> b : bulletins(periode(c, p, precisions))) {
            BigDecimal mfp = m(b, "MFP_SAL", "MFP_PAT");
            BigDecimal inss = m(b, "INSS_PENSION_SAL", "INSS_PENSION_PAT", "INSS_RISQUE_PAT");
            out.add(Arrays.asList(b.get("nom"), b.get("matricule"), bd(b.get("salaire_brut")),
                    bases(b).getOrDefault("MFP_SAL", bases(b).getOrDefault("MFP_PAT", BigDecimal.ZERO)), m(b, "MFP_SAL"), m(b, "MFP_PAT"), mfp,
                    bases(b).getOrDefault("INSS_PENSION_SAL", bases(b).getOrDefault("INSS_PENSION_PAT", BigDecimal.ZERO)), m(b, "INSS_PENSION_SAL"),
                    m(b, "INSS_PENSION_PAT"), m(b, "INSS_RISQUE_PAT"), inss, bases(b).getOrDefault("IPR", BigDecimal.ZERO), bd(b.get("total_impots"))));
        }
        return out;
    }

    /** PAI-06 : annexe — net à payer par banque (salaire net, retenue sur salaire, total), trié par banque. */
    private List<List<Object>> pai06(Contexte c, CanevasService.Parametres p, List<String> precisions) {
        List<Map<String, Object>> bs = bulletins(periode(c, p, precisions));
        bs.sort((x, y) -> {
            int k = s(x.get("banque")).compareTo(s(y.get("banque")));
            return k != 0 ? k : s(x.get("nom")).compareTo(s(y.get("nom")));
        });
        List<List<Object>> out = new ArrayList<>();
        int sansBanque = 0;
        for (Map<String, Object> b : bs) {
            if (b.get("banque") == null) {
                sansBanque++;
            }
            BigDecimal net = bd(b.get("salaire_net"));
            BigDecimal ret = bd(b.get("total_autres_retenues"));
            String compte = b.get("compte") == null ? null : new bi.cefore.rusi.shared.security.ChiffrementConverter().convertToEntityAttribute(s(b.get("compte")));
            out.add(Arrays.asList(b.get("nom"), b.get("banque") == null ? "(à compléter)" : b.get("banque"), compte, net, ret, net.add(ret)));
        }
        if (sansBanque > 0) {
            precisions.add(sansBanque + " agent(s) sans compte bancaire : compléter Tiers → comptes bancaires de l'agent");
        }
        return out;
    }

    /** PAI-07 : tableau récapitulatif par banque. */
    private List<List<Object>> pai07(Contexte c, CanevasService.Parametres p, List<String> precisions) {
        Map<String, BigDecimal[]> parBanque = new TreeMap<>();
        for (Map<String, Object> b : bulletins(periode(c, p, precisions))) {
            BigDecimal[] t = parBanque.computeIfAbsent(b.get("banque") == null ? "(sans banque)" : s(b.get("banque")),
                    k -> new BigDecimal[] {BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO});
            t[0] = t[0].add(BigDecimal.ONE);
            t[1] = t[1].add(bd(b.get("salaire_net")));
            t[2] = t[2].add(bd(b.get("total_autres_retenues")));
        }
        List<List<Object>> out = new ArrayList<>();
        parBanque.forEach((k, t) -> out.add(Arrays.asList(k, t[0], t[1], t[2], t[1].add(t[2]))));
        return out;
    }

    /** PAI-08 : remboursement du crédit CEFORE-RUSI (cotisation 8 % SB, scolarité, crédit). */
    private List<List<Object>> pai08(Contexte c, CanevasService.Parametres p, List<String> precisions) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> b : bulletins(periode(c, p, precisions))) {
            BigDecimal cot = m(b, "COTIS_CREDIT");
            BigDecimal sco = m(b, "SCOLARITE");
            BigDecimal cre = m(b, "CREDIT_CEFORE", "PRET");
            if (cot.signum() == 0 && sco.signum() == 0 && cre.signum() == 0) {
                continue;
            }
            out.add(Arrays.asList(b.get("nom"), b.get("matricule"), cot, sco, cre, cot.add(sco).add(cre)));
        }
        return out;
    }

    // ================================================================== Cantine

    private static List<Object> section(String titre) {
        return new ArrayList<>(Arrays.asList("§" + titre, null, null, null));
    }

    private static List<Object> ligne(String libelle, Object quantite, Object montant, Object observation) {
        return new ArrayList<>(Arrays.asList(libelle, quantite, montant, observation));
    }

    /** Lignes de vente de la cantine (factures retenues dans le CA) entre deux dates. */
    private List<Map<String, Object>> ventes(Long entite, LocalDate du, LocalDate au) {
        return q("SELECT f.id AS facture_id, f.numero_facture, f.date_facture, f.statut, f.montant_ttc AS total_facture, f.montant_restant, "
                + "COALESCE(NULLIF(t.denomination,''), TRIM(CONCAT(COALESCE(t.nom,''), ' ', COALESCE(t.prenom,'')))) AS client, "
                + "a.id AS article_id, a.code, a.designation, ca.libelle AS categorie, l.quantite, l.prix_unitaire, l.remise, l.montant_ttc, "
                + "COALESCE(NULLIF(a.prix_achat_reference,0), 0) AS cout_unitaire "
                + "FROM factures_clients_lignes l JOIN factures_clients f ON f.id = l.facture_client_id "
                + "JOIN articles_vendus av ON av.id = l.article_vendu_id JOIN articles a ON a.id = av.article_id "
                + "LEFT JOIN categories_articles ca ON ca.id = a.categorie_article_id LEFT JOIN tiers t ON t.id = f.client_id "
                + "WHERE f.entite_id = ? AND f.deleted_at IS NULL AND l.deleted_at IS NULL AND " + FACT_OK + " AND a.categorie_article_id IN " + CANTINE
                + " AND f.date_facture BETWEEN ? AND ? ORDER BY f.date_facture, f.id, l.id", entite, du, au);
    }

    /** Synthèse cantine sur une période (jour ou mois). */
    private List<List<Object>> synthese(Contexte c, CanevasService.Parametres p, LocalDate du, LocalDate au, boolean mensuel, List<String> precisions) {
        Long entite = c.entiteId();
        List<Map<String, Object>> ventes = ventes(entite, du, au);
        BigDecimal ca = BigDecimal.ZERO;
        BigDecimal qte = BigDecimal.ZERO;
        BigDecimal cout = BigDecimal.ZERO;
        java.util.Set<Object> factures = new java.util.HashSet<>();
        Map<String, BigDecimal[]> parProduit = new TreeMap<>();
        Map<String, BigDecimal[]> parCategorie = new TreeMap<>();
        Map<LocalDate, BigDecimal[]> parJour = new TreeMap<>();
        Map<LocalDate, java.util.Set<Object>> facturesJour = new HashMap<>();
        for (Map<String, Object> v : ventes) {
            BigDecimal q = bd(v.get("quantite"));
            BigDecimal m = bd(v.get("montant_ttc"));
            BigDecimal ct = q.multiply(bd(v.get("cout_unitaire")));
            ca = ca.add(m);
            qte = qte.add(q);
            cout = cout.add(ct);
            factures.add(v.get("facture_id"));
            ajouter(parProduit, s(v.get("code")) + " — " + s(v.get("designation")), q, m, ct);
            ajouter(parCategorie, s(v.get("categorie")).isEmpty() ? "Sans catégorie" : s(v.get("categorie")), q, m, ct);
            LocalDate d = date(v.get("date_facture"));
            parJour.computeIfAbsent(d, k -> new BigDecimal[] {BigDecimal.ZERO, BigDecimal.ZERO})[1] = parJour.get(d)[1].add(m);
            facturesJour.computeIfAbsent(d, k -> new java.util.HashSet<>()).add(v.get("facture_id"));
        }
        long annulees = n("SELECT COUNT(DISTINCT f.id) FROM factures_clients f JOIN factures_clients_lignes l ON l.facture_client_id = f.id "
                + "JOIN articles_vendus av ON av.id = l.article_vendu_id JOIN articles a ON a.id = av.article_id WHERE f.entite_id = ? AND f.deleted_at IS NULL "
                + "AND f.statut = 'ANNULEE' AND a.categorie_article_id IN " + CANTINE + " AND f.date_facture BETWEEN ? AND ?", entite, du, au);
        List<List<Object>> out = new ArrayList<>();
        out.add(section(mensuel ? "1. VENTES ET MARGE" : "1. VENTES DU JOUR"));
        out.add(ligne("Nombre de factures (commandes)", BigDecimal.valueOf(factures.size()), null, null));
        out.add(ligne("Articles vendus", qte, null, null));
        out.add(ligne(mensuel ? "Chiffre d'affaires (FBu)" : "Chiffre d'affaires du jour (FBu)", null, ca, null));
        if (mensuel) {
            out.add(ligne("Coût d'achat des marchandises vendues (FBu)", null, cout, "au prix d'achat de référence"));
            out.add(ligne("Marge brute (FBu)", null, ca.subtract(cout), ca.signum() == 0 ? null
                    : "Taux de marge : " + ca.subtract(cout).multiply(CENT).divide(ca, 1, RoundingMode.HALF_UP).toPlainString().replace('.', ',') + " %"));
        }
        out.add(ligne("Ticket moyen (FBu)", null, factures.isEmpty() ? BigDecimal.ZERO : ca.divide(BigDecimal.valueOf(factures.size()), 0, RoundingMode.HALF_UP), null));
        out.add(ligne("Factures annulées", BigDecimal.valueOf(annulees), null, null));

        // ---- encaissements des factures de la cantine, par mode de paiement
        out.add(section(mensuel ? "2. ENCAISSEMENTS" : "2. ENCAISSEMENTS DU JOUR"));
        BigDecimal encaisse = BigDecimal.ZERO;
        List<List<Object>> modes = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT COALESCE(mp.libelle, 'Non précisé') AS mode, COUNT(*) AS nb, SUM(e.montant) AS total FROM encaissements_clients e "
                + "LEFT JOIN modes_paiement mp ON mp.id = e.mode_paiement_id WHERE e.entite_id = ? AND e.deleted_at IS NULL AND e.statut = 'VALIDE' "
                + "AND e.date_encaissement BETWEEN ? AND ? AND e.facture_client_id IN (SELECT l.facture_client_id FROM factures_clients_lignes l "
                + " JOIN articles_vendus av ON av.id = l.article_vendu_id JOIN articles a ON a.id = av.article_id WHERE a.categorie_article_id IN " + CANTINE + ") "
                + "GROUP BY COALESCE(mp.libelle, 'Non précisé') ORDER BY 1", entite, du, au)) {
            encaisse = encaisse.add(bd(r.get("total")));
            modes.add(ligne("      dont " + s(r.get("mode")), bd(r.get("nb")), bd(r.get("total")), null));
        }
        out.add(ligne(mensuel ? "Total encaissé (FBu)" : "Total encaissé du jour (FBu)", null, encaisse, null));
        out.addAll(modes);
        out.add(ligne("Écart : chiffre d'affaires − encaissements (FBu)", null, ca.subtract(encaisse), ca.compareTo(encaisse) > 0 ? "ventes à crédit" : null));

        // ---- dépenses : achats de stock reçus, personnel, autres sorties de caisse
        BigDecimal achats = bd(jdbc.queryForObject("SELECT COALESCE(SUM(l.quantite * COALESCE(NULLIF(l.cout_unitaire,0), a.prix_achat_reference, 0)),0) "
                + "FROM mouvements_stock_lignes l JOIN mouvements_stock m ON m.id = l.mouvement_stock_id JOIN articles a ON a.id = l.article_id "
                + "WHERE m.entite_id = ? AND m.statut = 'VALIDE' AND m.deleted_at IS NULL AND l.deleted_at IS NULL AND m.type_mouvement = 'ENTREE' "
                + "AND a.categorie_article_id IN " + CANTINE + " AND m.date_mouvement BETWEEN ? AND ?", BigDecimal.class, entite, du, au));
        String personnel = "SELECT a.employe_id FROM affectations_personnel a JOIN services s ON s.id = a.service_id WHERE s.code = 'CANTINE' "
                + "AND a.deleted_at IS NULL AND a.date_debut <= ? AND (a.date_fin IS NULL OR a.date_fin >= ?)";
        BigDecimal salaires = bd(jdbc.queryForObject("SELECT COALESCE(SUM(COALESCE(ps.montant_paye, ps.montant_a_payer)),0) FROM paiements_salaires ps "
                + "WHERE ps.entite_id = ? AND ps.deleted_at IS NULL AND ps.date_paiement BETWEEN ? AND ? AND ps.employe_id IN (" + personnel + ")",
                BigDecimal.class, entite, du, au, au, du));
        BigDecimal avances = bd(jdbc.queryForObject("SELECT COALESCE(SUM(av.montant_accorde),0) FROM avances_salaire av WHERE av.entite_id = ? AND av.deleted_at IS NULL "
                + "AND av.statut IN ('DECAISSEE','REMBOURSEE') AND av.date_decaissement BETWEEN ? AND ? AND av.employe_id IN (" + personnel + ")",
                BigDecimal.class, entite, du, au, au, du));
        BigDecimal autresDep = BigDecimal.ZERO;
        BigDecimal autresRec = BigDecimal.ZERO;
        if (p.caisseId() != null) {
            precisions.add("Caisse : " + jdbc.queryForList("SELECT CONCAT(code, ' — ', libelle) FROM caisses WHERE id = ?", String.class, p.caisseId())
                    .stream().findFirst().orElse("#" + p.caisseId()));
            BigDecimal[] mc = new BigDecimal[] {BigDecimal.ZERO, BigDecimal.ZERO};
            for (Map<String, Object> r : q("SELECT sens, COALESCE(SUM(montant),0) AS t FROM mouvements_caisse WHERE caisse_id = ? AND deleted_at IS NULL "
                    + "AND COALESCE(statut,'VALIDE') <> 'ANNULE' AND DATE(date_mouvement) BETWEEN ? AND ? GROUP BY sens", p.caisseId(), du, au)) {
                mc["ENTREE".equals(s(r.get("sens"))) ? 0 : 1] = bd(r.get("t"));
            }
            BigDecimal encCaisse = bd(jdbc.queryForObject("SELECT COALESCE(SUM(montant),0) FROM encaissements_clients WHERE caisse_id = ? AND deleted_at IS NULL "
                    + "AND statut = 'VALIDE' AND date_encaissement BETWEEN ? AND ?", BigDecimal.class, p.caisseId(), du, au));
            autresRec = mc[0].subtract(encCaisse).max(BigDecimal.ZERO);
            autresDep = mc[1].subtract(salaires).subtract(avances).max(BigDecimal.ZERO);
        } else {
            precisions.add("Choisissez la caisse de la cantine pour les autres recettes et dépenses");
        }
        BigDecimal depenses = achats.add(salaires).add(avances).add(autresDep);
        out.add(section(mensuel ? "3. DÉPENSES" : "3. DÉPENSES DU JOUR"));
        out.add(ligne("Achats de stock reçus (FBu)", null, achats, "entrées en stock des produits de la cantine"));
        out.add(ligne("Salaires versés au personnel de la cantine (FBu)", null, salaires, null));
        out.add(ligne("Avances et primes versées (FBu)", null, avances, null));
        out.add(ligne("Autres dépenses (caisse) (FBu)", null, autresDep, p.caisseId() == null ? "caisse non choisie" : null));
        out.add(ligne("Total dépenses (FBu)", null, depenses, null));
        out.add(section(mensuel ? "4. RÉSULTATS" : "4. RÉSULTAT DE CAISSE DU JOUR"));
        out.add(ligne("Autres recettes (caisse) (FBu)", null, autresRec, null));
        out.add(ligne(mensuel ? "Flux de trésorerie net du mois (FBu)" : "Solde net du jour = encaissements + autres recettes − dépenses (FBu)", null,
                encaisse.add(autresRec).subtract(depenses), null));
        if (mensuel) {
            out.add(ligne("Résultat d'exploitation estimé = marge brute − salaires − autres dépenses (FBu)", null,
                    ca.subtract(cout).subtract(salaires).subtract(avances).subtract(autresDep), null));
        }

        // ---- personnel de la cantine (service CANTINE)
        out.add(section(mensuel ? "5. PERSONNEL" : "5. PERSONNEL DU JOUR"));
        long effectif = n("SELECT COUNT(DISTINCT x.employe_id) FROM (" + personnel + ") x", au, du);
        Map<String, Long> pres = new HashMap<>();
        for (Map<String, Object> r : q("SELECT statut, COUNT(*) AS nb FROM presences WHERE deleted_at IS NULL AND date_presence BETWEEN ? AND ? "
                + "AND employe_id IN (" + personnel + ") GROUP BY statut", du, au, au, du)) {
            pres.put(s(r.get("statut")), ((Number) r.get("nb")).longValue());
        }
        out.add(ligne("Effectif du service Cantine", BigDecimal.valueOf(effectif), null, effectif == 0 ? "affecter le personnel au service CANTINE" : null));
        out.add(ligne(mensuel ? "Jours de présence (présents + retards)" : "Présents",
                BigDecimal.valueOf(pres.getOrDefault("PRESENT", 0L) + pres.getOrDefault("PARTIEL", 0L) + (mensuel ? pres.getOrDefault("RETARD", 0L) : 0L)), null, null));
        if (!mensuel) {
            out.add(ligne("En retard", BigDecimal.valueOf(pres.getOrDefault("RETARD", 0L)), null, null));
        }
        out.add(ligne(mensuel ? "Jours d'absence" : "Absents", BigDecimal.valueOf(pres.getOrDefault("ABSENT", 0L)), null, null));
        out.add(ligne(mensuel ? "Jours de congé / absence autorisée" : "En congé / absence autorisée", BigDecimal.valueOf(pres.getOrDefault("AUTORISE", 0L)), null, null));

        // ---- stock (et créances au mois)
        out.add(section(mensuel ? "6. CRÉANCES ET STOCK (situation à la fin du mois)" : "6. ÉTAT DU STOCK (à ce jour)"));
        Map<Long, Map<String, BigDecimal>> stocks = stocks(entite, au);
        Map<Long, BigDecimal> couts = couts(entite, au);
        int rupture = 0;
        int reappro = 0;
        BigDecimal valeur = BigDecimal.ZERO;
        for (Map<String, Object> a : q("SELECT a.id, a.stock_minimum, a.prix_achat_reference FROM articles a WHERE a.entite_id = ? AND a.deleted_at IS NULL "
                + "AND COALESCE(a.est_stockable, TRUE) = TRUE AND a.categorie_article_id IN " + CANTINE, entite)) {
            Long id = lng(a.get("id"));
            BigDecimal st = total(stocks.get(id));
            BigDecimal min = bd(a.get("stock_minimum"));
            if (st.signum() <= 0) {
                rupture++;
            } else if (min.signum() > 0 && st.compareTo(min) <= 0) {
                reappro++;
            }
            valeur = valeur.add(st.max(BigDecimal.ZERO).multiply(couts.getOrDefault(id, bd(a.get("prix_achat_reference")))));
        }
        if (mensuel) {
            out.add(ligne("Créances clients de la cantine (FBu)", null, bd(jdbc.queryForObject("SELECT COALESCE(SUM(f.montant_restant),0) FROM factures_clients f "
                    + "WHERE f.entite_id = ? AND f.deleted_at IS NULL AND " + FACT_OK + " AND f.date_facture <= ? AND f.id IN (SELECT l.facture_client_id "
                    + "FROM factures_clients_lignes l JOIN articles_vendus av ON av.id = l.article_vendu_id JOIN articles a ON a.id = av.article_id "
                    + "WHERE a.categorie_article_id IN " + CANTINE + ")", BigDecimal.class, entite, au)), null));
        }
        out.add(ligne("Produits en rupture", BigDecimal.valueOf(rupture), null, null));
        out.add(ligne("Produits à réapprovisionner (sous le seuil d'alerte)", BigDecimal.valueOf(reappro), null, null));
        out.add(ligne("Valeur du stock (FBu)", null, valeur.setScale(0, RoundingMode.HALF_UP), "au dernier prix d'achat"));

        int n = 7;
        if (mensuel) {
            out.add(section(n++ + ". VENTES PAR CATÉGORIE"));
            parCategorie.forEach((k, t) -> out.add(ligne(k, t[0], t[1], marge(t))));
            out.add(section(n++ + ". VENTES PAR JOUR"));
            parJour.forEach((d, t) -> out.add(ligne(d.format(FR) + " (" + facturesJour.get(d).size() + " facture(s))", BigDecimal.valueOf(facturesJour.get(d).size()),
                    t[1], null)));
        }
        out.add(section(n + ". VENTES PAR PRODUIT"));
        parProduit.forEach((k, t) -> out.add(ligne(k, t[0], t[1], marge(t))));
        return out;
    }

    private static void ajouter(Map<String, BigDecimal[]> m, String cle, BigDecimal q, BigDecimal montant, BigDecimal cout) {
        BigDecimal[] t = m.computeIfAbsent(cle, k -> new BigDecimal[] {BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO});
        t[0] = t[0].add(q);
        t[1] = t[1].add(montant);
        t[2] = t[2].add(cout);
    }

    private static String marge(BigDecimal[] t) {
        if (t[1].signum() == 0) {
            return null;
        }
        BigDecimal mg = t[1].subtract(t[2]);
        return "Marge " + mg.setScale(0, RoundingMode.HALF_UP).toPlainString() + " (" + mg.multiply(CENT).divide(t[1], 1, RoundingMode.HALF_UP).toPlainString().replace('.', ',') + " %)";
    }

    /** CAN-01 : rapport journalier (date « Au » du filtre, sinon aujourd'hui). */
    private List<List<Object>> can01(Contexte c, CanevasService.Parametres p, List<String> precisions) {
        LocalDate jour = p.au() != null ? p.au() : (p.du() != null ? p.du() : LocalDate.now());
        precisions.add("Date du rapport : " + jour.format(FR));
        return synthese(c, p, jour, jour, false, precisions);
    }

    /** CAN-02 : rapport mensuel (mois de la date « Du » du filtre, sinon mois en cours). */
    private List<List<Object>> can02(Contexte c, CanevasService.Parametres p, List<String> precisions) {
        LocalDate d = p.du() != null ? p.du() : (p.au() != null ? p.au() : LocalDate.now());
        LocalDate debut = d.withDayOfMonth(1);
        LocalDate fin = debut.plusMonths(1).minusDays(1);
        precisions.add("Mois : " + debut.getMonth().getDisplayName(java.time.format.TextStyle.FULL, Locale.FRENCH) + " " + debut.getYear());
        return synthese(c, p, debut, fin, true, precisions);
    }

    /** CAN-03 : catalogue des produits de la cantine, marges et état du stock. */
    private List<List<Object>> can03(Contexte c, List<String> precisions) {
        precisions.add("Stock au " + c.fin().format(FR));
        Map<Long, Map<String, BigDecimal>> stocks = stocks(c.entiteId(), c.fin());
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> a : q("SELECT a.id, a.code, a.code_analytique, a.designation, ca.libelle AS categorie, u.libelle AS unite, a.prix_achat_reference, "
                + "COALESCE(NULLIF(a.prix_vente_reference,0), (SELECT MAX(av.prix_vente) FROM articles_vendus av WHERE av.article_id = a.id AND av.deleted_at IS NULL), 0) AS pv, "
                + "a.stock_minimum, a.est_stockable FROM articles a LEFT JOIN categories_articles ca ON ca.id = a.categorie_article_id "
                + "LEFT JOIN unites_mesure u ON u.id = a.unite_mesure_id WHERE a.entite_id = ? AND a.deleted_at IS NULL AND a.categorie_article_id IN " + CANTINE
                + " ORDER BY a.code", c.entiteId())) {
            BigDecimal pa = bd(a.get("prix_achat_reference"));
            BigDecimal pv = bd(a.get("pv"));
            BigDecimal st = total(stocks.get(lng(a.get("id"))));
            BigDecimal min = bd(a.get("stock_minimum"));
            boolean stockable = a.get("est_stockable") == null || vrai(a.get("est_stockable"));
            String statut = !stockable ? "Non stocké" : (st.signum() <= 0 ? "RUPTURE" : (min.signum() > 0 && st.compareTo(min) <= 0 ? "À réapprovisionner" : "OK"));
            out.add(Arrays.asList(a.get("code"), a.get("code_analytique"), a.get("designation"), a.get("categorie"), a.get("unite"), pa, pv, pv.subtract(pa),
                    pv.signum() == 0 ? null : pv.subtract(pa).divide(pv, 4, RoundingMode.HALF_UP), stockable ? st : null, min, statut,
                    stockable ? st.max(BigDecimal.ZERO).multiply(pa) : null));
        }
        return out;
    }

    /** CAN-04 : journal des ventes de la cantine (une ligne par produit vendu). */
    private List<List<Object>> can04(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> v : ventes(c.entiteId(), c.debut(), c.fin())) {
            BigDecimal q = bd(v.get("quantite"));
            BigDecimal m = bd(v.get("montant_ttc"));
            BigDecimal ct = q.multiply(bd(v.get("cout_unitaire")));
            out.add(Arrays.asList(date(v.get("date_facture")), v.get("numero_facture"), v.get("client"), v.get("designation"), v.get("categorie"), q,
                    bd(v.get("prix_unitaire")), m, ct, m.subtract(ct), humain(v.get("statut"))));
        }
        return out;
    }

    /** CAN-05 : encaissements des clients de la cantine. */
    private List<List<Object>> can05(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT e.date_encaissement, e.numero_encaissement, f.numero_facture, "
                + "COALESCE(NULLIF(t.denomination,''), TRIM(CONCAT(COALESCE(t.nom,''), ' ', COALESCE(t.prenom,'')))) AS client, f.montant_ttc, e.montant, "
                + "mp.libelle AS mode, e.reference_paiement, TRIM(CONCAT(COALESCE(u.nom,''), ' ', COALESCE(u.prenom,''))) AS recu_par, f.montant_restant "
                + "FROM encaissements_clients e JOIN factures_clients f ON f.id = e.facture_client_id LEFT JOIN tiers t ON t.id = f.client_id "
                + "LEFT JOIN modes_paiement mp ON mp.id = e.mode_paiement_id LEFT JOIN utilisateurs u ON u.id = e.recu_par "
                + "WHERE e.entite_id = ? AND e.deleted_at IS NULL AND e.statut = 'VALIDE' AND e.date_encaissement BETWEEN ? AND ? "
                + "AND f.id IN (SELECT l.facture_client_id FROM factures_clients_lignes l JOIN articles_vendus av ON av.id = l.article_vendu_id "
                + " JOIN articles a ON a.id = av.article_id WHERE a.categorie_article_id IN " + CANTINE + ") ORDER BY e.date_encaissement, e.id",
                c.entiteId(), c.debut(), c.fin())) {
            out.add(Arrays.asList(date(r.get("date_encaissement")), r.get("numero_encaissement"), r.get("numero_facture"), r.get("client"), bd(r.get("montant_ttc")),
                    bd(r.get("montant")), r.get("mode"), r.get("reference_paiement"), vide(r.get("recu_par")), bd(r.get("montant_restant"))));
        }
        return out;
    }

    /** CAN-06 : facture imprimable (choisir la facture). */
    private List<List<Object>> can06(CanevasService.Parametres p, List<String> precisions, Map<String, Object> cellules) {
        if (p.factureId() == null) {
            throw new BusinessException("CANEVAS", "Choisissez la facture.");
        }
        Map<String, Object> f = q("SELECT f.numero_facture, f.date_facture, f.montant_ttc, f.montant_encaisse, f.montant_restant, f.statut, "
                + "COALESCE(NULLIF(t.denomination,''), TRIM(CONCAT(COALESCE(t.nom,''), ' ', COALESCE(t.prenom,'')))) AS client, t.telephone, t.adresse "
                + "FROM factures_clients f LEFT JOIN tiers t ON t.id = f.client_id WHERE f.id = ?", p.factureId()).stream().findFirst()
                .orElseThrow(() -> new BusinessException("CANEVAS", "Facture introuvable."));
        precisions.add("Facture n° " + s(f.get("numero_facture")) + " du " + fr(date(f.get("date_facture"))));
        precisions.add("Client : " + s(f.get("client")) + (s(f.get("telephone")).isEmpty() ? "" : " — Tél. " + f.get("telephone"))
                + (s(f.get("adresse")).isEmpty() ? "" : " — " + f.get("adresse")));
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> l : q("SELECT l.designation, l.quantite, l.prix_unitaire, l.remise, l.montant_ttc FROM factures_clients_lignes l "
                + "WHERE l.facture_client_id = ? AND l.deleted_at IS NULL ORDER BY l.id", p.factureId())) {
            out.add(Arrays.asList(l.get("designation"), bd(l.get("quantite")), bd(l.get("prix_unitaire")), bd(l.get("remise")), bd(l.get("montant_ttc"))));
        }
        cellules.put("F22", bd(f.get("montant_encaisse")));
        return out;
    }

    // ================================================================== outils

    private List<Map<String, Object>> q(String sql, Object... args) {
        return jdbc.queryForList(sql, args);
    }

    private long n(String sql, Object... args) {
        Number x = jdbc.queryForObject(sql, Number.class, args);
        return x == null ? 0 : x.longValue();
    }

    private static BigDecimal bd(Object o) {
        return CanevasModulesService.bd(o);
    }

    private static LocalDate date(Object o) {
        return CanevasModulesService.date(o);
    }

    private static Long lng(Object o) {
        return o == null ? null : ((Number) o).longValue();
    }

    private static String s(Object o) {
        return o == null ? "" : String.valueOf(o);
    }

    private static Object vide(Object o) {
        return o == null || String.valueOf(o).isBlank() ? null : o;
    }

    private static boolean vrai(Object o) {
        return o instanceof Boolean b ? b : o instanceof Number x && x.intValue() != 0;
    }

    private static String joindre(Object a, Object b) {
        String x = a == null ? "" : String.valueOf(a).trim();
        String y = b == null ? "" : String.valueOf(b).trim();
        return x.isEmpty() ? (y.isEmpty() ? null : y) : (y.isEmpty() ? x : x + " — " + y);
    }

    private static String humain(Object o) {
        if (o == null || String.valueOf(o).isBlank()) {
            return null;
        }
        String t = String.valueOf(o).replace('_', ' ').toLowerCase();
        return Character.toUpperCase(t.charAt(0)) + t.substring(1);
    }

    private static String fr(LocalDate d) {
        return d == null ? "" : d.format(FR);
    }
}
