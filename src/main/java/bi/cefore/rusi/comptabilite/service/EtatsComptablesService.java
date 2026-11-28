package bi.cefore.rusi.comptabilite.service;

import bi.cefore.rusi.security.authorization.DataScopeService;
import bi.cefore.rusi.shared.context.RequestContext;
import bi.cefore.rusi.shared.exception.BusinessException;
import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

/**
 * États comptables (calculés sur la vue v_grand_livre, pièces comptabilisées uniquement) :
 * grand livre, balance générale et auxiliaire, balance âgée, journaux, centralisateur,
 * interrogation de compte et tableau de bord comptable.
 */
@Service
public class EtatsComptablesService {

    private final JdbcTemplate jdbc;
    private final RequestContext ctx;
    private final DataScopeService scope;

    public EtatsComptablesService(JdbcTemplate jdbc, RequestContext ctx, DataScopeService scope) {
        this.jdbc = jdbc;
        this.ctx = ctx;
        this.scope = scope;
    }

    /**
     * Contexte d'un état : entité, exercice et bornes de dates.
     */
    public record Contexte(Long entiteId, Long exerciceId, String codeExercice, LocalDate debutExercice, LocalDate finExercice,
                           LocalDate debut, LocalDate fin) {
    }

    public Contexte contexte(Long exerciceId, LocalDate debut, LocalDate fin) {
        Long entite = ctx.entiteId();
        scope.verifierEntite(entite);
        Long ex = exerciceId != null ? exerciceId : ctx.exerciceComptableId();
        List<Map<String, Object>> rs;
        if (ex != null) {
            rs = jdbc.queryForList("SELECT id, code, date_debut, date_fin, entite_id FROM exercices_comptables WHERE id = ? AND deleted_at IS NULL", ex);
        } else {
            rs = jdbc.queryForList("SELECT id, code, date_debut, date_fin, entite_id FROM exercices_comptables WHERE entite_id = ? AND deleted_at IS NULL "
                    + "AND date_debut <= CURDATE() AND date_fin >= CURDATE() LIMIT 1", entite);
        }
        if (rs.isEmpty()) {
            throw new BusinessException("EXERCICE", "Aucun exercice comptable sélectionné.");
        }
        Map<String, Object> e = rs.get(0);
        LocalDate dd = ((Date) e.get("date_debut")).toLocalDate();
        LocalDate df = ((Date) e.get("date_fin")).toLocalDate();
        Long entiteEx = ((Number) e.get("entite_id")).longValue();
        scope.verifierEntite(entiteEx);
        return new Contexte(entiteEx, ((Number) e.get("id")).longValue(), String.valueOf(e.get("code")), dd, df,
                debut == null ? dd : debut, fin == null ? df : fin);
    }

    // ------------------------------------------------------------------ grand livre

