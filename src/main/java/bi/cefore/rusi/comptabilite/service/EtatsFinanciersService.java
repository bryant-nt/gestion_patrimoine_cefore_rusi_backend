package bi.cefore.rusi.comptabilite.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

/**
 * États financiers de synthèse : bilan (actif / passif) et compte de résultat, calculés à partir des
 * soldes des comptes. Les correspondances comptes → rubriques suivent le plan de référence (classes 1 à 7)
 * et doivent être validées par la direction financière (cahier §16).
 */
@Service
public class EtatsFinanciersService {

    private final JdbcTemplate jdbc;
    private final EtatsComptablesService etats;

    public EtatsFinanciersService(JdbcTemplate jdbc, EtatsComptablesService etats) {
        this.jdbc = jdbc;
        this.etats = etats;
    }

    /** Rubrique du compte de résultat : racines de comptes et sens. */
    private record Rubrique(String code, String libelle, String[] racines) {
    }

    private static final Rubrique[] PRODUITS_EXPLOITATION = {
        new Rubrique("TA", "Ventes et prestations de services", new String[] {"70", "71"}),
        new Rubrique("TB", "Subventions d'exploitation", new String[] {"76"}),
        new Rubrique("TC", "Production stockée et immobilisée", new String[] {"72", "73"}),
        new Rubrique("TD", "Autres produits", new String[] {"74", "75"}),
        new Rubrique("TE", "Reprises sur dépréciations et provisions", new String[] {"78", "79"})};
    private static final Rubrique[] CHARGES_EXPLOITATION = {
        new Rubrique("RA", "Achats et variations de stocks", new String[] {"60", "61"}),
        new Rubrique("RB", "Services extérieurs", new String[] {"62", "63"}),
        new Rubrique("RC", "Autres charges", new String[] {"64"}),
        new Rubrique("RD", "Impôts et taxes", new String[] {"66"}),
        new Rubrique("RF", "Charges de personnel", new String[] {"65"}),
        new Rubrique("RG", "Dotations aux amortissements et provisions", new String[] {"68"})};
    private static final Rubrique[] PRODUITS_FINANCIERS = {new Rubrique("TF", "Revenus financiers", new String[] {"77"})};
    private static final Rubrique[] CHARGES_FINANCIERES = {new Rubrique("RH", "Frais financiers", new String[] {"67"})};
    private static final Rubrique[] HAO_PRODUITS = {new Rubrique("TH", "Produits hors activités ordinaires", new String[] {"82", "84", "86", "88"})};
    private static final Rubrique[] HAO_CHARGES = {new Rubrique("RI", "Charges hors activités ordinaires", new String[] {"81", "83", "85"})};
    private static final Rubrique[] IMPOTS = {new Rubrique("RJ", "Impôts sur le résultat", new String[] {"69", "89"})};

    public Map<String, Object> compteDeResultat(Long exerciceId, LocalDate fin) {
        EtatsComptablesService.Contexte c = etats.contexte(exerciceId, null, fin);
        Map<String, BigDecimal> soldes = soldes(c.entiteId(), c.exerciceId(), c.fin());
        Map<String, BigDecimal> soldesN1 = new LinkedHashMap<>();
        List<Map<String, Object>> prev = jdbc.queryForList("SELECT id, date_fin FROM exercices_comptables WHERE entite_id = ? AND date_fin < ? "
                + "AND deleted_at IS NULL ORDER BY date_fin DESC LIMIT 1", c.entiteId(), c.debutExercice());
        if (!prev.isEmpty()) {
            soldesN1 = soldes(c.entiteId(), ((Number) prev.get(0).get("id")).longValue(), ((java.sql.Date) prev.get(0).get("date_fin")).toLocalDate());
        }
        Map<String, Object> out = etats.entete(c, "Compte de résultat");
        Map<String, BigDecimal> totaux = new LinkedHashMap<>();
        List<Map<String, Object>> sections = new ArrayList<>();
        sections.add(section("Produits d'exploitation", PRODUITS_EXPLOITATION, soldes, soldesN1, false, totaux, "PE"));
        sections.add(section("Charges d'exploitation", CHARGES_EXPLOITATION, soldes, soldesN1, true, totaux, "CE"));
        sections.add(section("Produits financiers", PRODUITS_FINANCIERS, soldes, soldesN1, false, totaux, "PF"));
        sections.add(section("Charges financières", CHARGES_FINANCIERES, soldes, soldesN1, true, totaux, "CF"));
        sections.add(section("Produits HAO", HAO_PRODUITS, soldes, soldesN1, false, totaux, "PH"));
        sections.add(section("Charges HAO", HAO_CHARGES, soldes, soldesN1, true, totaux, "CH"));
        sections.add(section("Impôts sur le résultat", IMPOTS, soldes, soldesN1, true, totaux, "IS"));
        out.put("sections", sections);
        Map<String, Object> soldesInter = new LinkedHashMap<>();
        BigDecimal re = totaux.get("PE").subtract(totaux.get("CE"));
        BigDecimal rf = totaux.get("PF").subtract(totaux.get("CF"));
        BigDecimal rh = totaux.get("PH").subtract(totaux.get("CH"));
        BigDecimal rn = re.add(rf).add(rh).subtract(totaux.get("IS"));
        soldesInter.put("resultatExploitation", re);
        soldesInter.put("resultatFinancier", rf);
        soldesInter.put("resultatActivitesOrdinaires", re.add(rf));
        soldesInter.put("resultatHAO", rh);
        soldesInter.put("resultatNet", rn);
        BigDecimal reN1 = totaux.get("PE_N1").subtract(totaux.get("CE_N1"));
        BigDecimal rfN1 = totaux.get("PF_N1").subtract(totaux.get("CF_N1"));
        BigDecimal rhN1 = totaux.get("PH_N1").subtract(totaux.get("CH_N1"));
        soldesInter.put("resultatNetN1", reN1.add(rfN1).add(rhN1).subtract(totaux.get("IS_N1")));
        out.put("soldes", soldesInter);
        out.put("resultatNet", rn);
        return out;
    }

