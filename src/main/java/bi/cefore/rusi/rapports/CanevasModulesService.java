package bi.cefore.rusi.rapports;

import bi.cefore.rusi.comptabilite.service.EtatsComptablesService.Contexte;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Canevas des modules Budget, Trésorerie (fiches), Analytique, Achats, Patrimoine, Paie, Reporting, Production,
 * Ventes, Stocks, Présences, Suivi et procédures. Chaque méthode renvoie les lignes du tableau (colonnes B et suivantes).
 */
@Service
@Transactional(readOnly = true)
public class CanevasModulesService {

    private static final BigDecimal CENT = BigDecimal.valueOf(100);

    private final JdbcTemplate jdbc;

    public CanevasModulesService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    /**
     * @param cellules valeurs à écrire dans des cellules précises du modèle (paramètres jaunes : solde théorique, quantité par lot…)
     */
    public List<List<Object>> lignes(String code, Contexte c, CanevasService.Parametres p, List<String> precisions, Map<String, Object> cellules) {
        return switch (code) {
            case "ADM-02" -> adm02();
            case "ADM-06", "PRS-03" -> new ArrayList<>();
            case "CPT-07" -> cpt07(c);
            case "CPT-08" -> cpt08(c);
            case "BUD-01" -> bud01(c);
            case "BUD-02" -> bud02(c);
            case "BUD-03" -> bud03(c);
            case "BUD-04" -> bud04(c);
            case "TRE-04" -> tre04(c);
            case "TRE-05" -> tre05(c);
            case "TRE-06" -> tre06(c, p, precisions);
            case "TRE-08" -> tre08(c, p, precisions, cellules);
            case "ANA-01" -> ana01(c);
            case "ANA-02" -> ana02(c);
            case "ANA-03" -> ana03(c);
            case "ANA-04" -> ana04(c);
            case "ANA-05" -> ana05(c);
            case "ANA-06" -> ana06(c);
            case "ACH-01" -> ach01(c);
            case "ACH-02" -> ach02(c);
            case "ACH-03" -> ach03(c);
            case "ACH-04" -> ach04(c);
            case "ACH-05" -> ach05(c);
            case "ACH-06" -> ach06();
            case "ACH-07" -> ach07(c);
            case "ACH-08" -> ach08(c);
            case "ACH-09" -> ach09(c);
            case "PAT-01" -> pat01(c);
            case "PAT-02" -> pat02(c);
            case "PAT-03" -> pat03(c);
            case "PAT-04" -> pat04(c, p, precisions, cellules);
            case "PAT-05" -> pat05(c, true);
            case "PAT-06" -> pat05(c, false);
            case "PAT-07" -> pat07(c, precisions, false);
            case "PAT-08" -> pat07(c, precisions, true);
            case "PAT-09" -> pat09(c);
            case "PAT-10" -> pat10(c);
            case "PAI-01" -> pai01(c);
            case "PAI-02" -> pai02(c, p, precisions);
            case "PAI-03" -> pai03(c);
            case "REP-01" -> rep01(c);
            case "REP-02" -> rep02(c, p, precisions);
            case "REP-03" -> rep03(c);
            case "PRO-01" -> pro01(c);
            case "PRO-02" -> pro02(c, p, precisions, cellules);
            case "PRO-03" -> pro03(c);
            case "VEN-01" -> ven01(c);
            case "VEN-02" -> ven02(c);
            case "VEN-03" -> ven03(c);
            case "STO-01" -> sto01(c, p, precisions);
            case "STO-02" -> sto02(c);
            case "STO-03" -> sto03(c, precisions);
            case "PRS-01" -> prs01(c, precisions);
            case "PRS-02" -> prs02(c);
            case "PRS-04" -> prs04(c, precisions);
            case "SUI-01" -> sui01(c);
            case "EVA-01" -> eva01(c);
            case "PRC-01" -> prc01();
            case "PRC-02" -> prc02(c);
            case "PRC-03" -> prc03(c);
            default -> throw new bi.cefore.rusi.shared.exception.BusinessException("CANEVAS", "Canevas non disponible : " + code);
        };
    }

    // ------------------------------------------------------------------ Paramétrage

    private static final String[][] MODULES_ADM02 = {
        {"Paramétrage et administration", "organisation,referentiel,exercice,audit,journalisation"},
        {"Comptabilité générale", "comptabilite"}, {"Gestion budgétaire", "budget"}, {"Trésorerie", "tresorerie"},
        {"Comptabilité analytique", "analytique"}, {"Achats, dépenses et fournisseurs", "achats"}, {"Gestion du patrimoine", "patrimoine"},
        {"Paie et personnel", "paie,rh"}, {"Production", "ventes"}, {"Ventes", "ventes"}, {"Stocks", "stocks"}, {"Présences", "rh"},
        {"Reporting", "reporting,projets,previsions"}};
    private static final String[] ROLES_ADM02 = {"ADMIN", "MAGASINIER", "TRESORIER", "COMPTABLE", "CHEF_COMPTABLE", "DIRECTEUR"};

    private List<List<Object>> adm02() {
        Map<String, Map<String, java.util.Set<String>>> droits = new LinkedHashMap<>();
        for (Map<String, Object> r : q("SELECT ro.code AS role, pe.module, pe.action FROM role_permissions rp JOIN roles ro ON ro.id = rp.role_id "
                + "JOIN permissions pe ON pe.id = rp.permission_id")) {
            droits.computeIfAbsent(s(r.get("role")), k -> new LinkedHashMap<>()).computeIfAbsent(s(r.get("module")), k -> new java.util.TreeSet<>())
                    .add(s(r.get("action")));
        }
        List<List<Object>> out = new ArrayList<>();
        for (String[] m : MODULES_ADM02) {
            List<Object> l = new ArrayList<>(List.of(m[0], m[1].replace(",", ", ")));
            for (String role : ROLES_ADM02) {
                java.util.Set<String> a = new java.util.TreeSet<>();
                for (String mod : m[1].split(",")) {
                    a.addAll(droits.getOrDefault(role, Map.of()).getOrDefault(mod, java.util.Set.of()));
                }
                StringBuilder sb = new StringBuilder();
                if (a.contains("CONSULTER") || a.contains("EXPORTER")) {
                    sb.append("L ");
                }
                if (a.stream().anyMatch(x -> List.of("CREER", "MODIFIER", "SUPPRIMER", "SOUMETTRE", "IMPORTER").contains(x))) {
                    sb.append("S ");
                }
                if (a.stream().anyMatch(x -> List.of("VALIDER", "APPROUVER", "COMPTABILISER", "AUTORISER", "CLOTURER", "SIGNER", "PAYER", "EXECUTER",
                        "CONTROLER", "CONFIRMER").contains(x))) {
                    sb.append("V ");
                }
                if (role.equals("ADMIN") && !a.isEmpty()) {
                    sb.append("A");
                }
                l.add(sb.toString().trim());
            }
            out.add(l);
        }
        return out;
    }

    // ------------------------------------------------------------------ Comptabilité : annexes et check-list

    private BigDecimal solde(Contexte c, String... racines) {
        BigDecimal t = BigDecimal.ZERO;
        for (String r : racines) {
            t = t.add(bd(jdbc.queryForObject("SELECT COALESCE(SUM(debit - credit), 0) FROM v_grand_livre WHERE entite_id = ? AND exercice_comptable_id = ? "
                    + "AND date_comptable <= ? AND numero_compte LIKE ?", BigDecimal.class, c.entiteId(), c.exerciceId(), c.fin(), r + "%")));
        }
        return t;
    }

    private List<List<Object>> cpt07(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        out.add(row(1, "Méthodes comptables", "Plan comptable national révisé du Burundi ; exercice du " + fr(c.debutExercice()) + " au "
                + fr(c.finExercice()) + " ; amortissement linéaire (dégressif sur option) ; évaluation au coût historique ; montants en FBu.", null, null));
        out.add(row(2, "Immobilisations", "Valeur brute des immobilisations (classe 2 hors amortissements).", solde(c, "20", "21", "22", "23", "24", "25", "26", "27"), null));
        out.add(row(3, "Amortissements", "Cumul des amortissements et dépréciations (28, 29).", solde(c, "28", "29").negate(), null));
        out.add(row(4, "Stocks", "Valeur des stocks et en-cours (classe 3).", solde(c, "3"), null));
        out.add(row(5, "Créances clients", "Solde des comptes clients (41).", solde(c, "41"), null));
        out.add(row(6, "Dettes fournisseurs", "Solde des comptes fournisseurs (40).", solde(c, "40").negate(), null));
        out.add(row(7, "Dettes fiscales et sociales", "Personnel, organismes sociaux et État (42 à 44).", solde(c, "42", "43", "44").negate(), null));
        out.add(row(8, "Trésorerie", "Banques et caisses (classe 5).", solde(c, "5"), null));
        out.add(row(9, "Subventions", "Subventions d'investissement (13, 14) et d'exploitation (76).", solde(c, "13", "14", "76").negate(), null));
        out.add(row(10, "Résultat de l'exercice", "Produits (classe 7) moins charges (classe 6).", solde(c, "7").negate().subtract(solde(c, "6")), null));
        out.add(row(11, "Engagements hors bilan", "Garanties, cautions et engagements reçus ou donnés (à compléter).", null, null));
        out.add(row(12, "Événements postérieurs à la clôture", "À compléter.", null, null));
        return out;
    }

    private List<List<Object>> cpt08(Contexte c) {
        LocalDate fin = c.finExercice();
        long brouillons = n("SELECT COUNT(*) FROM pieces_comptables WHERE entite_id = ? AND exercice_comptable_id = ? AND deleted_at IS NULL "
                + "AND statut NOT IN ('COMPTABILISEE','EXTOURNEE','ARCHIVEE','ANNULEE','REJETEE')", c.entiteId(), c.exerciceId());
        long ouvertes = n("SELECT COUNT(*) FROM periodes_comptables WHERE exercice_comptable_id = ? AND deleted_at IS NULL AND statut NOT LIKE 'CLOTUR%'",
                c.exerciceId());
        BigDecimal attente = solde(c, "47", "48");
        BigDecimal ecartBalance = bd(jdbc.queryForObject("SELECT COALESCE(SUM(debit) - SUM(credit), 0) FROM v_grand_livre WHERE entite_id = ? "
                + "AND exercice_comptable_id = ?", BigDecimal.class, c.entiteId(), c.exerciceId()));
        long nonRapproches = n("SELECT COUNT(*) FROM operations_bancaires WHERE entite_id = ? AND deleted_at IS NULL AND statut_rapprochement <> 'RAPPROCHE' "
                + "AND date_operation BETWEEN ? AND ?", c.entiteId(), c.debutExercice(), fin);
        long nonLettres = n("SELECT COUNT(*) FROM v_grand_livre WHERE entite_id = ? AND exercice_comptable_id = ? AND (numero_compte LIKE '40%' "
                + "OR numero_compte LIKE '41%') AND (code_lettrage IS NULL OR code_lettrage = '')", c.entiteId(), c.exerciceId());
        long amort = n("SELECT COUNT(*) FROM amortissements WHERE entite_id = ? AND exercice_comptable_id = ? AND deleted_at IS NULL", c.entiteId(), c.exerciceId());
        long invImmo = n("SELECT COUNT(*) FROM inventaires_physiques WHERE entite_id = ? AND deleted_at IS NULL AND date_reference BETWEEN ? AND ?",
                c.entiteId(), c.debutExercice(), fin);
        long invStock = n("SELECT COUNT(*) FROM inventaires_stock WHERE entite_id = ? AND deleted_at IS NULL AND date_reference_stock BETWEEN ? AND ?",
                c.entiteId(), c.debutExercice(), fin);
        String statutEx = jdbc.queryForList("SELECT statut FROM exercices_comptables WHERE id = ?", String.class, c.exerciceId()).stream().findFirst().orElse("");
        List<List<Object>> out = new ArrayList<>();
        out.add(tache("Saisie et comptabilisation de toutes les pièces", "Comptable", fin, brouillons == 0, brouillons + " pièce(s) non comptabilisée(s)"));
        out.add(tache("Rapprochement bancaire de tous les comptes", "Trésorier", fin.plusDays(10), nonRapproches == 0, nonRapproches + " opération(s) non rapprochée(s)"));
        out.add(tache("Pointage et lettrage des comptes de tiers (40, 41)", "Comptable", fin.plusDays(15), nonLettres == 0, nonLettres + " ligne(s) non lettrée(s)"));
        out.add(tache("Arrêté de caisse et PV de billetage", "Caissier", fin, null, "Voir TRE-08"));
        out.add(tache("Inventaire physique des immobilisations", "Gestionnaire du patrimoine", fin, invImmo > 0, invImmo + " inventaire(s) sur l'exercice"));
        out.add(tache("Inventaire des stocks", "Magasinier", fin, invStock > 0, invStock + " inventaire(s) sur l'exercice"));
        out.add(tache("Calcul et comptabilisation des amortissements", "Chef comptable", fin.plusDays(15), amort > 0, amort + " ligne(s) d'amortissement"));
        out.add(tache("Apurement des comptes d'attente (47, 48)", "Chef comptable", fin.plusDays(20), attente.signum() == 0, "Solde : " + attente.toPlainString()));
        out.add(tache("Contrôle de l'équilibre de la balance", "Chef comptable", fin.plusDays(20), ecartBalance.signum() == 0, "Écart : " + ecartBalance.toPlainString()));
        out.add(tache("Clôture des périodes (trimestres)", "Chef comptable", fin.plusDays(25), ouvertes == 0, ouvertes + " période(s) ouverte(s)"));
        out.add(tache("Production des états financiers et annexes (CPT-06, CPT-07)", "Chef comptable", fin.plusDays(60), null, ""));
        out.add(tache("Clôture de l'exercice et à-nouveaux", "Chef comptable", fin.plusDays(90), statutEx.toUpperCase().startsWith("CLOTUR"),
                "Exercice : " + humain(statutEx)));
        return out;
    }