    public Map<String, Object> grandLivre(Long exerciceId, LocalDate debut, LocalDate fin, String compteDebut, String compteFin,
                                          Long tiersId, Long journalId) {
        Contexte c = contexte(exerciceId, debut, fin);
        String cd = compteDebut == null || compteDebut.isBlank() ? "0" : compteDebut;
        String cf = compteFin == null || compteFin.isBlank() ? "9999999999" : compteFin + "ZZZZ";
        StringBuilder filtre = new StringBuilder();
        List<Object> args = new ArrayList<>(List.of(c.entiteId(), c.exerciceId(), cd, cf));
        if (tiersId != null) {
            filtre.append(" AND tiers_id = ?");
            args.add(tiersId);
        }
        if (journalId != null) {
            filtre.append(" AND journal_comptable_id = ?");
            args.add(journalId);
        }
        Map<String, BigDecimal[]> anterieurs = new TreeMap<>();
        List<Object> a2 = new ArrayList<>(args);
        a2.add(c.debut());
        for (Map<String, Object> r : jdbc.queryForList("SELECT numero_compte, SUM(debit) d, SUM(credit) c FROM v_grand_livre WHERE entite_id = ? "
                + "AND exercice_comptable_id = ? AND numero_compte BETWEEN ? AND ?" + filtre + " AND date_comptable < ? GROUP BY numero_compte", a2.toArray())) {
            anterieurs.put(String.valueOf(r.get("numero_compte")), new BigDecimal[] {bd(r.get("d")), bd(r.get("c"))});
        }
        List<Object> a3 = new ArrayList<>(args);
        a3.add(c.debut());
        a3.add(c.fin());
        List<Map<String, Object>> lignes = jdbc.queryForList("SELECT * FROM v_grand_livre WHERE entite_id = ? AND exercice_comptable_id = ? "
                + "AND numero_compte BETWEEN ? AND ?" + filtre + " AND date_comptable BETWEEN ? AND ? "
                + "ORDER BY numero_compte, date_comptable, numero_piece, ligne_id", a3.toArray());
        Map<String, Map<String, Object>> comptes = new TreeMap<>();
        for (Map.Entry<String, BigDecimal[]> en : anterieurs.entrySet()) {
            compteVide(comptes, en.getKey(), null);
        }
        for (Map<String, Object> l : lignes) {
            Map<String, Object> cpt = compteVide(comptes, String.valueOf(l.get("numero_compte")), String.valueOf(l.get("compte_libelle")));
            @SuppressWarnings("unchecked")
            List<Map<String, Object>> ls = (List<Map<String, Object>>) cpt.get("lignes");
            ls.add(l);
        }
        BigDecimal totD = BigDecimal.ZERO;
        BigDecimal totC = BigDecimal.ZERO;
        for (Map.Entry<String, Map<String, Object>> en : comptes.entrySet()) {
            Map<String, Object> cpt = en.getValue();
            if (cpt.get("libelle") == null) {
                cpt.put("libelle", jdbc.queryForList("SELECT libelle FROM comptes_comptables WHERE numero_compte = ? LIMIT 1", String.class, en.getKey())
                        .stream().findFirst().orElse(""));
            }
            BigDecimal[] ant = anterieurs.getOrDefault(en.getKey(), new BigDecimal[] {BigDecimal.ZERO, BigDecimal.ZERO});
            BigDecimal solde = ant[0].subtract(ant[1]);
            cpt.put("soldeAnterieur", solde);
            BigDecimal d = BigDecimal.ZERO;
            BigDecimal cr = BigDecimal.ZERO;
            @SuppressWarnings("unchecked")
            List<Map<String, Object>> ls = (List<Map<String, Object>>) cpt.get("lignes");
            for (Map<String, Object> l : ls) {
                d = d.add(bd(l.get("debit")));
                cr = cr.add(bd(l.get("credit")));
                solde = solde.add(bd(l.get("debit"))).subtract(bd(l.get("credit")));
                l.put("solde", solde);
            }
            cpt.put("totalDebit", d);
            cpt.put("totalCredit", cr);
            cpt.put("soldeFinal", solde);
            totD = totD.add(d);
            totC = totC.add(cr);
        }
        Map<String, Object> out = entete(c, "Grand livre");
        out.put("comptes", new ArrayList<>(comptes.values()));
        out.put("totalDebit", totD);
        out.put("totalCredit", totC);
        return out;
    }

    private static Map<String, Object> compteVide(Map<String, Map<String, Object>> comptes, String numero, String libelle) {
        return comptes.computeIfAbsent(numero, k -> {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("numeroCompte", k);
            m.put("libelle", libelle);
            m.put("lignes", new ArrayList<Map<String, Object>>());
            return m;
        });
    }

    // ------------------------------------------------------------------ balances

