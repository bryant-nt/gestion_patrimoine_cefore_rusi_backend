package bi.cefore.rusi.comptabilite.service;

import bi.cefore.rusi.comptabilite.dto.request.SaisiePieceRequest;
import bi.cefore.rusi.comptabilite.entity.PieceComptable;
import bi.cefore.rusi.shared.context.RequestContext;
import bi.cefore.rusi.shared.exception.BusinessException;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

/**
 * Reprise des données Sage et imports CSV (cahier §21) : écritures (journal;date;pièce;compte;tiers;libellé;débit;crédit;échéance),
 * plan comptable (numéro;libellé;type;nature) et soldes d'ouverture (compte;tiers;débit;crédit).
 * Séparateur « ; », « , » ou tabulation ; dates JJ/MM/AAAA ou AAAA-MM-JJ ; montants avec virgule ou point.
 */
@Service
public class ImportComptableService {

    private final JdbcTemplate jdbc;
    private final ComptabilisationService comptabilisation;
    private final RequestContext ctx;

    public ImportComptableService(JdbcTemplate jdbc, ComptabilisationService comptabilisation, RequestContext ctx) {
        this.jdbc = jdbc;
        this.comptabilisation = comptabilisation;
        this.ctx = ctx;
    }

    public Map<String, Object> importerEcritures(InputStream in, boolean comptabiliser) {
        List<String[]> lignes = lire(in);
        Map<String, List<String[]>> groupes = new LinkedHashMap<>();
        for (String[] l : lignes) {
            if (l.length < 8) {
                continue;
            }
            groupes.computeIfAbsent(l[0].trim() + "|" + l[2].trim() + "|" + l[1].trim(), k -> new ArrayList<>()).add(l);
        }
        Long entite = ctx.entiteId();
        Map<String, Long> journaux = new HashMap<>();
        for (Map<String, Object> j : jdbc.queryForList("SELECT id, code FROM journaux_comptables WHERE entite_id = ? AND deleted_at IS NULL", entite)) {
            journaux.put(String.valueOf(j.get("code")).toUpperCase(), ((Number) j.get("id")).longValue());
        }
        int crees = 0;
        List<String> erreurs = new ArrayList<>();
        for (Map.Entry<String, List<String[]>> g : groupes.entrySet()) {
            String[] first = g.getValue().get(0);
            try {
                Long journal = journaux.get(first[0].trim().toUpperCase());
                if (journal == null) {
                    throw new BusinessException("IMPORT", "Journal inconnu : " + first[0]);
                }
                LocalDate date = date(first[1]);
                List<SaisiePieceRequest.Ligne> ls = new ArrayList<>();
                for (String[] l : g.getValue()) {
                    Long[] ct = compteEtTiers(l[3], l[4]);
                    Long compte = ct[0];
                    Long tiers = ct[1];
                    LocalDate ech = l.length > 8 && !l[8].isBlank() ? date(l[8]) : null;
                    ls.add(new SaisiePieceRequest.Ligne(compte, tiers, l[5].trim(), montant(l[6]), montant(l[7]), null, null, null, ech,
                            first[2].trim(), null, null, null, null));
                }
                PieceComptable p = comptabilisation.enregistrer(new SaisiePieceRequest(null, journal, date,
                        first[5].isBlank() ? "Import " + first[2] : first[5].trim(), first[2].trim(), "IMPORT", null, null, ls));
                if (comptabiliser) {
                    comptabilisation.comptabiliser(p.getId());
                }
                crees++;
            } catch (RuntimeException e) {
                erreurs.add("Pièce " + first[2] + " (" + first[0] + " " + first[1] + ") : " + e.getMessage());
            }
        }
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("lignesLues", lignes.size());
        r.put("piecesCreees", crees);
        r.put("erreurs", erreurs);
        return r;
    }