    private Map<String, Object> section(String titre, Rubrique[] rubs, Map<String, BigDecimal> soldes, Map<String, BigDecimal> soldesN1,
                                        boolean charge, Map<String, BigDecimal> totaux, String cle) {
        List<Map<String, Object>> lignes = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;
        BigDecimal totalN1 = BigDecimal.ZERO;
        for (Rubrique r : rubs) {
            BigDecimal m = somme(soldes, r.racines());
            BigDecimal m1 = somme(soldesN1, r.racines());
            if (!charge) {
                m = m.negate();
                m1 = m1.negate();
            }
            Map<String, Object> l = new LinkedHashMap<>();
            l.put("code", r.code());
            l.put("libelle", r.libelle());
            l.put("racines", String.join(", ", r.racines()));
            l.put("montant", m);
            l.put("montantN1", m1);
            lignes.add(l);
            total = total.add(m);
            totalN1 = totalN1.add(m1);
        }
        totaux.put(cle, total);
        totaux.put(cle + "_N1", totalN1);
        Map<String, Object> s = new LinkedHashMap<>();
        s.put("titre", titre);
        s.put("lignes", lignes);
        s.put("total", total);
        s.put("totalN1", totalN1);
        return s;
    }

    public Map<String, Object> bilan(Long exerciceId, LocalDate fin) {
        EtatsComptablesService.Contexte c = etats.contexte(exerciceId, null, fin);
        Map<String, BigDecimal> parCompte = soldes(c.entiteId(), c.exerciceId(), c.fin());
        Map<String, Object> out = etats.entete(c, "Bilan");
        BigDecimal resultat = BigDecimal.ZERO;
        for (Map.Entry<String, BigDecimal> e : parCompte.entrySet()) {
            char cl = e.getKey().charAt(0);
            if (cl == '6' || cl == '7' || cl == '8') {
                resultat = resultat.subtract(e.getValue());
            }
        }
        List<Map<String, Object>> actif = new ArrayList<>();
        actif.add(immo("Immobilisations incorporelles", parCompte, new String[] {"20"}, new String[] {"280"}));
        actif.add(immo("Immobilisations corporelles", parCompte, new String[] {"21", "22", "23", "24"}, new String[] {"281", "282", "283", "284", "289"}));
        actif.add(immo("Immobilisations financières", parCompte, new String[] {"25", "26", "27"}, new String[] {"29"}));
        actif.add(ligne("Stocks et en-cours", sommeSens(parCompte, new String[] {"3"}, true).subtract(sommeNeg(parCompte, new String[] {"39"}))));
        actif.add(ligne("Fournisseurs débiteurs, avances versées", sommeSens(parCompte, new String[] {"40"}, true)));
        actif.add(ligne("Clients et comptes rattachés", sommeSens(parCompte, new String[] {"41"}, true)));
        actif.add(ligne("Autres créances", sommeSens(parCompte, new String[] {"42", "43", "44", "45", "46", "47", "48"}, true)));
        actif.add(ligne("Trésorerie — actif", sommeSens(parCompte, new String[] {"5"}, true)));
        List<Map<String, Object>> passif = new ArrayList<>();
        passif.add(ligne("Capital et dotations", somme(parCompte, new String[] {"10"}).negate()));
        passif.add(ligne("Réserves", somme(parCompte, new String[] {"11"}).negate()));
        passif.add(ligne("Report à nouveau et résultats antérieurs", somme(parCompte, new String[] {"12"}).negate()));
        passif.add(ligne("Résultat net de l'exercice", resultat));
        passif.add(ligne("Subventions d'investissement", somme(parCompte, new String[] {"13", "14"}).negate()));
        passif.add(ligne("Provisions et comptes de liaison", somme(parCompte, new String[] {"15", "18", "19"}).negate()));
        passif.add(ligne("Emprunts et dettes financières", somme(parCompte, new String[] {"16", "17"}).negate()));
        passif.add(ligne("Fournisseurs", sommeSens(parCompte, new String[] {"40"}, false)));
        passif.add(ligne("Clients créditeurs, avances reçues", sommeSens(parCompte, new String[] {"41"}, false)));
        passif.add(ligne("Dettes fiscales et sociales", sommeSens(parCompte, new String[] {"42", "43", "44"}, false)));
        passif.add(ligne("Autres dettes", sommeSens(parCompte, new String[] {"45", "46", "47", "48"}, false)));
        passif.add(ligne("Trésorerie — passif", sommeSens(parCompte, new String[] {"5"}, false)));
        BigDecimal ta = BigDecimal.ZERO;
        for (Map<String, Object> l : actif) {
            ta = ta.add((BigDecimal) l.get("net"));
        }
        BigDecimal tp = BigDecimal.ZERO;
        for (Map<String, Object> l : passif) {
            tp = tp.add((BigDecimal) l.get("net"));
        }
        out.put("actif", actif);
        out.put("passif", passif);
        out.put("totalActif", ta);
        out.put("totalPassif", tp);
        out.put("resultat", resultat);
        out.put("equilibre", ta.compareTo(tp) == 0);
        out.put("ecart", ta.subtract(tp));
        return out;
    }