    public Map<String, Object> balanceGenerale(Long exerciceId, LocalDate debut, LocalDate fin, Integer niveau, String classe) {
        Contexte c = contexte(exerciceId, debut, fin);
        String grp = niveau == null || niveau <= 0 ? "numero_compte" : "LEFT(numero_compte, " + Math.min(niveau, 10) + ")";
        List<Object> args = new ArrayList<>(List.of(c.debut(), c.debut(), c.debut(), c.fin(), c.debut(), c.fin(), c.entiteId(), c.exerciceId(), c.fin()));
        String fc = "";
        if (classe != null && !classe.isBlank()) {
            fc = " AND classe = ?";
            args.add(classe);
        }
        List<Map<String, Object>> rows = jdbc.queryForList("SELECT " + grp + " AS numero, MIN(classe) AS classe, "
                + "SUM(CASE WHEN date_comptable < ? THEN debit ELSE 0 END) AS ant_debit, SUM(CASE WHEN date_comptable < ? THEN credit ELSE 0 END) AS ant_credit, "
                + "SUM(CASE WHEN date_comptable >= ? AND date_comptable <= ? THEN debit ELSE 0 END) AS mvt_debit, "
                + "SUM(CASE WHEN date_comptable >= ? AND date_comptable <= ? THEN credit ELSE 0 END) AS mvt_credit "
                + "FROM v_grand_livre WHERE entite_id = ? AND exercice_comptable_id = ? AND date_comptable <= ?" + fc
                + " GROUP BY " + grp + " ORDER BY " + grp, args.toArray());
        Map<String, String> libelles = new LinkedHashMap<>();
        for (Map<String, Object> r : jdbc.queryForList("SELECT numero_compte, libelle FROM comptes_comptables WHERE deleted_at IS NULL")) {
            libelles.put(String.valueOf(r.get("numero_compte")), String.valueOf(r.get("libelle")));
        }
        List<Map<String, Object>> lignes = new ArrayList<>();
        Map<String, BigDecimal[]> parClasse = new TreeMap<>();
        BigDecimal[] tot = zeros(6);
        for (Map<String, Object> r : rows) {
            BigDecimal ad = bd(r.get("ant_debit"));
            BigDecimal ac = bd(r.get("ant_credit"));
            BigDecimal md = bd(r.get("mvt_debit"));
            BigDecimal mc = bd(r.get("mvt_credit"));
            BigDecimal ant = ad.subtract(ac);
            BigDecimal fin2 = ant.add(md).subtract(mc);
            Map<String, Object> l = new LinkedHashMap<>();
            String num = String.valueOf(r.get("numero"));
            l.put("numeroCompte", num);
            l.put("libelle", libelles.getOrDefault(num, ""));
            l.put("classe", r.get("classe"));
            l.put("soldeAnterieurDebit", ant.signum() > 0 ? ant : BigDecimal.ZERO);
            l.put("soldeAnterieurCredit", ant.signum() < 0 ? ant.negate() : BigDecimal.ZERO);
            l.put("mouvementDebit", md);
            l.put("mouvementCredit", mc);
            l.put("soldeDebit", fin2.signum() > 0 ? fin2 : BigDecimal.ZERO);
            l.put("soldeCredit", fin2.signum() < 0 ? fin2.negate() : BigDecimal.ZERO);
            lignes.add(l);
            BigDecimal[] v = {(BigDecimal) l.get("soldeAnterieurDebit"), (BigDecimal) l.get("soldeAnterieurCredit"), md, mc,
                (BigDecimal) l.get("soldeDebit"), (BigDecimal) l.get("soldeCredit")};
            BigDecimal[] pc = parClasse.computeIfAbsent(String.valueOf(r.get("classe")), k -> zeros(6));
            for (int i = 0; i < 6; i++) {
                pc[i] = pc[i].add(v[i]);
                tot[i] = tot[i].add(v[i]);
            }
        }
        Map<String, Object> out = entete(c, "Balance générale");
        out.put("lignes", lignes);
        List<Map<String, Object>> classes = new ArrayList<>();
        for (Map.Entry<String, BigDecimal[]> en : parClasse.entrySet()) {
            Map<String, Object> m = totaux(en.getValue());
            m.put("classe", en.getKey());
            classes.add(m);
        }
        out.put("totauxParClasse", classes);
        out.put("totaux", totaux(tot));
        out.put("equilibree", tot[2].compareTo(tot[3]) == 0 && tot[4].compareTo(tot[5]) == 0);
        return out;
    }