    private static List<Object> tache(String t, String resp, LocalDate ech, Boolean fait, String obs) {
        return Arrays.asList(t, resp, ech, fait == null ? "À vérifier" : (fait ? "Fait" : "À faire"), fait != null && fait ? LocalDate.now() : null, obs);
    }

    // ------------------------------------------------------------------ Budget

    private Long exerciceBudgetaire(Contexte c) {
        List<Long> l = jdbc.queryForList("SELECT exercice_budgetaire_id FROM exercices_comptables WHERE id = ? AND exercice_budgetaire_id IS NOT NULL",
                Long.class, c.exerciceId());
        if (!l.isEmpty()) {
            return l.get(0);
        }
        return jdbc.queryForList("SELECT id FROM exercices_budgetaires WHERE entite_id = ? AND deleted_at IS NULL AND date_debut <= ? ORDER BY date_debut DESC LIMIT 1",
                Long.class, c.entiteId(), c.fin()).stream().findFirst().orElse(-1L);
    }

    private static final String LIGNES = "SELECT lb.id, lb.code, lb.libelle, COALESCE(NULLIF(lb.montant_revise, 0), lb.montant_initial, 0) AS budget, "
            + "COALESCE(lb.montant_engage,0) AS engage, COALESCE(lb.montant_liquide,0) AS liquide, COALESCE(lb.montant_paye,0) AS paye, "
            + "a.libelle AS activite, COALESCE(NULLIF(bt.denomination,''), bt.nom, 'Fonds propres') AS bailleur "
            + "FROM lignes_budgetaires lb JOIN budgets b ON b.id = lb.budget_id LEFT JOIN activites_ptba a ON a.id = lb.activite_ptba_id "
            + "LEFT JOIN tiers bt ON bt.id = b.bailleur_id WHERE b.entite_id = ? AND b.exercice_budgetaire_id = ? AND lb.deleted_at IS NULL AND b.deleted_at IS NULL ";