    public Map<String, Object> importerPlanComptable(InputStream in) {
        List<Long> plans = jdbc.queryForList("SELECT id FROM plans_comptables WHERE est_actif = TRUE AND deleted_at IS NULL ORDER BY id LIMIT 1", Long.class);
        if (plans.isEmpty()) {
            throw new BusinessException("IMPORT", "Aucun plan comptable actif.");
        }
        int crees = 0;
        int maj = 0;
        List<String> erreurs = new ArrayList<>();
        for (String[] l : lire(in)) {
            if (l.length < 2 || l[0].isBlank()) {
                continue;
            }
            String num = l[0].trim();
            String lib = l[1].trim();
            String type = l.length > 2 && !l[2].isBlank() ? l[2].trim() : typeParClasse(num);
            String nature = l.length > 3 && !l[3].isBlank() ? l[3].trim() : (num.startsWith("1") || num.startsWith("7") ? "CREDITEUR" : "DEBITEUR");
            try {
                int n = jdbc.update("UPDATE comptes_comptables SET libelle = ?, updated_at = NOW() WHERE plan_comptable_id = ? AND numero_compte = ?",
                        lib, plans.get(0), num);
                if (n > 0) {
                    maj++;
                } else {
                    boolean tiers = num.startsWith("40") || num.startsWith("41") || num.startsWith("42");
                    jdbc.update("INSERT INTO comptes_comptables (plan_comptable_id, numero_compte, libelle, classe, type_compte, nature_solde, accepte_ecriture, "
                                    + "exige_tiers, exige_analytique, est_collectif, est_actif, created_at) VALUES (?,?,?,?,?,?,?,?,FALSE,?,TRUE,NOW())",
                            plans.get(0), num, lib, num.substring(0, 1), type, nature, num.length() >= 3, tiers && num.length() >= 3, tiers);
                    crees++;
                }
            } catch (RuntimeException e) {
                erreurs.add(num + " : " + e.getMessage());
            }
        }
        jdbc.update("UPDATE comptes_comptables c JOIN comptes_comptables p ON p.plan_comptable_id = c.plan_comptable_id "
                + "AND c.numero_compte LIKE CONCAT(p.numero_compte, '%') AND LENGTH(p.numero_compte) = LENGTH(c.numero_compte) - 1 "
                + "SET c.compte_parent_id = p.id WHERE c.compte_parent_id IS NULL AND c.plan_comptable_id = ?", plans.get(0));
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("comptesCrees", crees);
        r.put("comptesMisAJour", maj);
        r.put("erreurs", erreurs);
        return r;
    }

    public Map<String, Object> importerSoldesOuverture(InputStream in, LocalDate date) {
        Long entite = ctx.entiteId();
        List<SaisiePieceRequest.Ligne> ls = new ArrayList<>();
        List<String> erreurs = new ArrayList<>();
        BigDecimal d = BigDecimal.ZERO;
        BigDecimal c = BigDecimal.ZERO;
        for (String[] l : lire(in)) {
            if (l.length < 4) {
                continue;
            }
            try {
                BigDecimal md = montant(l[2]);
                BigDecimal mc = montant(l[3]);
                Long[] ct = compteEtTiers(l[0], l[1]);
                ls.add(new SaisiePieceRequest.Ligne(ct[0], ct[1], "Solde d'ouverture repris de Sage", md, mc,
                        null, null, null, null, "SAGE", null, null, null, null));
                d = d.add(md);
                c = c.add(mc);
            } catch (RuntimeException e) {
                erreurs.add(l[0] + " : " + e.getMessage());
            }
        }
        if (!erreurs.isEmpty()) {
            Map<String, Object> r = new LinkedHashMap<>();
            r.put("erreurs", erreurs);
            r.put("pieceCreee", false);
            return r;
        }
        Long journal = jdbc.queryForObject("SELECT id FROM journaux_comptables WHERE entite_id = ? AND type_journal = 'A_NOUVEAU' AND deleted_at IS NULL "
                + "ORDER BY id LIMIT 1", Long.class, entite);
        PieceComptable p = comptabilisation.enregistrer(new SaisiePieceRequest(null, journal, date, "Reprise des soldes d'ouverture (Sage)", "SAGE-AN",
                "OUVERTURE", null, null, ls));
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("pieceCreee", true);
        r.put("pieceId", p.getId());
        r.put("totalDebit", d);
        r.put("totalCredit", c);
        r.put("equilibree", d.compareTo(c) == 0);
        r.put("erreurs", erreurs);
        return r;
    }

    // ------------------------------------------------------------------ lecture CSV