    public Map<String, Object> balanceAuxiliaire(Long exerciceId, LocalDate debut, LocalDate fin, String racineCompte) {
        Contexte c = contexte(exerciceId, debut, fin);
        String racine = racineCompte == null || racineCompte.isBlank() ? "4" : racineCompte;
        List<Map<String, Object>> rows = jdbc.queryForList("SELECT v.tiers_id, MAX(v.tiers_code) tiers_code, MAX(v.tiers_nom) tiers_nom, "
                + "v.numero_compte, SUM(CASE WHEN v.date_comptable < ? THEN v.debit - v.credit ELSE 0 END) ant, "
                + "SUM(CASE WHEN v.date_comptable >= ? THEN v.debit ELSE 0 END) md, SUM(CASE WHEN v.date_comptable >= ? THEN v.credit ELSE 0 END) mc "
                + "FROM v_grand_livre v WHERE v.entite_id = ? AND v.exercice_comptable_id = ? AND v.tiers_id IS NOT NULL AND v.numero_compte LIKE ? "
                + "AND v.date_comptable <= ? GROUP BY v.tiers_id, v.numero_compte ORDER BY v.numero_compte, tiers_code",
                c.debut(), c.debut(), c.debut(), c.entiteId(), c.exerciceId(), racine + "%", c.fin());
        BigDecimal[] tot = zeros(6);
        List<Map<String, Object>> lignes = new ArrayList<>();
        for (Map<String, Object> r : rows) {
            BigDecimal ant = bd(r.get("ant"));
            BigDecimal md = bd(r.get("md"));
            BigDecimal mc = bd(r.get("mc"));
            BigDecimal s = ant.add(md).subtract(mc);
            Map<String, Object> l = new LinkedHashMap<>();
            l.put("numeroCompte", r.get("numero_compte"));
            l.put("tiersId", r.get("tiers_id"));
            l.put("tiersCode", r.get("tiers_code"));
            l.put("tiersNom", r.get("tiers_nom"));
            l.put("soldeAnterieurDebit", ant.signum() > 0 ? ant : BigDecimal.ZERO);
            l.put("soldeAnterieurCredit", ant.signum() < 0 ? ant.negate() : BigDecimal.ZERO);
            l.put("mouvementDebit", md);
            l.put("mouvementCredit", mc);
            l.put("soldeDebit", s.signum() > 0 ? s : BigDecimal.ZERO);
            l.put("soldeCredit", s.signum() < 0 ? s.negate() : BigDecimal.ZERO);
            lignes.add(l);
            BigDecimal[] v = {(BigDecimal) l.get("soldeAnterieurDebit"), (BigDecimal) l.get("soldeAnterieurCredit"), md, mc,
                (BigDecimal) l.get("soldeDebit"), (BigDecimal) l.get("soldeCredit")};
            for (int i = 0; i < 6; i++) {
                tot[i] = tot[i].add(v[i]);
            }
        }
        Map<String, Object> out = entete(c, "Balance auxiliaire des tiers");
        out.put("lignes", lignes);
        out.put("totaux", totaux(tot));
        return out;
    }