    /** Solde débiteur (positif) ou créditeur (négatif) de chaque compte à la date de fin. */
    private Map<String, BigDecimal> soldes(Long entite, Long exercice, LocalDate fin) {
        Map<String, BigDecimal> m = new LinkedHashMap<>();
        for (Map<String, Object> r : jdbc.queryForList("SELECT numero_compte, tiers_id, SUM(debit - credit) AS solde FROM v_grand_livre WHERE entite_id = ? "
                + "AND exercice_comptable_id = ? AND date_comptable <= ? GROUP BY numero_compte, tiers_id", entite, exercice, fin)) {
            String k = String.valueOf(r.get("numero_compte"));
            BigDecimal s = EtatsComptablesService.bd(r.get("solde"));
            if (r.get("tiers_id") != null) {
                k = k + "#" + r.get("tiers_id");
            }
            m.merge(k, s, BigDecimal::add);
        }
        return m;
    }

    private static BigDecimal somme(Map<String, BigDecimal> soldes, String[] racines) {
        BigDecimal t = BigDecimal.ZERO;
        for (Map.Entry<String, BigDecimal> e : soldes.entrySet()) {
            for (String r : racines) {
                if (e.getKey().startsWith(r)) {
                    t = t.add(e.getValue());
                    break;
                }
            }
        }
        return t;
    }

    private static BigDecimal sommeNeg(Map<String, BigDecimal> soldes, String[] racines) {
        return somme(soldes, racines).negate();
    }

    /**
     * Somme des soldes débiteurs (actif) ou créditeurs (passif) des comptes, tiers par tiers :
     * chaque solde est classé une seule fois selon son sens, ce qui garantit l'égalité actif = passif.
     */
    private static BigDecimal sommeSens(Map<String, BigDecimal> soldes, String[] racines, boolean debiteur) {
        BigDecimal t = BigDecimal.ZERO;
        for (Map.Entry<String, BigDecimal> e : soldes.entrySet()) {
            String k = e.getKey();
            boolean match = false;
            for (String r : racines) {
                if (k.startsWith(r)) {
                    match = true;
                    break;
                }
            }
            if (!match) {
                continue;
            }
            if (k.startsWith("28") || k.startsWith("29") || k.startsWith("39")) {
                continue;
            }
            BigDecimal v = e.getValue();
            if (debiteur && v.signum() > 0) {
                t = t.add(v);
            } else if (!debiteur && v.signum() < 0) {
                t = t.add(v.negate());
            }
        }
        return t;
    }

    private static Map<String, Object> immo(String libelle, Map<String, BigDecimal> soldes, String[] brut, String[] amort) {
        BigDecimal b = BigDecimal.ZERO;
        for (Map.Entry<String, BigDecimal> e : soldes.entrySet()) {
            for (String r : brut) {
                if (e.getKey().startsWith(r)) {
                    b = b.add(e.getValue());
                }
            }
        }
        BigDecimal a = somme(soldes, amort).negate();
        Map<String, Object> l = new LinkedHashMap<>();
        l.put("libelle", libelle);
        l.put("brut", b);
        l.put("amortissements", a);
        l.put("net", b.subtract(a));
        return l;
    }

    private static Map<String, Object> ligne(String libelle, BigDecimal net) {
        Map<String, Object> l = new LinkedHashMap<>();
        l.put("libelle", libelle);
        l.put("brut", net);
        l.put("amortissements", BigDecimal.ZERO);
        l.put("net", net);
        return l;
    }
}