    static List<String[]> lire(InputStream in) {
        List<String[]> out = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
            String line;
            String sep = null;
            boolean entete = true;
            while ((line = br.readLine()) != null) {
                if (line.startsWith("﻿")) {
                    line = line.substring(1);
                }
                if (line.isBlank()) {
                    continue;
                }
                if (sep == null) {
                    sep = line.contains(";") ? ";" : (line.contains("\t") ? "\t" : ",");
                }
                String[] cols = line.split(java.util.regex.Pattern.quote(sep), -1);
                for (int i = 0; i < cols.length; i++) {
                    cols[i] = cols[i].trim().replaceAll("^\"|\"$", "");
                }
                if (entete) {
                    entete = false;
                    if (!cols[0].isEmpty() && !Character.isDigit(cols[0].charAt(0)) && cols.length > 1 && (cols[1].toLowerCase().contains("date")
                            || cols[1].toLowerCase().contains("lib") || cols[0].toLowerCase().contains("compte") || cols[0].toLowerCase().contains("journal"))) {
                        continue;
                    }
                }
                out.add(cols);
            }
        } catch (java.io.IOException e) {
            throw new BusinessException("IMPORT", "Lecture du fichier impossible : " + e.getMessage());
        }
        return out;
    }

    /**
     * Compte et tiers d'une ligne importée. Comme dans Sage, la colonne compte peut contenir un numéro auxiliaire
     * (ex. 4110) : on prend alors son compte collectif (411) et le tiers correspondant.
     */
    private Long[] compteEtTiers(String compteCol, String tiersCol) {
        String num = compteCol == null ? "" : compteCol.trim();
        Long tiers = tiersCol == null || tiersCol.isBlank() ? null : tiers(tiersCol);
        List<Long> ids = jdbc.queryForList("SELECT c.id FROM comptes_comptables c JOIN plans_comptables p ON p.id = c.plan_comptable_id "
                + "WHERE c.numero_compte = ? AND c.deleted_at IS NULL AND p.est_actif = TRUE ORDER BY c.id LIMIT 1", Long.class, num);
        if (!ids.isEmpty()) {
            return new Long[] {ids.get(0), tiers};
        }
        List<Map<String, Object>> aux = auxiliaire(num);
        if (!aux.isEmpty()) {
            Long t = ((Number) aux.get(0).get("tiers_id")).longValue();
            return new Long[] {((Number) aux.get(0).get("compte_collectif_id")).longValue(), tiers != null ? tiers : t};
        }
        throw new BusinessException("IMPORT", "Compte inconnu : " + num);
    }

    /** Tiers par son code (ex. T0004) ou par son numéro auxiliaire (ex. 4110). */
    private Long tiers(String code) {
        String c = code.trim();
        List<Long> ids = jdbc.queryForList("SELECT id FROM tiers WHERE code = ? AND deleted_at IS NULL LIMIT 1", Long.class, c);
        if (!ids.isEmpty()) {
            return ids.get(0);
        }
        List<Map<String, Object>> aux = auxiliaire(c);
        if (!aux.isEmpty()) {
            return ((Number) aux.get(0).get("tiers_id")).longValue();
        }
        throw new BusinessException("IMPORT", "Tiers inconnu : " + code);
    }

    private List<Map<String, Object>> auxiliaire(String code) {
        return jdbc.queryForList("SELECT tiers_id, compte_collectif_id FROM auxiliaires_comptables WHERE code_auxiliaire = ? AND deleted_at IS NULL LIMIT 1", code);
    }

    static LocalDate date(String s) {
        String v = s.trim();
        if (v.matches("\\d{4}-\\d{2}-\\d{2}.*")) {
            return LocalDate.parse(v.substring(0, 10));
        }
        if (v.matches("\\d{2}/\\d{2}/\\d{4}")) {
            return LocalDate.parse(v, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        }
        if (v.matches("\\d{6}")) {
            return LocalDate.parse(v, DateTimeFormatter.ofPattern("ddMMyy"));
        }
        throw new BusinessException("IMPORT", "Date invalide : " + s);
    }

    static BigDecimal montant(String s) {
        if (s == null || s.isBlank()) {
            return BigDecimal.ZERO;
        }
        String v = s.replace(" ", "").replace(" ", "");
        if (v.contains(",") && v.contains(".")) {
            v = v.replace(".", "").replace(",", ".");
        } else {
            v = v.replace(",", ".");
        }
        return new BigDecimal(v);
    }

    private static String typeParClasse(String num) {
        switch (num.charAt(0)) {
            case '1':
                return "CAPITAUX";
            case '2':
                return num.startsWith("28") ? "AMORTISSEMENT" : "IMMOBILISATION";
            case '3':
                return "STOCK";
            case '4':
                return "TIERS";
            case '5':
                return "TRESORERIE";
            case '6':
                return "CHARGE";
            case '7':
                return "PRODUIT";
            default:
                return "AUTRE";
        }
    }
}