    /**
     * Balance âgée (échéancier) des tiers : écritures non lettrées réparties par ancienneté.
     */
    public Map<String, Object> balanceAgee(Long exerciceId, LocalDate dateReference, String racineCompte) {
        Contexte c = contexte(exerciceId, null, dateReference);
        LocalDate ref = dateReference == null ? LocalDate.now() : dateReference;
        String racine = racineCompte == null || racineCompte.isBlank() ? "4" : racineCompte;
        List<Map<String, Object>> rows = jdbc.queryForList("SELECT tiers_id, tiers_code, tiers_nom, numero_compte, date_comptable, date_echeance, "
                + "debit, credit FROM v_grand_livre WHERE entite_id = ? AND tiers_id IS NOT NULL AND numero_compte LIKE ? AND date_comptable <= ? "
                + "AND (code_lettrage IS NULL OR code_lettrage = '' OR BINARY code_lettrage = LOWER(code_lettrage)) "
                + "AND exercice_comptable_id = ?", c.entiteId(), racine + "%", ref, c.exerciceId());
        Map<String, Map<String, Object>> parTiers = new TreeMap<>();
        BigDecimal[] tot = zeros(6);
        for (Map<String, Object> r : rows) {
            String cle = r.get("numero_compte") + "|" + r.get("tiers_code");
            Map<String, Object> t = parTiers.computeIfAbsent(cle, k -> {
                Map<String, Object> m = new LinkedHashMap<>();
                m.put("numeroCompte", r.get("numero_compte"));
                m.put("tiersId", r.get("tiers_id"));
                m.put("tiersCode", r.get("tiers_code"));
                m.put("tiersNom", r.get("tiers_nom"));
                for (String b : new String[] {"nonEchu", "j0a30", "j31a60", "j61a90", "plus90", "solde"}) {
                    m.put(b, BigDecimal.ZERO);
                }
                return m;
            });
            BigDecimal montant = bd(r.get("debit")).subtract(bd(r.get("credit")));
            Object ech = r.get("date_echeance") != null ? r.get("date_echeance") : r.get("date_comptable");
            long jours = ChronoUnit.DAYS.between(((Date) ech).toLocalDate(), ref);
            String b = jours < 0 ? "nonEchu" : jours <= 30 ? "j0a30" : jours <= 60 ? "j31a60" : jours <= 90 ? "j61a90" : "plus90";
            t.put(b, ((BigDecimal) t.get(b)).add(montant));
            t.put("solde", ((BigDecimal) t.get("solde")).add(montant));
        }
        List<Map<String, Object>> lignes = new ArrayList<>();
        String[] buckets = {"nonEchu", "j0a30", "j31a60", "j61a90", "plus90", "solde"};
        for (Map<String, Object> t : parTiers.values()) {
            if (((BigDecimal) t.get("solde")).signum() == 0) {
                continue;
            }
            for (int i = 0; i < 6; i++) {
                tot[i] = tot[i].add((BigDecimal) t.get(buckets[i]));
            }
            lignes.add(t);
        }
        Map<String, Object> out = entete(c, "Balance âgée");
        out.put("dateReference", ref);
        out.put("lignes", lignes);
        Map<String, Object> totaux = new LinkedHashMap<>();
        for (int i = 0; i < 6; i++) {
            totaux.put(buckets[i], tot[i]);
        }
        out.put("totaux", totaux);
        return out;
    }

    // ------------------------------------------------------------------ journaux

    public Map<String, Object> journal(Long exerciceId, LocalDate debut, LocalDate fin, Long journalId) {
        Contexte c = contexte(exerciceId, debut, fin);
        List<Object> args = new ArrayList<>(List.of(c.entiteId(), c.exerciceId(), c.debut(), c.fin()));
        String fj = "";
        if (journalId != null) {
            fj = " AND journal_comptable_id = ?";
            args.add(journalId);
        }
        List<Map<String, Object>> rows = jdbc.queryForList("SELECT * FROM v_grand_livre WHERE entite_id = ? AND exercice_comptable_id = ? "
                + "AND date_comptable BETWEEN ? AND ?" + fj + " ORDER BY journal_code, date_comptable, numero_piece, ligne_id", args.toArray());
        Map<String, Map<String, Object>> pieces = new LinkedHashMap<>();
        BigDecimal td = BigDecimal.ZERO;
        BigDecimal tc = BigDecimal.ZERO;
        for (Map<String, Object> r : rows) {
            String k = String.valueOf(r.get("piece_comptable_id"));
            Map<String, Object> p = pieces.computeIfAbsent(k, x -> {
                Map<String, Object> m = new LinkedHashMap<>();
                m.put("pieceId", r.get("piece_comptable_id"));
                m.put("numeroPiece", r.get("numero_piece"));
                m.put("journal", r.get("journal_code"));
                m.put("date", r.get("date_comptable"));
                m.put("lignes", new ArrayList<Map<String, Object>>());
                m.put("totalDebit", BigDecimal.ZERO);
                m.put("totalCredit", BigDecimal.ZERO);
                return m;
            });
            @SuppressWarnings("unchecked")
            List<Map<String, Object>> ls = (List<Map<String, Object>>) p.get("lignes");
            ls.add(r);
            p.put("totalDebit", ((BigDecimal) p.get("totalDebit")).add(bd(r.get("debit"))));
            p.put("totalCredit", ((BigDecimal) p.get("totalCredit")).add(bd(r.get("credit"))));
            td = td.add(bd(r.get("debit")));
            tc = tc.add(bd(r.get("credit")));
        }
        Map<String, Object> out = entete(c, "Journal");
        out.put("pieces", new ArrayList<>(pieces.values()));
        out.put("totalDebit", td);
        out.put("totalCredit", tc);
        return out;
    }