    private List<List<Object>> bud01(Contexte c) {
        Long eb = exerciceBudgetaire(c);
        List<Map<String, Object>> periodes = q("SELECT numero, date_debut, date_fin FROM periodes_budgetaires WHERE exercice_budgetaire_id = ? "
                + "AND deleted_at IS NULL ORDER BY numero", eb);
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> l : q(LIGNES + "ORDER BY lb.code", c.entiteId(), eb)) {
            BigDecimal[] t = {BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO};
            for (Map<String, Object> pv : q("SELECT date_prevision, montant_prevu FROM previsions_budgetaires WHERE ligne_budgetaire_id = ? AND deleted_at IS NULL",
                    l.get("id"))) {
                LocalDate d = date(pv.get("date_prevision"));
                for (int i = 0; i < periodes.size() && i < 4; i++) {
                    if (d != null && !d.isBefore(date(periodes.get(i).get("date_debut"))) && !d.isAfter(date(periodes.get(i).get("date_fin")))) {
                        t[i] = t[i].add(bd(pv.get("montant_prevu")));
                    }
                }
            }
            BigDecimal somme = t[0].add(t[1]).add(t[2]).add(t[3]);
            BigDecimal budget = bd(l.get("budget"));
            if (somme.signum() == 0 && budget.signum() != 0) {
                // pas de prévision trimestrielle : budget réparti en quatre parts égales
                BigDecimal q4 = budget.divide(BigDecimal.valueOf(4), 0, RoundingMode.DOWN);
                t = new BigDecimal[] {q4, q4, q4, budget.subtract(q4.multiply(BigDecimal.valueOf(3)))};
                somme = budget;
            }
            out.add(Arrays.asList(l.get("code"), l.get("activite"), l.get("libelle"), l.get("bailleur"), t[0], t[1], t[2], t[3], somme));
        }
        return out;
    }

    private List<List<Object>> bud02(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> l : q(LIGNES + "ORDER BY lb.code", c.entiteId(), exerciceBudgetaire(c))) {
            BigDecimal b = bd(l.get("budget"));
            BigDecimal r = bd(l.get("liquide"));
            BigDecimal taux = b.signum() == 0 ? BigDecimal.ZERO : r.divide(b, 4, RoundingMode.HALF_UP);
            String alerte = taux.compareTo(BigDecimal.ONE) > 0 ? "Dépassement" : taux.compareTo(new BigDecimal("0.9")) >= 0 ? "Alerte niveau 2"
                    : taux.compareTo(new BigDecimal("0.8")) >= 0 ? "Alerte niveau 1" : "Normal";
            out.add(Arrays.asList(l.get("code") + " — " + l.get("libelle"), l.get("activite"), l.get("bailleur"), b, bd(l.get("engage")), r, b.subtract(r), taux, alerte));
        }
        return out;
    }

    private List<List<Object>> bud03(Contexte c) {
        Map<String, BigDecimal[]> par = new TreeMap<>();
        for (Map<String, Object> l : q(LIGNES, c.entiteId(), exerciceBudgetaire(c))) {
            BigDecimal[] v = par.computeIfAbsent(s(l.get("bailleur")), k -> new BigDecimal[] {BigDecimal.ZERO, BigDecimal.ZERO});
            v[0] = v[0].add(bd(l.get("budget")));
            v[1] = v[1].add(bd(l.get("liquide")));
        }
        List<List<Object>> out = new ArrayList<>();
        par.forEach((k, v) -> out.add(Arrays.asList(k, v[0], v[1], v[0].subtract(v[1]), v[0].signum() == 0 ? BigDecimal.ZERO : v[1].divide(v[0], 4, RoundingMode.HALF_UP))));
        return out;
    }

    private List<List<Object>> bud04(Contexte c) {
        Map<Object, BigDecimal> dispo = new LinkedHashMap<>();
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> e : q("SELECT e.numero_engagement, e.date_engagement, e.objet, e.montant_engage, e.ligne_budgetaire_id, lb.code, "
                + "COALESCE(NULLIF(lb.montant_revise,0), lb.montant_initial, 0) AS budget, " + nomTiers("t") + " AS beneficiaire "
                + "FROM engagements_budgetaires e JOIN lignes_budgetaires lb ON lb.id = e.ligne_budgetaire_id LEFT JOIN tiers t ON t.id = e.tiers_id "
                + "WHERE e.entite_id = ? AND e.exercice_budgetaire_id = ? AND e.deleted_at IS NULL AND e.statut NOT IN ('ANNULE','REJETE') "
                + "ORDER BY e.ligne_budgetaire_id, e.date_engagement, e.id", c.entiteId(), exerciceBudgetaire(c))) {
            BigDecimal avant = dispo.computeIfAbsent(e.get("ligne_budgetaire_id"), k -> bd(e.get("budget")));
            BigDecimal mt = bd(e.get("montant_engage"));
            dispo.put(e.get("ligne_budgetaire_id"), avant.subtract(mt));
            LocalDate d = date(e.get("date_engagement"));
            if (d != null && !d.isBefore(c.debut()) && !d.isAfter(c.fin())) {
                out.add(Arrays.asList(e.get("numero_engagement"), d, e.get("code"), e.get("beneficiaire"), e.get("objet"), mt, avant, avant.subtract(mt)));
            }
        }
        out.sort((a, b) -> String.valueOf(a.get(1)).compareTo(String.valueOf(b.get(1))));
        return out;
    }

    // ------------------------------------------------------------------ Trésorerie (fiches)

    /** TRE-04 : une ligne par nature de mouvement ; le montant du mois est dans la 2e colonne du mois (E, H, K…), comme dans le modèle. */
    private List<List<Object>> tre04(Contexte c) {
        Map<String, BigDecimal[]> lignes = new TreeMap<>();
        for (Map<String, Object> m : q("SELECT sens, type_mouvement, MONTH(date_mouvement) AS mois, SUM(montant) AS total FROM mouvements_tresorerie "
                + "WHERE entite_id = ? AND statut <> 'ANNULE' AND deleted_at IS NULL AND DATE(date_mouvement) BETWEEN ? AND ? "
                + "GROUP BY sens, type_mouvement, MONTH(date_mouvement)", c.entiteId(), c.debut(), c.fin())) {
            String cle = ("ENTREE".equals(m.get("sens")) ? "1|Encaissement|" : "2|Décaissement|") + humain(m.get("type_mouvement"));
            lignes.computeIfAbsent(cle, k -> zeros(12))[((Number) m.get("mois")).intValue() - 1] = bd(m.get("total"));
        }
        List<List<Object>> out = new ArrayList<>();
        for (Map.Entry<String, BigDecimal[]> e : lignes.entrySet()) {
            String[] k = e.getKey().split("\\|");
            List<Object> l = new ArrayList<>(List.of(k[1], k[2]));
            BigDecimal tot = BigDecimal.ZERO;
            for (int i = 0; i < 12; i++) {
                l.add(null);
                l.add(e.getValue()[i]);
                l.add(null);
                tot = tot.add(e.getValue()[i]);
            }
            while (l.size() < 39) {
                l.add(null);
            }
            l.add(tot);
            out.add(l);
        }
        return out;
    }

    private List<List<Object>> tre05(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> m : q("SELECT m.date_mouvement, COALESCE(p.numero_piece, m.reference) AS fiche, CONCAT(cb.code, ' — ', cb.libelle) AS banque, "
                + "m.libelle, m.montant, (SELECT CONCAT(ca.code, ' — ', ca.libelle) FROM mouvements_tresorerie m2 JOIN caisses ca ON ca.id = m2.caisse_id "
                + "WHERE m2.piece_comptable_id = m.piece_comptable_id AND m2.sens = 'ENTREE' LIMIT 1) AS caisse "
                + "FROM mouvements_tresorerie m JOIN comptes_bancaires cb ON cb.id = m.compte_bancaire_id LEFT JOIN pieces_comptables p ON p.id = m.piece_comptable_id "
                + "WHERE m.entite_id = ? AND m.sens = 'SORTIE' AND m.statut <> 'ANNULE' AND m.deleted_at IS NULL AND DATE(m.date_mouvement) BETWEEN ? AND ? "
                + "ORDER BY m.date_mouvement, m.id", c.entiteId(), c.debut(), c.fin())) {
            BigDecimal mt = bd(m.get("montant"));
            out.add(Arrays.asList(m.get("fiche"), date(m.get("date_mouvement")), m.get("banque"), m.get("caisse") != null ? m.get("caisse") : m.get("libelle"),
                    m.get("libelle"), mt, MontantEnLettres.francs(mt), null));
        }
        return out;
    }

    private List<List<Object>> tre06(Contexte c, CanevasService.Parametres p, List<String> precisions) {
        if (p.caisseId() != null) {
            precisions.add("Caisse : " + lib("SELECT CONCAT(code, ' — ', libelle) FROM caisses WHERE id = ?", p.caisseId()));
        }
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> m : q("SELECT m.date_mouvement, m.numero_mouvement, m.sens, m.libelle, m.montant, "
                + "(SELECT " + nomTiers("t") + " FROM pieces_comptables_lignes pl JOIN tiers t ON t.id = pl.tiers_id WHERE pl.piece_comptable_id = m.piece_comptable_id "
                + " AND pl.tiers_id IS NOT NULL LIMIT 1) AS tiers, TRIM(CONCAT(COALESCE(u.nom,''), ' ', COALESCE(u.prenom,''))) AS agent "
                + "FROM mouvements_caisse m LEFT JOIN utilisateurs u ON u.id = m.effectue_par WHERE m.entite_id = ? AND m.deleted_at IS NULL "
                + "AND (? IS NULL OR m.caisse_id = ?) AND DATE(m.date_mouvement) BETWEEN ? AND ? ORDER BY m.date_mouvement, m.id",
                c.entiteId(), p.caisseId(), p.caisseId(), c.debut(), c.fin())) {
            BigDecimal mt = bd(m.get("montant"));
            out.add(Arrays.asList(date(m.get("date_mouvement")), m.get("numero_mouvement"), "ENTREE".equals(m.get("sens")) ? "Entrée" : "Sortie",
                    m.get("tiers") != null ? m.get("tiers") : m.get("agent"), m.get("libelle"), mt, MontantEnLettres.francs(mt), null));
        }
        return out;
    }

    private List<List<Object>> tre08(Contexte c, CanevasService.Parametres p, List<String> precisions, Map<String, Object> cellules) {
        if (p.caisseId() != null) {
            BigDecimal s = bd(jdbc.queryForObject("SELECT COALESCE(solde_initial,0) FROM caisses WHERE id = ?", BigDecimal.class, p.caisseId()))
                    .add(bd(jdbc.queryForObject("SELECT COALESCE(SUM(CASE WHEN sens = 'ENTREE' THEN montant ELSE -montant END),0) FROM mouvements_tresorerie "
                            + "WHERE caisse_id = ? AND statut <> 'ANNULE' AND deleted_at IS NULL AND DATE(date_mouvement) <= ?", BigDecimal.class, p.caisseId(), c.fin())));
            precisions.add("Caisse : " + lib("SELECT CONCAT(code, ' — ', libelle) FROM caisses WHERE id = ?", p.caisseId()) + " — arrêté au " + fr(c.fin()));
            cellules.put("C22", s.setScale(0, RoundingMode.HALF_UP));
        }
        List<List<Object>> out = new ArrayList<>();
        for (int coupure : new int[] {10000, 5000, 2000, 1000, 500, 100, 50, 10, 5, 1}) {
            out.add(Arrays.asList(BigDecimal.valueOf(coupure), null, null));
        }
        return out;
    }

    // ------------------------------------------------------------------ Comptabilité analytique

    private List<List<Object>> ana01(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT cc.code, cc.libelle, 'Centre de coûts' AS type, p.code AS parent, " + nomUser("u") + " AS resp, cc.est_actif AS actif "
                + "FROM centres_couts cc LEFT JOIN centres_couts p ON p.id = cc.centre_parent_id LEFT JOIN utilisateurs u ON u.id = cc.responsable_id "
                + "WHERE cc.entite_id = ? AND cc.deleted_at IS NULL "
                + "UNION ALL SELECT a.code, a.libelle, CONCAT('Axe ', COALESCE(a.type_axe,'')), p.code, NULL, a.est_actif FROM axes_analytiques a "
                + "LEFT JOIN axes_analytiques p ON p.id = a.axe_parent_id WHERE a.entite_id = ? AND a.deleted_at IS NULL "
                + "UNION ALL SELECT pr.code, pr.libelle, 'Projet', NULL, " + nomUser("u2") + ", pr.statut <> 'CLOTURE' FROM projets pr "
                + "LEFT JOIN utilisateurs u2 ON u2.id = pr.responsable_id WHERE pr.entite_id = ? AND pr.deleted_at IS NULL "
                + "UNION ALL SELECT ap.code, ap.libelle, 'Activité', pr.code, NULL, ap.statut <> 'ANNULEE' FROM activites_projet ap "
                + "JOIN projets pr ON pr.id = ap.projet_id WHERE ap.entite_id = ? AND ap.deleted_at IS NULL ORDER BY 1",
                c.entiteId(), c.entiteId(), c.entiteId(), c.entiteId())) {
            out.add(Arrays.asList(r.get("code"), r.get("libelle"), r.get("type"), r.get("parent"), r.get("resp"), vrai(r.get("actif")) ? "Actif" : "Inactif"));
        }
        return out;
    }

    private List<List<Object>> ana02(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT COALESCE(a.designation, l.designation) AS article, SUM(l.quantite) AS qte, SUM(l.montant_ht) AS montant "
                + "FROM factures_fournisseurs_lignes l JOIN factures_fournisseurs f ON f.id = l.facture_fournisseur_id LEFT JOIN articles a ON a.id = l.article_id "
                + "WHERE f.entite_id = ? AND f.deleted_at IS NULL AND l.deleted_at IS NULL AND f.date_facture BETWEEN ? AND ? "
                + "GROUP BY COALESCE(a.designation, l.designation) ORDER BY 1", c.entiteId(), c.debut(), c.fin())) {
            BigDecimal qte = bd(r.get("qte"));
            BigDecimal mt = bd(r.get("montant"));
            BigDecimal pu = qte.signum() == 0 ? BigDecimal.ZERO : mt.divide(qte, 2, RoundingMode.HALF_UP);
            out.add(Arrays.asList(r.get("article"), qte, pu, mt, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, mt, pu));
        }
        return out;
    }

    private List<List<Object>> ana03(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT COALESCE(av.designation, ap.libelle) AS produit, SUM(o.quantite_produite) AS qte, "
                + "SUM((SELECT COALESCE(SUM(cp.cout_total),0) FROM consommations_production cp WHERE cp.ordre_production_id = o.id AND cp.deleted_at IS NULL)) AS matieres, "
                + "SUM((SELECT COALESCE(SUM(k.montant),0) FROM couts_production k WHERE k.ordre_production_id = o.id AND k.deleted_at IS NULL "
                + "  AND (k.categorie_cout LIKE '%MAIN%' OR k.categorie_cout LIKE '%PERSONNEL%'))) AS mod_, "
                + "SUM((SELECT COALESCE(SUM(k.montant),0) FROM couts_production k WHERE k.ordre_production_id = o.id AND k.deleted_at IS NULL "
                + "  AND NOT (k.categorie_cout LIKE '%MAIN%' OR k.categorie_cout LIKE '%PERSONNEL%'))) AS indirect "
                + "FROM ordres_production o LEFT JOIN articles_vendus av ON av.id = o.article_vendu_id LEFT JOIN activites_production ap ON ap.id = o.activite_production_id "
                + "WHERE o.entite_id = ? AND o.deleted_at IS NULL AND o.date_ordre BETWEEN ? AND ? GROUP BY COALESCE(av.designation, ap.libelle) ORDER BY 1",
                c.entiteId(), c.debut(), c.fin())) {
            BigDecimal qte = bd(r.get("qte"));
            BigDecimal tot = bd(r.get("matieres")).add(bd(r.get("mod_"))).add(bd(r.get("indirect")));
            out.add(Arrays.asList(r.get("produit"), qte, bd(r.get("matieres")), bd(r.get("mod_")), bd(r.get("indirect")), tot,
                    qte.signum() == 0 ? BigDecimal.ZERO : tot.divide(qte, 2, RoundingMode.HALF_UP)));
        }
        return out;
    }

    private List<List<Object>> ana04(Contexte c) {
        Map<String, BigDecimal> coutUnitaire = new LinkedHashMap<>();
        for (List<Object> l : ana03(c)) {
            coutUnitaire.put(s(l.get(0)), bd(l.get(6)));
        }
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT COALESCE(av.designation, cs.libelle, l.designation) AS produit, SUM(l.quantite) AS qte, SUM(l.montant_ht) AS ca "
                + "FROM factures_clients_lignes l JOIN factures_clients f ON f.id = l.facture_client_id LEFT JOIN articles_vendus av ON av.id = l.article_vendu_id "
                + "LEFT JOIN catalogues_services cs ON cs.id = l.catalogue_service_id WHERE f.entite_id = ? AND f.deleted_at IS NULL AND l.deleted_at IS NULL "
                + "AND f.statut NOT IN ('ANNULEE','BROUILLON') AND f.date_facture BETWEEN ? AND ? GROUP BY 1 ORDER BY 1", c.entiteId(), c.debut(), c.fin())) {
            BigDecimal qte = bd(r.get("qte"));
            BigDecimal ca = bd(r.get("ca"));
            BigDecimal cp = coutUnitaire.getOrDefault(s(r.get("produit")), BigDecimal.ZERO).multiply(qte);
            BigDecimal cr = cp;
            BigDecimal res = ca.subtract(cr);
            out.add(Arrays.asList(r.get("produit"), qte, cp, BigDecimal.ZERO, cr, qte.signum() == 0 ? BigDecimal.ZERO : ca.divide(qte, 2, RoundingMode.HALF_UP),
                    ca, res, ca.signum() == 0 ? null : res.divide(ca, 4, RoundingMode.HALF_UP)));
        }
        return out;
    }

    private List<List<Object>> ana05(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT id, libelle, montant_total, methode_repartition, base_repartition FROM repartitions_couts WHERE entite_id = ? "
                + "AND deleted_at IS NULL AND date_repartition BETWEEN ? AND ? ORDER BY date_repartition, id", c.entiteId(), c.debut(), c.fin())) {
            List<Map<String, Object>> ls = q("SELECT COALESCE(cc.libelle, pr.libelle, ap.libelle, ax.libelle) AS centre, l.pourcentage, l.montant "
                    + "FROM repartitions_couts_lignes l LEFT JOIN centres_couts cc ON cc.id = l.centre_cout_id LEFT JOIN projets pr ON pr.id = l.projet_id "
                    + "LEFT JOIN activites_projet ap ON ap.id = l.activite_projet_id LEFT JOIN axes_analytiques ax ON ax.id = l.axe_analytique_id "
                    + "WHERE l.repartition_cout_id = ? AND l.deleted_at IS NULL ORDER BY l.id LIMIT 3", r.get("id"));
            List<Object> l = new ArrayList<>(List.of(s(r.get("libelle")) + (ls.isEmpty() ? "" : " (" + String.join(" / ", ls.stream().map(x -> s(x.get("centre"))).toList()) + ")"),
                    bd(r.get("montant_total")), humain(r.get("methode_repartition")) + (r.get("base_repartition") != null ? " — " + r.get("base_repartition") : "")));
            BigDecimal tot = BigDecimal.ZERO;
            for (int i = 0; i < 3; i++) {
                BigDecimal pc = i < ls.size() ? bd(ls.get(i).get("pourcentage")).divide(CENT, 4, RoundingMode.HALF_UP) : BigDecimal.ZERO;
                tot = tot.add(pc);
                l.add(pc);
            }
            l.add(tot.compareTo(BigDecimal.ONE) == 0 ? "OK" : "≠ 100 %");
            for (int i = 0; i < 3; i++) {
                l.add(i < ls.size() ? bd(ls.get(i).get("montant")) : BigDecimal.ZERO);
            }
            out.add(l);
        }
        return out;
    }

    private List<List<Object>> ana06(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT p.date_piece, p.numero_piece, pl.libelle, cc.numero_compte, COALESCE(ce.code, pr.code, ap.code, ax.code) AS code, "
                + "COALESCE(ce.libelle, pr.libelle, ap.libelle, ax.libelle) AS centre, a.montant_affecte "
                + "FROM affectations_analytiques a LEFT JOIN pieces_comptables_lignes pl ON pl.id = a.piece_comptable_ligne_id "
                + "LEFT JOIN pieces_comptables p ON p.id = pl.piece_comptable_id LEFT JOIN comptes_comptables cc ON cc.id = pl.compte_comptable_id "
                + "LEFT JOIN centres_couts ce ON ce.id = a.centre_cout_id LEFT JOIN projets pr ON pr.id = a.projet_id "
                + "LEFT JOIN activites_projet ap ON ap.id = a.activite_projet_id LEFT JOIN axes_analytiques ax ON ax.id = a.axe_analytique_id "
                + "WHERE a.entite_id = ? AND a.deleted_at IS NULL AND COALESCE(p.date_piece, a.date_affectation) BETWEEN ? AND ? "
                + "ORDER BY COALESCE(p.date_piece, a.date_affectation), a.id", c.entiteId(), c.debut(), c.fin())) {
            out.add(Arrays.asList(date(r.get("date_piece")), r.get("numero_piece"), r.get("libelle"), r.get("numero_compte"), r.get("code"), r.get("centre"),
                    bd(r.get("montant_affecte"))));
        }
        return out;
    }

    // ------------------------------------------------------------------ Achats

    private List<List<Object>> ach01(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT d.numero_demande, a.code, COALESCE(l.designation, a.designation) AS designation, l.description, l.quantite, "
                + "u.libelle AS unite, l.prix_unitaire_estime, l.montant_estime, d.date_besoin, s.nom AS service FROM demandes_achat_lignes l "
                + "JOIN demandes_achat d ON d.id = l.demande_achat_id LEFT JOIN articles a ON a.id = l.article_id LEFT JOIN unites_mesure u ON u.id = l.unite_mesure_id "
                + "LEFT JOIN services s ON s.id = d.service_id WHERE d.entite_id = ? AND d.deleted_at IS NULL AND l.deleted_at IS NULL "
                + "AND d.date_demande BETWEEN ? AND ? ORDER BY d.date_demande, d.id, l.ordre_ligne", c.entiteId(), c.debut(), c.fin())) {
            out.add(Arrays.asList(r.get("code") != null ? r.get("code") : r.get("numero_demande"), joindre(r.get("designation"), r.get("description")),
                    bd(r.get("quantite")), r.get("unite"), bd(r.get("prix_unitaire_estime")), bd(r.get("montant_estime")), date(r.get("date_besoin")), r.get("service")));
        }
        return out;
    }

    private List<List<Object>> ach02(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> cs : q("SELECT id, numero_consultation, objet FROM consultations_fournisseurs WHERE entite_id = ? AND deleted_at IS NULL "
                + "AND date_lancement BETWEEN ? AND ? ORDER BY date_lancement, id", c.entiteId(), c.debut(), c.fin())) {
            List<Map<String, Object>> offres = q("SELECT " + nomTiers("t") + " AS f, o.montant_ttc FROM offres_fournisseurs o JOIN tiers t ON t.id = o.fournisseur_id "
                    + "WHERE o.consultation_id = ? AND o.deleted_at IS NULL ORDER BY COALESCE(o.rang_classement, 99), o.montant_ttc LIMIT 3", cs.get("id"));
            List<Object> l = new ArrayList<>(List.of(cs.get("numero_consultation") + " — " + cs.get("objet") + " (" + String.join(" / ",
                    offres.stream().map(o -> s(o.get("f"))).toList()) + ")", BigDecimal.ONE));
            BigDecimal min = null;
            int imin = -1;
            for (int i = 0; i < 3; i++) {
                l.add(i < offres.size() ? bd(offres.get(i).get("montant_ttc")) : null);
            }
            for (int i = 0; i < 3; i++) {
                BigDecimal v = i < offres.size() ? bd(offres.get(i).get("montant_ttc")) : null;
                l.add(v);
                if (v != null && (min == null || v.compareTo(min) < 0)) {
                    min = v;
                    imin = i;
                }
            }
            l.add(imin < 0 ? null : s(offres.get(imin).get("f")));
            out.add(l);
        }
        return out;
    }

    private List<List<Object>> ach03(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT ca.numero_commande, ca.date_commande, " + nomTiers("t") + " AS f, l.designation, l.quantite_commandee, l.prix_unitaire, "
                + "l.montant_ht, l.taux_taxe, l.montant_taxe, l.montant_ttc FROM commandes_achat_lignes l JOIN commandes_achat ca ON ca.id = l.commande_achat_id "
                + "LEFT JOIN tiers t ON t.id = ca.fournisseur_id WHERE ca.entite_id = ? AND ca.deleted_at IS NULL AND l.deleted_at IS NULL "
                + "AND ca.date_commande BETWEEN ? AND ? ORDER BY ca.date_commande, ca.id, l.ordre_ligne", c.entiteId(), c.debut(), c.fin())) {
            out.add(Arrays.asList(r.get("numero_commande"), date(r.get("date_commande")), r.get("f"), r.get("designation"), bd(r.get("quantite_commandee")),
                    bd(r.get("prix_unitaire")), bd(r.get("montant_ht")), taux(r.get("taux_taxe")), bd(r.get("montant_taxe")), bd(r.get("montant_ttc"))));
        }
        return out;
    }

    private List<List<Object>> ach04(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT ca.numero_commande, cl.designation, cl.quantite_commandee, rl.quantite_recue, rl.etat_conformite, "
                + "COALESCE(rl.observation, rl.motif_rejet) AS obs, " + nomUser("u") + " AS recep FROM receptions_lignes rl JOIN receptions re ON re.id = rl.reception_id "
                + "JOIN commandes_achat_lignes cl ON cl.id = rl.commande_achat_ligne_id JOIN commandes_achat ca ON ca.id = re.commande_achat_id "
                + "LEFT JOIN utilisateurs u ON u.id = re.receptionne_par WHERE re.entite_id = ? AND re.deleted_at IS NULL AND rl.deleted_at IS NULL "
                + "AND re.date_reception BETWEEN ? AND ? ORDER BY re.date_reception, re.id", c.entiteId(), c.debut(), c.fin())) {
            BigDecimal cmd = bd(r.get("quantite_commandee"));
            BigDecimal rec = bd(r.get("quantite_recue"));
            out.add(Arrays.asList(r.get("numero_commande"), r.get("designation"), cmd, rec, rec.subtract(cmd), humain(r.get("etat_conformite")), r.get("obs"), r.get("recep")));
        }
        return out;
    }

    private List<List<Object>> ach05(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT f.numero_facture, f.date_facture, " + nomTiers("t") + " AS fo, f.montant_ht, f.montant_taxes, f.montant_ttc, "
                + "f.montant_paye, f.montant_restant, f.date_echeance, f.statut FROM factures_fournisseurs f LEFT JOIN tiers t ON t.id = f.fournisseur_id "
                + "WHERE f.entite_id = ? AND f.deleted_at IS NULL AND f.date_facture BETWEEN ? AND ? ORDER BY f.date_facture, f.id", c.entiteId(), c.debut(), c.fin())) {
            BigDecimal ht = bd(r.get("montant_ht"));
            BigDecimal tva = bd(r.get("montant_taxes"));
            BigDecimal ttc = bd(r.get("montant_ttc"));
            BigDecimal paye = bd(r.get("montant_paye"));
            String etat = paye.signum() == 0 ? "Non payée" : paye.compareTo(ttc) >= 0 ? "Payée" : "Partiellement payée";
            out.add(Arrays.asList(r.get("numero_facture"), date(r.get("date_facture")), r.get("fo"), ht, ht.signum() == 0 ? null : tva.divide(ht, 4, RoundingMode.HALF_UP),
                    tva, ttc, BigDecimal.ZERO, ttc, date(r.get("date_echeance")), etat));
        }
        return out;
    }

    private List<List<Object>> ach06() {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT COALESCE(tf.compte_auxiliaire, t.code) AS code, " + nomTiers("t") + " AS rs, t.numero_identification, t.adresse, "
                + "t.telephone, t.email, tf.domaine_activite, (SELECT GROUP_CONCAT(tb.numero_masque SEPARATOR ', ') FROM tiers_bancaires tb WHERE tb.tiers_id = t.id "
                + "AND tb.deleted_at IS NULL) AS banque, (SELECT ROUND(AVG(e.note_globale), 1) FROM evaluations_fournisseurs e WHERE e.fournisseur_id = t.id "
                + "AND e.deleted_at IS NULL) AS note FROM tiers_fournisseurs tf JOIN tiers t ON t.id = tf.tiers_id WHERE tf.deleted_at IS NULL AND t.deleted_at IS NULL "
                + "ORDER BY 1")) {
            out.add(Arrays.asList(r.get("code"), r.get("rs"), r.get("numero_identification"), null, r.get("adresse"), r.get("telephone"), r.get("email"),
                    r.get("domaine_activite"), r.get("banque"), r.get("note") == null ? null : r.get("note") + " / 20"));
        }
        return out;
    }

    private List<List<Object>> ach07(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        LocalDate ref = c.fin();
        for (Map<String, Object> r : q("SELECT " + nomTiers("t") + " AS tiers, 'Dette fournisseur' AS nature, f.numero_facture, f.date_facture, f.date_echeance, "
                + "f.montant_ttc, f.montant_paye AS regle FROM factures_fournisseurs f LEFT JOIN tiers t ON t.id = f.fournisseur_id WHERE f.entite_id = ? "
                + "AND f.deleted_at IS NULL AND f.statut NOT IN ('ANNULEE','BROUILLON','REJETEE') AND f.date_facture <= ? AND COALESCE(f.montant_restant, f.montant_ttc) > 0 "
                + "UNION ALL SELECT " + nomTiers("t") + ", 'Créance client', f.numero_facture, f.date_facture, f.date_echeance, f.montant_ttc, f.montant_encaisse "
                + "FROM factures_clients f LEFT JOIN tiers t ON t.id = f.client_id WHERE f.entite_id = ? AND f.deleted_at IS NULL "
                + "AND f.statut NOT IN ('ANNULEE','BROUILLON') AND f.date_facture <= ? AND COALESCE(f.montant_restant, f.montant_ttc) > 0 ORDER BY 2, 5",
                c.entiteId(), ref, c.entiteId(), ref)) {
            BigDecimal mt = bd(r.get("montant_ttc"));
            BigDecimal rg = bd(r.get("regle"));
            LocalDate ech = date(r.get("date_echeance"));
            long retard = ech == null ? 0 : Math.max(0, ChronoUnit.DAYS.between(ech, ref));
            String tranche = ech == null || !ref.isAfter(ech) ? "Non échue" : retard <= 30 ? "0 à 30 jours" : retard <= 60 ? "31 à 60 jours"
                    : retard <= 90 ? "61 à 90 jours" : "Plus de 90 jours";
            out.add(Arrays.asList(r.get("tiers"), r.get("nature"), r.get("numero_facture"), date(r.get("date_facture")), ech, mt, rg, mt.subtract(rg), retard, tranche));
        }
        return out;
    }

    private List<List<Object>> ach08(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT o.numero_ordre, o.date_ordre, " + nomTiers("t") + " AS benef, o.objet, o.montant, mp.libelle AS mode, "
                + "COALESCE(CONCAT(cb.code, ' — ', cb.libelle), CONCAT(ca.code, ' — ', ca.libelle)) AS compte FROM ordres_paiement o "
                + "LEFT JOIN tiers t ON t.id = o.tiers_beneficiaire_id LEFT JOIN modes_paiement mp ON mp.id = o.mode_paiement_id "
                + "LEFT JOIN comptes_bancaires cb ON cb.id = o.compte_bancaire_id LEFT JOIN caisses ca ON ca.id = o.caisse_id "
                + "WHERE o.entite_id = ? AND o.deleted_at IS NULL AND o.date_ordre BETWEEN ? AND ? ORDER BY o.date_ordre, o.id", c.entiteId(), c.debut(), c.fin())) {
            BigDecimal mt = bd(r.get("montant"));
            out.add(Arrays.asList(r.get("numero_ordre"), date(r.get("date_ordre")), r.get("benef"), r.get("objet"), mt, BigDecimal.ZERO, mt, r.get("mode"), r.get("compte")));
        }
        return out;
    }

    private List<List<Object>> ach09(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT k.numero_contrat, k.objet, " + nomTiers("t") + " AS titulaire, k.date_signature, k.date_fin, k.montant_contrat, k.statut, "
                + "(SELECT COALESCE(SUM(f.montant_paye),0) FROM factures_fournisseurs f WHERE f.deleted_at IS NULL AND f.fournisseur_id = k.fournisseur_id "
                + " AND (k.commande_achat_id IS NULL OR f.commande_achat_id = k.commande_achat_id) AND f.date_facture >= COALESCE(k.date_debut, k.date_signature)) AS paye "
                + "FROM contrats_fournisseurs k LEFT JOIN tiers t ON t.id = k.fournisseur_id WHERE k.entite_id = ? AND k.deleted_at IS NULL ORDER BY k.date_signature, k.id",
                c.entiteId())) {
            BigDecimal mt = bd(r.get("montant_contrat"));
            BigDecimal paye = bd(r.get("paye")).min(mt.signum() > 0 ? mt : bd(r.get("paye")));
            out.add(Arrays.asList(r.get("numero_contrat"), r.get("objet"), r.get("titulaire"), date(r.get("date_signature")), date(r.get("date_fin")), mt, paye,
                    mt.subtract(paye), humain(r.get("statut"))));
        }
        return out;
    }

    // ------------------------------------------------------------------ Patrimoine

    private static final String IMMOS = "SELECT i.id, COALESCE(i.numero_inventaire, i.code_immobilisation) AS code, i.designation, ci.libelle AS categorie, "
            + "cc.numero_compte, i.date_acquisition, COALESCE(i.date_debut_amortissement, i.date_mise_service, i.date_acquisition) AS debut_amort, i.valeur_acquisition, "
            + "COALESCE(i.valeur_residuelle,0) AS residuelle, COALESCE(i.duree_amortissement, ci.duree_amortissement_mois, 60) AS duree_mois, i.methode_amortissement, "
            + "i.numero_serie, i.etat_bien, i.statut, " + "COALESCE(NULLIF(f.denomination,''), f.nom) AS fournisseur, "
            + "(SELECT COALESCE(a.lieu_affectation, s.nom) FROM affectations_immobilisations a LEFT JOIN services s ON s.id = a.service_id WHERE a.immobilisation_id = i.id "
            + " AND a.deleted_at IS NULL ORDER BY a.date_affectation DESC, a.id DESC LIMIT 1) AS localisation, "
            + "(SELECT TRIM(CONCAT(COALESCE(u.nom,''), ' ', COALESCE(u.prenom,''))) FROM affectations_immobilisations a JOIN utilisateurs u ON u.id = a.utilisateur_id "
            + " WHERE a.immobilisation_id = i.id AND a.deleted_at IS NULL ORDER BY a.date_affectation DESC, a.id DESC LIMIT 1) AS affectataire "
            + "FROM immobilisations i LEFT JOIN categories_immobilisations ci ON ci.id = i.categorie_immobilisation_id "
            + "LEFT JOIN comptes_comptables cc ON cc.id = i.compte_comptable_id LEFT JOIN tiers f ON f.id = i.fournisseur_id "
            + "WHERE i.entite_id = ? AND i.deleted_at IS NULL ";

    private List<List<Object>> pat01(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q(IMMOS + "ORDER BY 2", c.entiteId())) {
            BigDecimal ans = bd(r.get("duree_mois")).divide(BigDecimal.valueOf(12), 2, RoundingMode.HALF_UP);
            BigDecimal base = bd(r.get("valeur_acquisition")).subtract(bd(r.get("residuelle")));
            out.add(Arrays.asList(r.get("code"), r.get("designation"), r.get("categorie"), r.get("numero_compte"), date(r.get("date_acquisition")),
                    bd(r.get("valeur_acquisition")), ans, ans.signum() == 0 ? null : BigDecimal.ONE.divide(ans, 4, RoundingMode.HALF_UP),
                    ans.signum() == 0 ? null : base.divide(ans, 0, RoundingMode.HALF_UP), r.get("fournisseur"), r.get("numero_serie"), r.get("localisation"),
                    r.get("affectataire"), humain(r.get("etat_bien") != null ? r.get("etat_bien") : r.get("statut"))));
        }
        return out;
    }

    private List<List<Object>> pat02(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT COALESCE(i.numero_inventaire, i.code_immobilisation) AS code, i.designation, "
                + "COALESCE(m.lieu_source, ss.nom) AS src, COALESCE(m.lieu_destination, sd.nom) AS dst, " + nomUser("us") + " AS usrc, " + nomUser("ud") + " AS udst, "
                + "m.date_mouvement, m.motif, " + nomUser("uv") + " AS visa FROM mouvements_immobilisations m JOIN immobilisations i ON i.id = m.immobilisation_id "
                + "LEFT JOIN services ss ON ss.id = m.service_source_id LEFT JOIN services sd ON sd.id = m.service_destination_id "
                + "LEFT JOIN utilisateurs us ON us.id = m.utilisateur_source_id LEFT JOIN utilisateurs ud ON ud.id = m.utilisateur_destination_id "
                + "LEFT JOIN utilisateurs uv ON uv.id = m.valide_par WHERE m.entite_id = ? AND m.deleted_at IS NULL AND m.date_mouvement BETWEEN ? AND ? "
                + "ORDER BY m.date_mouvement, m.id", c.entiteId(), c.debut(), c.fin())) {
            out.add(Arrays.asList(r.get("code"), r.get("designation"), r.get("src"), r.get("dst"), vide(r.get("usrc")), vide(r.get("udst")), date(r.get("date_mouvement")),
                    r.get("motif"), vide(r.get("visa"))));
        }
        return out;
    }

    private List<List<Object>> pat03(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        LocalDate ref = c.fin();
        for (Map<String, Object> r : q(IMMOS + "AND i.statut NOT IN ('CEDE','REFORME','SORTI') ORDER BY 2", c.entiteId())) {
            BigDecimal valeur = bd(r.get("valeur_acquisition"));
            BigDecimal base = valeur.subtract(bd(r.get("residuelle")));
            BigDecimal ans = bd(r.get("duree_mois")).divide(BigDecimal.valueOf(12), 4, RoundingMode.HALF_UP);
            BigDecimal dot = ans.signum() == 0 ? BigDecimal.ZERO : base.divide(ans, 0, RoundingMode.HALF_UP);
            LocalDate debut = date(r.get("debut_amort"));
            BigDecimal ecoulees = debut == null || debut.isAfter(ref) ? BigDecimal.ZERO
                    : BigDecimal.valueOf(ChronoUnit.DAYS.between(debut, ref) + 1).divide(BigDecimal.valueOf(365), 2, RoundingMode.HALF_UP).min(ans);
            BigDecimal cumul = dot.multiply(ecoulees).setScale(0, RoundingMode.HALF_UP).min(base);
            out.add(Arrays.asList(r.get("code"), r.get("designation"), date(r.get("date_acquisition")), valeur, ans.setScale(1, RoundingMode.HALF_UP), dot, ecoulees,
                    cumul, valeur.subtract(cumul)));
        }
        return out;
    }

    private List<List<Object>> pat04(Contexte c, CanevasService.Parametres p, List<String> precisions, Map<String, Object> cellules) {
        if (p.immobilisationId() == null) {
            throw new bi.cefore.rusi.shared.exception.BusinessException("CANEVAS", "Choisissez l'immobilisation (bien) à présenter.");
        }
        List<Map<String, Object>> l = q(IMMOS + "AND i.id = ?", c.entiteId(), p.immobilisationId());
        if (l.isEmpty()) {
            return new ArrayList<>();
        }
        Map<String, Object> r = l.get(0);
        int ans = Math.max(1, (int) Math.round(bd(r.get("duree_mois")).doubleValue() / 12));
        BigDecimal coef = ans <= 2 ? BigDecimal.ONE : ans <= 4 ? new BigDecimal("1.5") : ans <= 6 ? new BigDecimal("2") : new BigDecimal("2.5");
        BigDecimal tauxD = coef.divide(BigDecimal.valueOf(ans), 4, RoundingMode.HALF_UP);
        BigDecimal vnc = bd(r.get("valeur_acquisition"));
        precisions.add("Bien : " + r.get("code") + " — " + r.get("designation") + " — valeur " + vnc.toPlainString() + " FBu — durée " + ans + " ans — coefficient " + coef);
        cellules.put("C5", vnc);
        cellules.put("C6", ans);
        cellules.put("C7", coef);
        LocalDate debut = date(r.get("debut_amort"));
        int annee0 = debut == null ? LocalDate.now().getYear() : debut.getYear();
        BigDecimal cumul = BigDecimal.ZERO;
        List<List<Object>> out = new ArrayList<>();
        for (int i = 0; i < ans; i++) {
            int restantes = ans - i;
            BigDecimal lineaire = BigDecimal.ONE.divide(BigDecimal.valueOf(restantes), 4, RoundingMode.HALF_UP);
            BigDecimal taux = tauxD.max(lineaire);
            BigDecimal annuite = i == ans - 1 ? vnc : vnc.multiply(taux).setScale(0, RoundingMode.HALF_UP);
            cumul = cumul.add(annuite);
            out.add(Arrays.asList(annee0 + i, restantes, vnc, taux, annuite, cumul, vnc.subtract(annuite)));
            vnc = vnc.subtract(annuite);
        }
        return out;
    }

    private List<List<Object>> pat05(Contexte c, boolean cession) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT s.numero_sortie, COALESCE(i.numero_inventaire, i.code_immobilisation) AS code, i.designation, s.valeur_acquisition, "
                + "s.cumul_amortissements, s.valeur_comptable_nette, s.prix_cession, " + nomTiers("t") + " AS acq, s.date_sortie, "
                + "COALESCE(s.description_motif, s.motif_sortie) AS motif, s.statut FROM sorties_immobilisations s JOIN immobilisations i ON i.id = s.immobilisation_id "
                + "LEFT JOIN tiers t ON t.id = s.acquereur_id WHERE s.entite_id = ? AND s.deleted_at IS NULL AND s.date_sortie BETWEEN ? AND ? AND "
                + (cession ? "s.motif_sortie IN ('CESSION','VENTE')" : "s.motif_sortie NOT IN ('CESSION','VENTE')") + " ORDER BY s.date_sortie, s.id",
                c.entiteId(), c.debut(), c.fin())) {
            BigDecimal vnc = bd(r.get("valeur_comptable_nette"));
            out.add(cession
                    ? Arrays.asList(r.get("numero_sortie"), r.get("code"), r.get("designation"), bd(r.get("valeur_acquisition")), bd(r.get("cumul_amortissements")), vnc,
                            bd(r.get("prix_cession")), bd(r.get("prix_cession")).subtract(vnc), r.get("acq"), date(r.get("date_sortie")), r.get("motif"))
                    : Arrays.asList(r.get("numero_sortie"), r.get("code"), r.get("designation"), bd(r.get("valeur_acquisition")), bd(r.get("cumul_amortissements")), vnc,
                            r.get("motif"), date(r.get("date_sortie")), null, humain(r.get("statut"))));
        }
        return out;
    }

    private List<List<Object>> pat07(Contexte c, List<String> precisions, boolean rapprochement) {
        List<Map<String, Object>> inv = q("SELECT id, numero_inventaire, libelle, date_reference FROM inventaires_physiques WHERE entite_id = ? AND deleted_at IS NULL "
                + "AND COALESCE(date_reference, date_debut) <= ? ORDER BY COALESCE(date_reference, date_debut) DESC, id DESC LIMIT 1", c.entiteId(), c.fin());
        List<List<Object>> out = new ArrayList<>();
        if (inv.isEmpty()) {
            precisions.add("Aucun inventaire physique enregistré à cette date");
            return out;
        }
        precisions.add("Inventaire " + inv.get(0).get("numero_inventaire") + " — " + vide(inv.get(0).get("libelle")) + " du " + fr(date(inv.get(0).get("date_reference"))));
        for (Map<String, Object> r : q("SELECT COALESCE(i.numero_inventaire, i.code_immobilisation) AS code, i.designation, l.lieu_theorique, l.lieu_constate, "
                + "l.bien_present, l.etat_constate, l.observation, l.ecart_constate, " + nomUser("u") + " AS compteur, i.valeur_comptable_nette, i.valeur_acquisition "
                + "FROM inventaires_physiques_lignes l JOIN immobilisations i ON i.id = l.immobilisation_id LEFT JOIN utilisateurs u ON u.id = l.controle_par "
                + "WHERE l.inventaire_physique_id = ? AND l.deleted_at IS NULL ORDER BY 1", inv.get(0).get("id"))) {
            boolean present = vrai(r.get("bien_present"));
            if (rapprochement) {
                BigDecimal vc = r.get("valeur_comptable_nette") != null ? bd(r.get("valeur_comptable_nette")) : bd(r.get("valeur_acquisition"));
                BigDecimal vi = present ? vc : BigDecimal.ZERO;
                out.add(Arrays.asList(r.get("code"), r.get("designation"), vc, vi, vi.subtract(vc), present ? "Conforme" : "Bien absent — à régulariser",
                        joindre(r.get("ecart_constate"), r.get("observation"))));
            } else {
                out.add(Arrays.asList(r.get("code"), r.get("designation"), r.get("lieu_constate") != null ? r.get("lieu_constate") : r.get("lieu_theorique"), 1, present ? 1 : 0,
                        present ? 0 : -1, humain(r.get("etat_constate")), joindre(r.get("ecart_constate"), r.get("observation")), vide(r.get("compteur"))));
            }
        }
        return out;
    }

    private static final String E = "'ENTREE','RETOUR','AJUSTEMENT_PLUS'";
    private static final String S = "'SORTIE','AJUSTEMENT_MOINS'";

    private List<List<Object>> pat09(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT a.id, a.code, a.designation, u.libelle AS unite, COALESCE(a.stock_minimum, (SELECT MAX(s.quantite_minimale) FROM seuils_stock s "
                + "WHERE s.article_id = a.id AND s.deleted_at IS NULL), 0) AS seuil, a.prix_achat_reference, "
                + "SUM(CASE WHEN m.date_mouvement < ? AND m.type_mouvement IN (" + E + ") THEN l.quantite WHEN m.date_mouvement < ? AND m.type_mouvement IN (" + S
                + ") THEN -l.quantite ELSE 0 END) AS initial, "
                + "SUM(CASE WHEN m.date_mouvement BETWEEN ? AND ? AND m.type_mouvement IN (" + E + ") THEN l.quantite ELSE 0 END) AS entrees, "
                + "SUM(CASE WHEN m.date_mouvement BETWEEN ? AND ? AND m.type_mouvement IN (" + S + ") THEN l.quantite ELSE 0 END) AS sorties, "
                + "AVG(CASE WHEN m.type_mouvement IN (" + E + ") THEN l.cout_unitaire END) AS cump "
                + "FROM articles a LEFT JOIN unites_mesure u ON u.id = a.unite_mesure_id "
                + "LEFT JOIN mouvements_stock_lignes l ON l.article_id = a.id AND l.deleted_at IS NULL "
                + "LEFT JOIN mouvements_stock m ON m.id = l.mouvement_stock_id AND m.statut = 'VALIDE' AND m.deleted_at IS NULL AND m.date_mouvement <= ? "
                + "WHERE (a.entite_id = ? OR a.entite_id IS NULL) AND a.deleted_at IS NULL AND COALESCE(a.est_stockable, TRUE) = TRUE "
                + "GROUP BY a.id, a.code, a.designation, u.libelle, a.stock_minimum, a.prix_achat_reference ORDER BY a.code",
                c.debut(), c.debut(), c.debut(), c.fin(), c.debut(), c.fin(), c.fin(), c.entiteId())) {
            BigDecimal ini = bd(r.get("initial"));
            BigDecimal ent = bd(r.get("entrees"));
            BigDecimal sor = bd(r.get("sorties"));
            BigDecimal fin = ini.add(ent).subtract(sor);
            BigDecimal pu = r.get("cump") != null ? bd(r.get("cump")).setScale(2, RoundingMode.HALF_UP) : bd(r.get("prix_achat_reference"));
            BigDecimal seuil = bd(r.get("seuil"));
            out.add(Arrays.asList(r.get("code") + " — " + r.get("designation"), r.get("unite"), ini, ent, sor, fin, seuil, pu, fin.multiply(pu),
                    fin.signum() <= 0 ? "Rupture" : fin.compareTo(seuil) <= 0 ? "Réapprovisionner" : "Normal"));
        }
        return out;
    }

    private List<List<Object>> pat10(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT COALESCE(a.reference_document, CONCAT('AFF-', a.id)) AS fiche, a.date_affectation, a.date_fin_affectation, "
                + "COALESCE(i.numero_inventaire, i.code_immobilisation) AS code, i.designation, " + nomUser("ua") + " AS remettant, "
                + "COALESCE(" + nomUserOuNull("ub") + ", s.nom) AS benef, a.etat_initial, a.etat_final FROM affectations_immobilisations a "
                + "JOIN immobilisations i ON i.id = a.immobilisation_id LEFT JOIN utilisateurs ua ON ua.id = a.affecte_par LEFT JOIN utilisateurs ub ON ub.id = a.utilisateur_id "
                + "LEFT JOIN services s ON s.id = a.service_id WHERE a.entite_id = ? AND a.deleted_at IS NULL AND (a.date_affectation BETWEEN ? AND ? "
                + "OR a.date_fin_affectation BETWEEN ? AND ?) ORDER BY a.date_affectation, a.id", c.entiteId(), c.debut(), c.fin(), c.debut(), c.fin())) {
            LocalDate fin = date(r.get("date_fin_affectation"));
            boolean reprise = fin != null && !fin.isBefore(c.debut()) && !fin.isAfter(c.fin());
            out.add(Arrays.asList(r.get("fiche"), reprise ? fin : date(r.get("date_affectation")), r.get("code"), r.get("designation"), vide(r.get("remettant")),
                    r.get("benef"), reprise ? "Reprise" : "Remise", humain(reprise ? r.get("etat_final") : r.get("etat_initial")), null));
        }
        return out;
    }

    // ------------------------------------------------------------------ Paie et personnel

    private static final String EMPLOYES = "SELECT e.id, e.matricule, e.nom, e.prenom, COALESCE(e.nom_complet, TRIM(CONCAT(COALESCE(e.nom,''), ' ', COALESCE(e.prenom,'')))) AS nom_complet, "
            + "fp.libelle AS fonction, cp.libelle AS categorie, "
            + "(SELECT s.nom FROM affectations_personnel a JOIN services s ON s.id = a.service_id WHERE a.employe_id = e.id AND a.deleted_at IS NULL "
            + " ORDER BY a.date_debut DESC LIMIT 1) AS service, "
            + "(SELECT tc.libelle FROM contrats_travail ct JOIN types_contrats tc ON tc.id = ct.type_contrat_id WHERE ct.employe_id = e.id AND ct.deleted_at IS NULL "
            + " ORDER BY ct.date_debut DESC LIMIT 1) AS contrat, "
            + "COALESCE((SELECT h.nouveau_salaire_base FROM historique_remunerations h WHERE h.employe_id = e.id AND h.deleted_at IS NULL ORDER BY h.date_effet DESC, h.id DESC LIMIT 1), "
            + " (SELECT b.salaire_base FROM bulletins_paie b WHERE b.employe_id = e.id AND b.deleted_at IS NULL ORDER BY b.id DESC LIMIT 1)) AS salaire, "
            + "COALESCE(e.date_recrutement, e.date_prise_service) AS embauche, t.numero_identification "
            + "FROM employes e LEFT JOIN fonctions_personnel fp ON fp.id = e.fonction_personnel_id LEFT JOIN categories_personnel cp ON cp.id = e.categorie_personnel_id "
            + "LEFT JOIN tiers t ON t.id = e.tiers_id WHERE e.entite_id = ? AND e.deleted_at IS NULL ";

    private List<List<Object>> pai01(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q(EMPLOYES + "ORDER BY e.matricule", c.entiteId())) {
            out.add(Arrays.asList(r.get("matricule"), r.get("nom"), r.get("prenom"), r.get("fonction"), r.get("service"), r.get("contrat"), date(r.get("embauche")),
                    r.get("salaire") == null ? null : bd(r.get("salaire")), null, null, r.get("numero_identification")));
        }
        return out;
    }

    private List<List<Object>> pai02(Contexte c, CanevasService.Parametres p, List<String> precisions) {
        Long periode = p.periodePaieId();
        if (periode == null) {
            periode = jdbc.queryForList("SELECT id FROM periodes_paie WHERE entite_id = ? AND deleted_at IS NULL AND date_debut <= ? ORDER BY date_debut DESC LIMIT 1",
                    Long.class, c.entiteId(), c.fin()).stream().findFirst().orElse(null);
        }
        List<List<Object>> out = new ArrayList<>();
        if (periode == null) {
            precisions.add("Aucune période de paie");
            return out;
        }
        precisions.add("Période de paie : " + lib("SELECT COALESCE(libelle, code) FROM periodes_paie WHERE id = ?", periode));
        for (Map<String, Object> r : q("SELECT e.matricule, COALESCE(e.nom_complet, TRIM(CONCAT(COALESCE(e.nom,''), ' ', COALESCE(e.prenom,'')))) AS nom, b.salaire_base, "
                + "COALESCE(b.total_primes,0) + COALESCE(b.total_indemnites,0) + COALESCE(b.total_avantages,0) AS primes, b.salaire_brut, b.total_cotisations_salariales, "
                + "b.total_impots, b.total_autres_retenues, b.total_retenues, b.salaire_net FROM bulletins_paie b JOIN employes e ON e.id = b.employe_id "
                + "WHERE b.periode_paie_id = ? AND b.deleted_at IS NULL ORDER BY e.matricule", periode)) {
            out.add(Arrays.asList(r.get("matricule"), r.get("nom"), bd(r.get("salaire_base")), bd(r.get("primes")), bd(r.get("salaire_brut")),
                    bd(r.get("total_cotisations_salariales")), bd(r.get("total_impots")), bd(r.get("total_autres_retenues")), bd(r.get("total_retenues")),
                    bd(r.get("salaire_net"))));
        }
        return out;
    }

    private List<List<Object>> pai03(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT e.matricule, COALESCE(e.nom_complet, TRIM(CONCAT(COALESCE(e.nom,''), ' ', COALESCE(e.prenom,'')))) AS nom, "
                + "d.type_conge AS type, d.date_debut, d.date_fin, d.nombre_jours AS jours, cg.jours_restants AS solde, d.statut, " + nomUser("u") + " AS visa "
                + "FROM demandes_conges d JOIN employes e ON e.id = d.employe_id LEFT JOIN conges cg ON cg.id = d.conge_id LEFT JOIN utilisateurs u ON u.id = d.approuve_par "
                + "WHERE d.entite_id = ? AND d.deleted_at IS NULL AND d.date_debut BETWEEN ? AND ? "
                + "UNION ALL SELECT e.matricule, COALESCE(e.nom_complet, TRIM(CONCAT(COALESCE(e.nom,''), ' ', COALESCE(e.prenom,'')))), ta.libelle, ab.date_debut, ab.date_fin, "
                + "ab.duree_jours, NULL, ab.statut, " + nomUser("u2") + " FROM absences ab JOIN employes e ON e.id = ab.employe_id "
                + "LEFT JOIN types_absences ta ON ta.id = ab.type_absence_id LEFT JOIN utilisateurs u2 ON u2.id = ab.valide_par "
                + "WHERE ab.entite_id = ? AND ab.deleted_at IS NULL AND ab.date_debut BETWEEN ? AND ? ORDER BY 4",
                c.entiteId(), c.debut(), c.fin(), c.entiteId(), c.debut(), c.fin())) {
            BigDecimal j = bd(r.get("jours"));
            BigDecimal solde = r.get("solde") == null ? null : bd(r.get("solde"));
            boolean approuve = String.valueOf(r.get("statut")).toUpperCase().startsWith("APPROUV") || String.valueOf(r.get("statut")).toUpperCase().startsWith("VALID");
            out.add(Arrays.asList(r.get("matricule"), r.get("nom"), humain(r.get("type")), date(r.get("date_debut")), date(r.get("date_fin")), j,
                    solde == null ? null : (approuve ? solde.add(j) : solde), solde, humain(r.get("statut")), vide(r.get("visa"))));
        }
        return out;
    }

    // ------------------------------------------------------------------ Reporting

    private List<List<Object>> rep01(Contexte c) {
        Long eb = exerciceBudgetaire(c);
        List<List<Object>> out = new ArrayList<>();
        BigDecimal[] b = somme("SELECT COALESCE(SUM(COALESCE(NULLIF(lb.montant_revise,0), lb.montant_initial, 0)),0), COALESCE(SUM(lb.montant_engage),0), "
                + "COALESCE(SUM(lb.montant_liquide),0), COALESCE(SUM(lb.montant_paye),0) FROM lignes_budgetaires lb JOIN budgets bu ON bu.id = lb.budget_id "
                + "WHERE bu.entite_id = ? AND bu.exercice_budgetaire_id = ? AND lb.deleted_at IS NULL AND bu.deleted_at IS NULL", c.entiteId(), eb);
        out.add(indicateur("Exécution budgétaire (liquidations / budget)", b[0], b[2]));
        out.add(indicateur("Engagements budgétaires (engagé / budget)", b[0], b[1]));
        out.add(indicateur("Paiements (payé / liquidé)", b[2], b[3]));
        BigDecimal produits = solde(c, "7").negate();
        BigDecimal charges = solde(c, "6");
        out.add(indicateur("Couverture des charges par les produits (produits / charges)", charges, produits));
        BigDecimal[] fc = somme("SELECT COALESCE(SUM(montant_ttc),0), COALESCE(SUM(montant_encaisse),0) FROM factures_clients WHERE entite_id = ? AND deleted_at IS NULL "
                + "AND statut NOT IN ('ANNULEE','BROUILLON') AND date_facture BETWEEN ? AND ?", c.entiteId(), c.debut(), c.fin());
        out.add(indicateur("Recouvrement des créances clients (encaissé / facturé)", fc[0], fc[1]));
        BigDecimal[] ff = somme("SELECT COALESCE(SUM(montant_ttc),0), COALESCE(SUM(montant_paye),0) FROM factures_fournisseurs WHERE entite_id = ? AND deleted_at IS NULL "
                + "AND statut NOT IN ('ANNULEE','BROUILLON','REJETEE') AND date_facture BETWEEN ? AND ?", c.entiteId(), c.debut(), c.fin());
        out.add(indicateur("Règlement des fournisseurs (payé / facturé)", ff[0], ff[1]));
        BigDecimal[] av = somme("SELECT COALESCE(SUM(montant_accorde),0), COALESCE(SUM(COALESCE(montant_justifie,0) + COALESCE(montant_rembourse,0)),0) FROM avances "
                + "WHERE entite_id = ? AND deleted_at IS NULL AND date_avance BETWEEN ? AND ?", c.entiteId(), c.debut(), c.fin());
        out.add(indicateur("Justification des avances (justifié / avancé)", av[0], av[1]));
        BigDecimal[] rp = somme("SELECT COALESCE(SUM(valeur_prevue),0), COALESCE(SUM(valeur_realisee),0) FROM realisations_physiques WHERE entite_id = ? "
                + "AND deleted_at IS NULL AND exercice_budgetaire_id = ?", c.entiteId(), eb);
        out.add(indicateur("Réalisations physiques du PTBA (réalisé / prévu)", rp[0], rp[1]));
        BigDecimal treso = solde(c, "5");
        out.add(Arrays.asList("Trésorerie disponible (classe 5)", null, treso, null, null, treso.signum() >= 0 ? "Vert" : "Rouge"));
        return out;
    }

    private static List<Object> indicateur(String nom, BigDecimal prevu, BigDecimal realise) {
        BigDecimal taux = prevu.signum() == 0 ? null : realise.divide(prevu, 4, RoundingMode.HALF_UP);
        String feu = taux == null ? "—" : taux.compareTo(new BigDecimal("0.8")) >= 0 ? "Vert" : taux.compareTo(new BigDecimal("0.5")) >= 0 ? "Orange" : "Rouge";
        return Arrays.asList(nom, prevu, realise, realise.subtract(prevu), taux, feu);
    }

    private List<List<Object>> rep02(Contexte c, CanevasService.Parametres p, List<String> precisions) {
        if (p.bailleurId() != null) {
            precisions.add("Bailleur : " + lib("SELECT " + nomTiers("t") + " FROM tiers t WHERE t.id = ?", p.bailleurId()));
        }
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT lb.code, lb.libelle, COALESCE(NULLIF(lb.montant_revise,0), lb.montant_initial, 0) AS budget, "
                + "(SELECT COALESCE(SUM(l.montant_liquide),0) FROM liquidations_budgetaires l WHERE l.ligne_budgetaire_id = lb.id AND l.deleted_at IS NULL "
                + " AND l.statut NOT IN ('ANNULEE','REJETEE') AND l.date_liquidation < ?) AS anterieur, "
                + "(SELECT COALESCE(SUM(l.montant_liquide),0) FROM liquidations_budgetaires l WHERE l.ligne_budgetaire_id = lb.id AND l.deleted_at IS NULL "
                + " AND l.statut NOT IN ('ANNULEE','REJETEE') AND l.date_liquidation BETWEEN ? AND ?) AS periode "
                + "FROM lignes_budgetaires lb JOIN budgets b ON b.id = lb.budget_id WHERE b.entite_id = ? AND b.exercice_budgetaire_id = ? "
                + "AND lb.deleted_at IS NULL AND b.deleted_at IS NULL AND (? IS NULL OR b.bailleur_id = ?) ORDER BY lb.code",
                c.debut(), c.debut(), c.fin(), c.entiteId(), exerciceBudgetaire(c), p.bailleurId(), p.bailleurId())) {
            BigDecimal bud = bd(r.get("budget"));
            BigDecimal ant = bd(r.get("anterieur"));
            BigDecimal per = bd(r.get("periode"));
            BigDecimal cum = ant.add(per);
            BigDecimal taux = bud.signum() == 0 ? null : cum.divide(bud, 4, RoundingMode.HALF_UP);
            out.add(Arrays.asList(r.get("code") + " — " + r.get("libelle"), bud, ant, per, cum, bud.subtract(cum), taux,
                    taux != null && taux.compareTo(BigDecimal.ONE) > 0 ? "Dépassement à justifier" : null));
        }
        return out;
    }

    private List<List<Object>> rep03(Contexte c) {
        Long eb = exerciceBudgetaire(c);
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT a.code, a.libelle, a.resultat_attendu, "
                + "(SELECT COALESCE(SUM(rp.valeur_prevue),0) FROM realisations_physiques rp WHERE rp.activite_ptba_id = a.id AND rp.deleted_at IS NULL) AS prevu, "
                + "(SELECT COALESCE(SUM(rp.valeur_realisee),0) FROM realisations_physiques rp WHERE rp.activite_ptba_id = a.id AND rp.deleted_at IS NULL) AS realise, "
                + "(SELECT GROUP_CONCAT(rp.observations SEPARATOR ' ; ') FROM realisations_physiques rp WHERE rp.activite_ptba_id = a.id AND rp.deleted_at IS NULL) AS obs, "
                + "(SELECT COALESCE(SUM(COALESCE(NULLIF(lb.montant_revise,0), lb.montant_initial, 0)),0) FROM lignes_budgetaires lb JOIN budgets b ON b.id = lb.budget_id "
                + " WHERE lb.activite_ptba_id = a.id AND lb.deleted_at IS NULL AND b.exercice_budgetaire_id = ?) AS cout_prevu, "
                + "(SELECT COALESCE(SUM(lb.montant_liquide),0) FROM lignes_budgetaires lb JOIN budgets b ON b.id = lb.budget_id WHERE lb.activite_ptba_id = a.id "
                + " AND lb.deleted_at IS NULL AND b.exercice_budgetaire_id = ?) AS cout_reel "
                + "FROM activites_ptba a WHERE a.entite_id = ? AND a.deleted_at IS NULL ORDER BY a.code", eb, eb, c.entiteId())) {
            BigDecimal pv = bd(r.get("prevu"));
            BigDecimal re = bd(r.get("realise"));
            BigDecimal cp = bd(r.get("cout_prevu"));
            BigDecimal cr = bd(r.get("cout_reel"));
            out.add(Arrays.asList(r.get("code") + " — " + r.get("libelle"), r.get("resultat_attendu"), pv.signum() == 0 && re.signum() == 0 ? null : re,
                    pv.signum() == 0 ? null : re.divide(pv, 4, RoundingMode.HALF_UP), cp, cr, cp.subtract(cr), null, r.get("obs")));
        }
        return out;
    }

    // ------------------------------------------------------------------ Production

    private List<List<Object>> pro01(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT o.numero_ordre, o.date_ordre, COALESCE(av.designation, ap.libelle) AS produit, o.quantite_prevue, u.libelle AS unite, "
                + "COALESCE(o.date_debut_reelle, o.date_debut_prevue) AS debut, o.date_fin_prevue, " + nomUser("r") + " AS resp, o.statut "
                + "FROM ordres_production o LEFT JOIN articles_vendus av ON av.id = o.article_vendu_id LEFT JOIN activites_production ap ON ap.id = o.activite_production_id "
                + "LEFT JOIN unites_mesure u ON u.id = o.unite_mesure_id LEFT JOIN utilisateurs r ON r.id = o.responsable_id "
                + "WHERE o.entite_id = ? AND o.deleted_at IS NULL AND o.date_ordre BETWEEN ? AND ? ORDER BY o.date_ordre, o.id", c.entiteId(), c.debut(), c.fin())) {
            out.add(Arrays.asList(r.get("numero_ordre"), date(r.get("date_ordre")), r.get("produit"), bd(r.get("quantite_prevue")), r.get("unite"), date(r.get("debut")),
                    date(r.get("date_fin_prevue")), vide(r.get("resp")), humain(r.get("statut"))));
        }
        return out;
    }

    private List<List<Object>> pro02(Contexte c, CanevasService.Parametres p, List<String> precisions, Map<String, Object> cellules) {
        Long of = p.ordreProductionId();
        if (of == null) {
            of = jdbc.queryForList("SELECT id FROM ordres_production WHERE entite_id = ? AND deleted_at IS NULL ORDER BY date_ordre DESC, id DESC LIMIT 1",
                    Long.class, c.entiteId()).stream().findFirst().orElse(null);
        }
        List<List<Object>> out = new ArrayList<>();
        if (of == null) {
            precisions.add("Aucun ordre de fabrication");
            return out;
        }
        precisions.add("Ordre de fabrication : " + lib("SELECT CONCAT(o.numero_ordre, ' — ', COALESCE(av.designation, ap.libelle, ''), ' — ', COALESCE(o.quantite_prevue,0)) "
                + "FROM ordres_production o LEFT JOIN articles_vendus av ON av.id = o.article_vendu_id LEFT JOIN activites_production ap ON ap.id = o.activite_production_id "
                + "WHERE o.id = ?", of));
        cellules.put("C5", bd(jdbc.queryForObject("SELECT COALESCE(quantite_prevue, quantite_produite, 0) FROM ordres_production WHERE id = ?", BigDecimal.class, of)));
        for (Map<String, Object> r : q("SELECT a.designation, u.libelle AS unite, cp.quantite_prevue, cp.quantite_consommee, cp.cout_unitaire, cp.cout_total "
                + "FROM consommations_production cp JOIN articles a ON a.id = cp.article_id LEFT JOIN unites_mesure u ON u.id = cp.unite_mesure_id "
                + "WHERE cp.ordre_production_id = ? AND cp.deleted_at IS NULL ORDER BY a.designation", of)) {
            BigDecimal qte = r.get("quantite_prevue") != null ? bd(r.get("quantite_prevue")) : bd(r.get("quantite_consommee"));
            BigDecimal pu = bd(r.get("cout_unitaire"));
            out.add(Arrays.asList(r.get("designation"), r.get("unite"), qte, pu, qte.multiply(pu)));
        }
        return out;
    }

    private List<List<Object>> pro03(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT COALESCE(o.date_debut_reelle, o.date_ordre) AS d, COALESCE(av.designation, ap.libelle) AS produit, o.quantite_prevue, "
                + "o.quantite_produite, " + nomUser("r") + " AS equipe, o.observation FROM ordres_production o LEFT JOIN articles_vendus av ON av.id = o.article_vendu_id "
                + "LEFT JOIN activites_production ap ON ap.id = o.activite_production_id LEFT JOIN utilisateurs r ON r.id = o.responsable_id "
                + "WHERE o.entite_id = ? AND o.deleted_at IS NULL AND COALESCE(o.date_debut_reelle, o.date_ordre) BETWEEN ? AND ? ORDER BY 1", c.entiteId(), c.debut(), c.fin())) {
            BigDecimal pv = bd(r.get("quantite_prevue"));
            BigDecimal pr = bd(r.get("quantite_produite"));
            BigDecimal pertes = pv.subtract(pr).max(BigDecimal.ZERO);
            out.add(Arrays.asList(date(r.get("d")), r.get("produit"), pv, pr, pertes, pv.signum() == 0 ? null : pr.divide(pv, 4, RoundingMode.HALF_UP),
                    pv.signum() == 0 ? null : pertes.divide(pv, 4, RoundingMode.HALF_UP), vide(r.get("equipe")), r.get("observation")));
        }
        return out;
    }

    // ------------------------------------------------------------------ Ventes

    private List<List<Object>> ven01(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT f.numero_facture, f.date_facture, " + nomTiers("t") + " AS client, l.designation, l.quantite, l.prix_unitaire, l.taux_taxe, "
                + "l.montant_ht, l.montant_taxe, l.montant_ttc FROM factures_clients_lignes l JOIN factures_clients f ON f.id = l.facture_client_id "
                + "LEFT JOIN tiers t ON t.id = f.client_id WHERE f.entite_id = ? AND f.deleted_at IS NULL AND l.deleted_at IS NULL AND f.date_facture BETWEEN ? AND ? "
                + "ORDER BY f.date_facture, f.id, l.id", c.entiteId(), c.debut(), c.fin())) {
            BigDecimal pu = bd(r.get("prix_unitaire"));
            BigDecimal t = taux(r.get("taux_taxe"));
            out.add(Arrays.asList(r.get("numero_facture"), date(r.get("date_facture")), r.get("client"), r.get("designation"), bd(r.get("quantite")), pu, t,
                    t == null ? pu : pu.multiply(BigDecimal.ONE.add(t)).setScale(2, RoundingMode.HALF_UP), bd(r.get("montant_ht")), bd(r.get("montant_taxe")),
                    bd(r.get("montant_ttc"))));
        }
        return out;
    }

    private List<List<Object>> ven02(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT cc.numero_commande, cc.date_commande, " + nomTiers("t") + " AS client, l.designation, l.quantite, l.quantite_livree "
                + "FROM commandes_clients_lignes l JOIN commandes_clients cc ON cc.id = l.commande_client_id LEFT JOIN tiers t ON t.id = cc.client_id "
                + "WHERE cc.entite_id = ? AND cc.deleted_at IS NULL AND l.deleted_at IS NULL AND cc.date_commande BETWEEN ? AND ? ORDER BY cc.date_commande, cc.id, l.id",
                c.entiteId(), c.debut(), c.fin())) {
            BigDecimal q = bd(r.get("quantite"));
            BigDecimal liv = bd(r.get("quantite_livree"));
            out.add(Arrays.asList(r.get("numero_commande"), date(r.get("date_commande")), r.get("client"), r.get("designation"), q, liv, q.subtract(liv), null));
        }
        return out;
    }

    private List<List<Object>> ven03(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT f.date_facture, f.numero_facture, " + nomTiers("t") + " AS client, f.montant_ttc, f.montant_encaisse, f.date_echeance, f.statut "
                + "FROM factures_clients f LEFT JOIN tiers t ON t.id = f.client_id WHERE f.entite_id = ? AND f.deleted_at IS NULL AND f.date_facture BETWEEN ? AND ? "
                + "ORDER BY f.date_facture, f.id", c.entiteId(), c.debut(), c.fin())) {
            BigDecimal ttc = bd(r.get("montant_ttc"));
            BigDecimal enc = bd(r.get("montant_encaisse"));
            LocalDate ech = date(r.get("date_echeance"));
            String st = enc.compareTo(ttc) >= 0 ? "Soldée" : ech != null && LocalDate.now().isAfter(ech) ? "Échue" : enc.signum() > 0 ? "Partiellement encaissée" : "En cours";
            out.add(Arrays.asList(date(r.get("date_facture")), r.get("numero_facture"), r.get("client"), ttc, enc, ttc.subtract(enc), ech, st));
        }
        return out;
    }

    // ------------------------------------------------------------------ Stocks

    private List<List<Object>> sto01(Contexte c, CanevasService.Parametres p, List<String> precisions) {
        if (p.articleId() == null) {
            throw new bi.cefore.rusi.shared.exception.BusinessException("CANEVAS", "Choisissez l'article.");
        }
        precisions.add("Article : " + lib("SELECT CONCAT(code, ' — ', designation) FROM articles WHERE id = ?", p.articleId()));
        BigDecimal stock = bd(jdbc.queryForObject("SELECT COALESCE(SUM(CASE WHEN m.type_mouvement IN (" + E + ") THEN l.quantite WHEN m.type_mouvement IN (" + S
                + ") THEN -l.quantite ELSE 0 END),0) FROM mouvements_stock_lignes l JOIN mouvements_stock m ON m.id = l.mouvement_stock_id WHERE l.article_id = ? "
                + "AND m.statut = 'VALIDE' AND m.deleted_at IS NULL AND l.deleted_at IS NULL AND m.date_mouvement < ?", BigDecimal.class, p.articleId(), c.debut()));
        BigDecimal pu = bd(jdbc.queryForObject("SELECT COALESCE(prix_achat_reference,0) FROM articles WHERE id = ?", BigDecimal.class, p.articleId()));
        List<List<Object>> out = new ArrayList<>();
        out.add(Arrays.asList(c.debut(), "Stock au " + fr(c.debut()), stock.signum() > 0 ? stock : BigDecimal.ZERO, stock.signum() < 0 ? stock.negate() : BigDecimal.ZERO,
                stock, pu, stock.multiply(pu)));
        for (Map<String, Object> r : q("SELECT m.date_mouvement, m.numero_mouvement, COALESCE(m.motif, m.reference_document) AS motif, m.type_mouvement, l.quantite, l.cout_unitaire "
                + "FROM mouvements_stock_lignes l JOIN mouvements_stock m ON m.id = l.mouvement_stock_id WHERE l.article_id = ? AND m.statut = 'VALIDE' "
                + "AND m.deleted_at IS NULL AND l.deleted_at IS NULL AND m.type_mouvement IN (" + E + "," + S + ") AND m.date_mouvement BETWEEN ? AND ? "
                + "ORDER BY m.date_mouvement, m.id", p.articleId(), c.debut(), c.fin())) {
            boolean entree = E.contains("'" + r.get("type_mouvement") + "'");
            BigDecimal qte = bd(r.get("quantite"));
            stock = entree ? stock.add(qte) : stock.subtract(qte);
            if (entree && r.get("cout_unitaire") != null && bd(r.get("cout_unitaire")).signum() > 0) {
                pu = bd(r.get("cout_unitaire"));
            }
            out.add(Arrays.asList(date(r.get("date_mouvement")), joindre(r.get("numero_mouvement"), r.get("motif")), entree ? qte : BigDecimal.ZERO,
                    entree ? BigDecimal.ZERO : qte, stock, pu, stock.multiply(pu)));
        }
        return out;
    }

    private List<List<Object>> sto02(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT m.numero_mouvement, m.date_mouvement, m.type_mouvement, CONCAT(a.code, ' — ', a.designation) AS article, l.quantite, "
                + "l.cout_unitaire, l.montant_total, COALESCE(" + nomTiersOuNull("f") + ", " + nomTiersOuNull("t") + ", (SELECT s.nom FROM requisitions_stock r JOIN services s "
                + " ON s.id = r.service_id WHERE r.numero_requisition = m.reference_document LIMIT 1), m.motif) AS partenaire "
                + "FROM mouvements_stock_lignes l JOIN mouvements_stock m ON m.id = l.mouvement_stock_id JOIN articles a ON a.id = l.article_id "
                + "LEFT JOIN tiers f ON f.id = m.fournisseur_id LEFT JOIN tiers t ON t.id = m.tiers_id WHERE m.entite_id = ? AND m.deleted_at IS NULL "
                + "AND l.deleted_at IS NULL AND m.date_mouvement BETWEEN ? AND ? ORDER BY m.date_mouvement, m.id", c.entiteId(), c.debut(), c.fin())) {
            BigDecimal q = bd(r.get("quantite"));
            BigDecimal pu = bd(r.get("cout_unitaire"));
            out.add(Arrays.asList(r.get("numero_mouvement"), date(r.get("date_mouvement")), humain(r.get("type_mouvement")), r.get("article"), q, pu,
                    r.get("montant_total") != null ? bd(r.get("montant_total")) : q.multiply(pu), r.get("partenaire")));
        }
        return out;
    }

    private List<List<Object>> sto03(Contexte c, List<String> precisions) {
        List<Map<String, Object>> inv = q("SELECT id, numero_inventaire, date_reference_stock FROM inventaires_stock WHERE entite_id = ? AND deleted_at IS NULL "
                + "AND COALESCE(date_reference_stock, date_debut) <= ? ORDER BY COALESCE(date_reference_stock, date_debut) DESC, id DESC LIMIT 1", c.entiteId(), c.fin());
        List<List<Object>> out = new ArrayList<>();
        if (inv.isEmpty()) {
            precisions.add("Aucun inventaire de stock à cette date");
            return out;
        }
        precisions.add("Inventaire " + inv.get(0).get("numero_inventaire") + " du " + fr(date(inv.get(0).get("date_reference_stock"))));
        for (Map<String, Object> r : q("SELECT CONCAT(a.code, ' — ', a.designation) AS article, l.quantite_theorique, l.quantite_physique, l.cout_unitaire, l.observation "
                + "FROM inventaires_stock_lignes l JOIN articles a ON a.id = l.article_id WHERE l.inventaire_stock_id = ? AND l.deleted_at IS NULL ORDER BY a.code",
                inv.get(0).get("id"))) {
            BigDecimal th = bd(r.get("quantite_theorique"));
            BigDecimal ph = bd(r.get("quantite_physique"));
            BigDecimal pu = bd(r.get("cout_unitaire"));
            out.add(Arrays.asList(r.get("article"), th, ph, ph.subtract(th), pu, ph.subtract(th).multiply(pu), r.get("observation")));
        }
        return out;
    }

    // ------------------------------------------------------------------ Présences

    private List<List<Object>> prs01(Contexte c, List<String> precisions) {
        LocalDate debut = c.debut().withDayOfMonth(1);
        LocalDate fin = debut.plusMonths(1).minusDays(1);
        precisions.add("Mois : " + debut.getMonth().getDisplayName(java.time.format.TextStyle.FULL, java.util.Locale.FRENCH) + " " + debut.getYear()
                + " (date « Du » du filtre)");
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> e : q(EMPLOYES + "AND e.statut NOT IN ('SORTI','INACTIF') ORDER BY e.matricule", c.entiteId())) {
            String[] j = new String[31];
            for (Map<String, Object> p : q("SELECT date_presence AS d, statut FROM presences WHERE employe_id = ? AND deleted_at IS NULL AND date_presence BETWEEN ? AND ?",
                    e.get("id"), debut, fin)) {
                String st = s(p.get("statut"));
                j[date(p.get("d")).getDayOfMonth() - 1] = switch (st) {
                    case "ABSENT" -> "A";
                    case "RETARD" -> "R";
                    case "AUTORISE" -> "M";
                    default -> "P";
                };
            }
            for (Map<String, Object> a : q("SELECT date_debut, date_fin FROM demandes_conges WHERE employe_id = ? AND deleted_at IS NULL AND statut IN ('APPROUVEE','VALIDEE','APPROUVE') "
                    + "AND date_debut <= ? AND date_fin >= ?", e.get("id"), fin, debut)) {
                for (LocalDate d = max(date(a.get("date_debut")), debut); !d.isAfter(min(date(a.get("date_fin")), fin)); d = d.plusDays(1)) {
                    j[d.getDayOfMonth() - 1] = "C";
                }
            }
            List<Object> l = new ArrayList<>(List.of(s(e.get("matricule")), s(e.get("nom_complet"))));
            int pr = 0;
            int ab = 0;
            int re = 0;
            int cm = 0;
            for (int i = 0; i < 31; i++) {
                l.add(i < fin.getDayOfMonth() ? j[i] : null);
                if (j[i] == null) {
                    continue;
                }
                switch (j[i]) {
                    case "P" -> pr++;
                    case "A" -> ab++;
                    case "R" -> { re++; pr++; }
                    default -> cm++;
                }
            }
            l.add(pr);
            l.add(ab);
            l.add(re);
            l.add(cm);
            out.add(l);
        }
        return out;
    }

    private List<List<Object>> prs02(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT p.date_presence, e.matricule, COALESCE(e.nom_complet, TRIM(CONCAT(COALESCE(e.nom,''), ' ', COALESCE(e.prenom,'')))) AS nom, "
                + "p.heure_arrivee, p.heure_depart, p.heures_effectuees FROM presences p JOIN employes e ON e.id = p.employe_id WHERE p.entite_id = ? AND p.deleted_at IS NULL "
                + "AND p.date_presence BETWEEN ? AND ? AND p.statut = 'PARTIEL' ORDER BY p.date_presence, e.matricule", c.entiteId(), c.debut(), c.fin())) {
            out.add(Arrays.asList(date(r.get("date_presence")), r.get("matricule"), r.get("nom"), heure(r.get("heure_arrivee")), heure(r.get("heure_depart")),
                    bd(r.get("heures_effectuees")), null, null));
        }
        return out;
    }

    private List<List<Object>> prs04(Contexte c, List<String> precisions) {
        precisions.add("Période du " + fr(c.debut()) + " au " + fr(c.fin()));
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> e : q(EMPLOYES + "AND e.statut NOT IN ('SORTI','INACTIF') ORDER BY e.matricule", c.entiteId())) {
            Map<String, Object> p = q("SELECT COUNT(*) AS jours, COALESCE(SUM(heures_effectuees),0) AS heures, SUM(statut = 'ABSENT') AS absences, SUM(statut = 'RETARD') AS retards, "
                    + "SUM(statut IN ('PRESENT','RETARD','PARTIEL')) AS presents FROM presences WHERE employe_id = ? AND deleted_at IS NULL AND date_presence BETWEEN ? AND ?",
                    e.get("id"), c.debut(), c.fin()).get(0);
            long justif = n("SELECT COALESCE(SUM(duree_jours),0) FROM absences WHERE employe_id = ? AND deleted_at IS NULL AND date_debut BETWEEN ? AND ? "
                    + "AND (justificatif IS NOT NULL OR statut IN ('VALIDEE','APPROUVEE','JUSTIFIEE'))", e.get("id"), c.debut(), c.fin());
            long absences = ((Number) nz(p.get("absences"))).longValue();
            long jours = ((Number) nz(p.get("jours"))).longValue();
            long presents = ((Number) nz(p.get("presents"))).longValue();
            out.add(Arrays.asList(e.get("matricule"), e.get("nom_complet"), e.get("categorie"), bd(p.get("heures")), justif, Math.max(0, absences - justif),
                    ((Number) nz(p.get("retards"))).longValue(), jours == 0 ? null : BigDecimal.valueOf(presents).divide(BigDecimal.valueOf(jours), 4, RoundingMode.HALF_UP),
                    jours == 0 ? "Aucune présence saisie" : null));
        }
        return out;
    }

    // ------------------------------------------------------------------ Suivi, évaluation, procédures

    private List<List<Object>> sui01(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT pr.libelle AS projet, a.libelle, " + nomUser("u") + " AS resp, COALESCE(a.date_debut_reelle, a.date_debut_prevue) AS debut, "
                + "a.date_fin_prevue, a.date_fin_reelle, a.cible, a.realisation, a.statut, a.resultat_attendu FROM activites_projet a JOIN projets pr ON pr.id = a.projet_id "
                + "LEFT JOIN utilisateurs u ON u.id = a.responsable_id WHERE a.entite_id = ? AND a.deleted_at IS NULL ORDER BY pr.libelle, a.date_debut_prevue", c.entiteId())) {
            BigDecimal cible = bd(r.get("cible"));
            BigDecimal real = bd(r.get("realisation"));
            out.add(Arrays.asList(r.get("projet"), r.get("libelle"), vide(r.get("resp")), date(r.get("debut")), date(r.get("date_fin_prevue")), date(r.get("date_fin_reelle")),
                    cible.signum() == 0 ? null : real.divide(cible, 4, RoundingMode.HALF_UP), humain(r.get("statut")), r.get("resultat_attendu")));
        }
        return out;
    }

    private List<List<Object>> eva01(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT COALESCE(e.nom_complet, TRIM(CONCAT(COALESCE(e.nom,''), ' ', COALESCE(e.prenom,'')))) AS agent, v.note_globale, v.objectifs_atteints, "
                + "v.points_forts, v.points_amelioration, v.recommandations FROM evaluations_personnel v JOIN employes e ON e.id = v.employe_id WHERE v.entite_id = ? "
                + "AND v.deleted_at IS NULL AND COALESCE(v.date_evaluation, v.periode_fin) BETWEEN ? AND ? ORDER BY agent", c.entiteId(), c.debut(), c.fin())) {
            BigDecimal note = bd(r.get("note_globale"));
            BigDecimal max = note.compareTo(BigDecimal.valueOf(20)) <= 0 ? BigDecimal.valueOf(20) : CENT;
            BigDecimal pc = note.divide(max, 4, RoundingMode.HALF_UP);
            String app = pc.compareTo(new BigDecimal("0.9")) >= 0 ? "Excellent" : pc.compareTo(new BigDecimal("0.75")) >= 0 ? "Très bien"
                    : pc.compareTo(new BigDecimal("0.6")) >= 0 ? "Bien" : pc.compareTo(new BigDecimal("0.5")) >= 0 ? "Passable" : "Insuffisant";
            out.add(Arrays.asList(r.get("agent"), "Note globale" + (r.get("objectifs_atteints") != null ? " — objectifs : " + r.get("objectifs_atteints") : ""), max, note, pc, app,
                    joindre(r.get("points_forts"), joindre(r.get("points_amelioration"), r.get("recommandations")))));
        }
        return out;
    }

    private List<List<Object>> prc01() {
        String[][] etapes = {
            {"Expression du besoin (demande d'achat)", "Service demandeur", "Demande d'achat signée (ACH-01)", "1", "Achats › Demandes d'achat", "Visa du chef de service"},
            {"Consultation et comparaison des proformas", "Acheteur", "Proformas, tableau comparatif (ACH-02)", "5", "Achats › Consultations / offres", "Moins-disant retenu"},
            {"Engagement budgétaire", "Responsable budget", "Fiche d'engagement (BUD-04)", "1", "Budget › Engagements", "Crédit disponible"},
            {"Bon de commande", "Acheteur", "Bon de commande (ACH-03)", "1", "Achats › Commandes", "Signature de l'ordonnateur"},
            {"Réception des biens ou services", "Magasinier / réceptionnaire", "PV de réception (ACH-04)", "1", "Achats › Réceptions", "Conformité à la commande"},
            {"Contrôle de la facture et liquidation", "Comptable", "Facture fournisseur (ACH-05)", "2", "Achats › Factures / Budget › Liquidations", "Service fait, TVA, retenues"},
            {"Ordonnancement et ordre de paiement", "Ordonnateur", "Ordre de paiement (ACH-08)", "1", "Budget › Ordonnancements", "Signature de l'ordonnateur"},
            {"Paiement", "Trésorier", "Chèque / virement, fiche de retrait (TRE-05)", "2", "Trésorerie › Ordres de paiement", "Concordance bénéficiaire et montant"},
            {"Comptabilisation et lettrage", "Comptable", "Pièce comptable (CPT-03)", "1", "Comptabilité › Saisie, Lettrage", "Pièce équilibrée, lettrage 401"},
            {"Archivage", "Secrétariat", "Registre des pièces (PRC-03)", "1", "GED › Documents", "Pièces complètes"}};
        List<List<Object>> out = new ArrayList<>();
        for (int i = 0; i < etapes.length; i++) {
            List<Object> l = new ArrayList<>();
            l.add(i + 1);
            l.addAll(Arrays.asList(etapes[i]));
            l.set(4, Integer.valueOf(etapes[i][3]));
            out.add(l);
        }
        return out;
    }

    private List<List<Object>> prc02(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT d.numero_document, d.date_document, d.date_reception, cd.libelle AS categorie, d.code_document, d.titre, d.description, d.statut "
                + "FROM documents d JOIN categories_documents cd ON cd.id = d.categorie_document_id WHERE d.entite_id = ? AND d.deleted_at IS NULL "
                + "AND (UPPER(cd.code) LIKE '%COUR%' OR UPPER(cd.libelle) LIKE '%COURRIER%') AND COALESCE(d.date_reception, d.date_document) BETWEEN ? AND ? "
                + "ORDER BY COALESCE(d.date_reception, d.date_document), d.id", c.entiteId(), c.debut(), c.fin())) {
            boolean arrivee = r.get("date_reception") != null;
            out.add(Arrays.asList(r.get("numero_document"), date(arrivee ? r.get("date_reception") : r.get("date_document")), arrivee ? "Arrivée" : "Départ",
                    r.get("code_document"), r.get("description"), r.get("titre"), null, null, humain(r.get("statut"))));
        }
        return out;
    }

    private List<List<Object>> prc03(Contexte c) {
        List<List<Object>> out = new ArrayList<>();
        for (Map<String, Object> r : q("SELECT COALESCE(d.numero_document, d.code_document) AS num, cd.libelle AS type, d.date_document, d.titre, " + nomUser("u") + " AS init, "
                + "d.statut, cd.libelle AS emplacement FROM documents d LEFT JOIN categories_documents cd ON cd.id = d.categorie_document_id "
                + "LEFT JOIN utilisateurs u ON u.id = d.cree_par WHERE d.entite_id = ? AND d.deleted_at IS NULL AND COALESCE(d.date_document, DATE(d.created_at)) BETWEEN ? AND ? "
                + "ORDER BY COALESCE(d.date_document, d.created_at), d.id", c.entiteId(), c.debut(), c.fin())) {
            out.add(Arrays.asList(r.get("num"), r.get("type"), date(r.get("date_document")), r.get("titre"), vide(r.get("init")), null, humain(r.get("statut")),
                    "GED — " + s(r.get("emplacement"))));
        }
        return out;
    }

    // ------------------------------------------------------------------ outils

    private List<Map<String, Object>> q(String sql, Object... args) {
        return jdbc.queryForList(sql, args);
    }

    private long n(String sql, Object... args) {
        Number x = jdbc.queryForObject(sql, Number.class, args);
        return x == null ? 0 : x.longValue();
    }

    private BigDecimal[] somme(String sql, Object... args) {
        Map<String, Object> r = q(sql, args).get(0);
        BigDecimal[] out = new BigDecimal[r.size()];
        int i = 0;
        for (Object v : r.values()) {
            out[i++] = bd(v);
        }
        return out;
    }

    private String lib(String sql, Object id) {
        return jdbc.queryForList(sql, String.class, id).stream().findFirst().orElse("#" + id);
    }

    private static String nomTiers(String a) {
        return "COALESCE(NULLIF(" + a + ".denomination,''), TRIM(CONCAT(COALESCE(" + a + ".nom,''), ' ', COALESCE(" + a + ".prenom,''))))";
    }

    private static String nomTiersOuNull(String a) {
        return "NULLIF(" + nomTiers(a) + ", '')";
    }

    private static String nomUser(String a) {
        return "TRIM(CONCAT(COALESCE(" + a + ".nom,''), ' ', COALESCE(" + a + ".prenom,'')))";
    }

    private static String nomUserOuNull(String a) {
        return "NULLIF(" + nomUser(a) + ", '')";
    }

    private static List<Object> row(Object... v) {
        return new ArrayList<>(Arrays.asList(v));
    }

    private static BigDecimal[] zeros(int n) {
        BigDecimal[] t = new BigDecimal[n];
        Arrays.fill(t, BigDecimal.ZERO);
        return t;
    }

    static BigDecimal bd(Object o) {
        if (o == null) {
            return BigDecimal.ZERO;
        }
        if (o instanceof BigDecimal b) {
            return b;
        }
        if (o instanceof Boolean b) {
            return b ? BigDecimal.ONE : BigDecimal.ZERO;
        }
        return new BigDecimal(String.valueOf(o));
    }

    private static Object nz(Object o) {
        return o == null ? 0 : o;
    }

    /** Taux stocké en % (18) ou en fraction (0,18) → fraction. */
    private static BigDecimal taux(Object o) {
        if (o == null) {
            return null;
        }
        BigDecimal t = bd(o);
        return t.compareTo(BigDecimal.ONE) > 0 ? t.divide(CENT, 4, RoundingMode.HALF_UP) : t;
    }

    private static boolean vrai(Object o) {
        return o instanceof Boolean b ? b : o instanceof Number n && n.intValue() != 0;
    }

    private static String s(Object o) {
        return o == null ? "" : String.valueOf(o);
    }

    private static Object vide(Object o) {
        return o == null || String.valueOf(o).isBlank() ? null : o;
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
        String s = String.valueOf(o).replace('_', ' ').toLowerCase();
        return Character.toUpperCase(s.charAt(0)) + s.substring(1);
    }

    private static String fr(LocalDate d) {
        return d == null ? "" : d.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    private static String heure(Object o) {
        if (o == null) {
            return null;
        }
        String s = String.valueOf(o);
        int i = s.indexOf(' ') >= 0 ? s.indexOf(' ') + 1 : s.indexOf('T') >= 0 ? s.indexOf('T') + 1 : 0;
        return s.length() >= i + 5 ? s.substring(i, i + 5) : s;
    }

    private static LocalDate max(LocalDate a, LocalDate b) {
        return a == null || a.isBefore(b) ? b : a;
    }

    private static LocalDate min(LocalDate a, LocalDate b) {
        return a == null || a.isAfter(b) ? b : a;
    }

    static LocalDate date(Object o) {
        if (o instanceof java.sql.Date d) {
            return d.toLocalDate();
        }
        if (o instanceof java.sql.Timestamp t) {
            return t.toLocalDateTime().toLocalDate();
        }
        if (o instanceof java.time.LocalDateTime t) {
            return t.toLocalDate();
        }
        if (o instanceof LocalDate d) {
            return d;
        }
        if (o instanceof String st && st.length() >= 10 && st.charAt(4) == '-') {
            return LocalDate.parse(st.substring(0, 10));
        }
        return null;
    }
}