    public Map<String, Object> centralisateur(Long exerciceId) {
        Contexte c = contexte(exerciceId, null, null);
        List<Map<String, Object>> rows = jdbc.queryForList("SELECT v.journal_code, j.libelle AS journal_libelle, p.numero AS periode, p.libelle AS periode_libelle, "
                + "SUM(v.debit) AS total_debit, SUM(v.credit) AS total_credit, COUNT(DISTINCT v.piece_comptable_id) AS nombre_pieces "
                + "FROM v_grand_livre v JOIN journaux_comptables j ON j.id = v.journal_comptable_id JOIN periodes_comptables p ON p.id = v.periode_comptable_id "
                + "WHERE v.entite_id = ? AND v.exercice_comptable_id = ? GROUP BY v.journal_code, j.libelle, p.numero, p.libelle ORDER BY p.numero, v.journal_code",
                c.entiteId(), c.exerciceId());
        Map<String, Object> out = entete(c, "Journal centralisateur");
        out.put("lignes", rows);
        return out;
    }

    // ------------------------------------------------------------------ interrogation de compte

    public Map<String, Object> consultationCompte(Long exerciceId, Long compteId, Long tiersId, String lettrage, LocalDate debut, LocalDate fin) {
        Contexte c = contexte(exerciceId, debut, fin);
        if (compteId == null) {
            throw new BusinessException("COMPTE", "Choisissez un compte.");
        }
        List<Object> args = new ArrayList<>(List.of(c.entiteId(), c.exerciceId(), compteId, c.debut(), c.fin()));
        StringBuilder f = new StringBuilder();
        if (tiersId != null) {
            f.append(" AND tiers_id = ?");
            args.add(tiersId);
        }
        if ("NON_LETTREES".equals(lettrage)) {
            f.append(" AND (code_lettrage IS NULL OR code_lettrage = '')");
        } else if ("LETTREES".equals(lettrage)) {
            f.append(" AND code_lettrage IS NOT NULL AND code_lettrage <> ''");
        }
        List<Map<String, Object>> rows = jdbc.queryForList("SELECT * FROM v_grand_livre WHERE entite_id = ? AND exercice_comptable_id = ? "
                + "AND compte_comptable_id = ? AND date_comptable BETWEEN ? AND ?" + f + " ORDER BY date_comptable, numero_piece, ligne_id", args.toArray());
        BigDecimal s = BigDecimal.ZERO;
        BigDecimal d = BigDecimal.ZERO;
        BigDecimal cr = BigDecimal.ZERO;
        BigDecimal nl = BigDecimal.ZERO;
        for (Map<String, Object> r : rows) {
            BigDecimal m = bd(r.get("debit")).subtract(bd(r.get("credit")));
            s = s.add(m);
            d = d.add(bd(r.get("debit")));
            cr = cr.add(bd(r.get("credit")));
            r.put("solde", s);
            Object code = r.get("code_lettrage");
            if (code == null || String.valueOf(code).isBlank()) {
                nl = nl.add(m);
            }
        }
        Map<String, Object> out = entete(c, "Interrogation de compte");
        out.put("compte", jdbc.queryForMap("SELECT id, numero_compte, libelle, est_collectif, exige_tiers FROM comptes_comptables WHERE id = ?", compteId));
        out.put("lignes", rows);
        out.put("totalDebit", d);
        out.put("totalCredit", cr);
        out.put("solde", s);
        out.put("soldeNonLettre", nl);
        return out;
    }

    // ------------------------------------------------------------------ tableau de bord

    public Map<String, Object> tableauDeBord(Long exerciceId) {
        Contexte c = contexte(exerciceId, null, null);
        Map<String, Object> out = entete(c, "Tableau de bord comptable");
        out.put("piecesParStatut", jdbc.queryForList("SELECT statut, COUNT(*) AS nombre FROM pieces_comptables WHERE entite_id = ? "
                + "AND exercice_comptable_id = ? AND deleted_at IS NULL GROUP BY statut", c.entiteId(), c.exerciceId()));
        out.put("chargesProduitsParMois", jdbc.queryForList("SELECT DATE_FORMAT(date_comptable, '%Y-%m') AS mois, "
                + "SUM(CASE WHEN classe = '6' THEN debit - credit ELSE 0 END) AS charges, SUM(CASE WHEN classe = '7' THEN credit - debit ELSE 0 END) AS produits "
                + "FROM v_grand_livre WHERE entite_id = ? AND exercice_comptable_id = ? GROUP BY DATE_FORMAT(date_comptable, '%Y-%m') ORDER BY mois",
                c.entiteId(), c.exerciceId()));
        out.put("tresorerie", jdbc.queryForList("SELECT numero_compte, MAX(compte_libelle) AS libelle, SUM(debit - credit) AS solde FROM v_grand_livre "
                + "WHERE entite_id = ? AND exercice_comptable_id = ? AND classe = '5' GROUP BY numero_compte ORDER BY numero_compte", c.entiteId(), c.exerciceId()));
        Map<String, Object> res = jdbc.queryForMap("SELECT COALESCE(SUM(CASE WHEN classe = '7' THEN credit - debit ELSE 0 END), 0) AS produits, "
                + "COALESCE(SUM(CASE WHEN classe = '6' THEN debit - credit ELSE 0 END), 0) AS charges FROM v_grand_livre WHERE entite_id = ? AND exercice_comptable_id = ?",
                c.entiteId(), c.exerciceId());
        out.put("produits", res.get("produits"));
        out.put("charges", res.get("charges"));
        out.put("resultat", bd(res.get("produits")).subtract(bd(res.get("charges"))));
        out.put("topCharges", jdbc.queryForList("SELECT numero_compte, MAX(compte_libelle) AS libelle, SUM(debit - credit) AS montant FROM v_grand_livre "
                + "WHERE entite_id = ? AND exercice_comptable_id = ? AND classe = '6' GROUP BY numero_compte ORDER BY montant DESC LIMIT 8", c.entiteId(), c.exerciceId()));
        return out;
    }

    // ------------------------------------------------------------------ outils

    Map<String, Object> entete(Contexte c, String titre) {
        Map<String, Object> out = new LinkedHashMap<>();
        out.put("titre", titre);
        out.put("entiteId", c.entiteId());
        out.put("exerciceId", c.exerciceId());
        out.put("exercice", c.codeExercice());
        out.put("dateDebut", c.debut());
        out.put("dateFin", c.fin());
        out.put("genereLe", java.time.LocalDateTime.now());
        return out;
    }

    private static Map<String, Object> totaux(BigDecimal[] t) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("soldeAnterieurDebit", t[0]);
        m.put("soldeAnterieurCredit", t[1]);
        m.put("mouvementDebit", t[2]);
        m.put("mouvementCredit", t[3]);
        m.put("soldeDebit", t[4]);
        m.put("soldeCredit", t[5]);
        return m;
    }

    static BigDecimal[] zeros(int n) {
        BigDecimal[] z = new BigDecimal[n];
        for (int i = 0; i < n; i++) {
            z[i] = BigDecimal.ZERO;
        }
        return z;
    }

    static BigDecimal bd(Object o) {
        if (o == null) {
            return BigDecimal.ZERO;
        }
        if (o instanceof BigDecimal) {
            return (BigDecimal) o;
        }
        return new BigDecimal(String.valueOf(o));
    }
}
