package bi.cefore.rusi.comptabilite.service;

import bi.cefore.rusi.audit.service.AuditService;
import bi.cefore.rusi.security.authorization.DataScopeService;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.util.SecurityUtils;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.StringJoiner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Lettrage / délettrage des comptes de tiers (comme dans Sage) : un code en majuscules (AA, AB…) pour un
 * lettrage total équilibré, en minuscules pour un lettrage partiel. Lettrage automatique par montants.
 */
@Service
public class LettrageOperationService {

    private final JdbcTemplate jdbc;
    private final AuditService audit;
    private final DataScopeService scope;

    public LettrageOperationService(JdbcTemplate jdbc, AuditService audit, DataScopeService scope) {
        this.jdbc = jdbc;
        this.audit = audit;
        this.scope = scope;
    }

    @Transactional
    public Map<String, Object> lettrer(List<Long> ligneIds) {
        if (ligneIds == null || ligneIds.size() < 2) {
            throw new BusinessException("LETTRAGE", "Sélectionnez au moins deux lignes à lettrer.");
        }
        StringJoiner in = new StringJoiner(",");
        for (Long id : ligneIds) {
            in.add(String.valueOf(id.longValue()));
        }
        List<Map<String, Object>> ls = jdbc.queryForList("SELECT l.id, l.compte_comptable_id, l.tiers_id, l.debit, l.credit, l.code_lettrage, "
                + "p.statut, p.entite_id FROM pieces_comptables_lignes l JOIN pieces_comptables p ON p.id = l.piece_comptable_id "
                + "WHERE l.id IN (" + in + ") FOR UPDATE");
        if (ls.size() != ligneIds.size()) {
            throw new BusinessException("LETTRAGE", "Certaines lignes sont introuvables.");
        }
        Long compte = null;
        Long tiers = null;
        Long entite = null;
        BigDecimal solde = BigDecimal.ZERO;
        for (Map<String, Object> l : ls) {
            if (!"COMPTABILISEE".equals(l.get("statut")) && !"EXTOURNEE".equals(l.get("statut"))) {
                throw new BusinessException("LETTRAGE", "Seules les écritures comptabilisées peuvent être lettrées.");
            }
            if (l.get("code_lettrage") != null && !String.valueOf(l.get("code_lettrage")).isBlank()) {
                throw new BusinessException("LETTRAGE", "Une ligne est déjà lettrée (" + l.get("code_lettrage") + ") : délettrez-la d'abord.");
            }
            Long c = ((Number) l.get("compte_comptable_id")).longValue();
            Long t = l.get("tiers_id") == null ? null : ((Number) l.get("tiers_id")).longValue();
            if (compte == null) {
                compte = c;
                tiers = t;
                entite = ((Number) l.get("entite_id")).longValue();
            } else if (!compte.equals(c) || !Objects.equals(tiers, t)) {
                throw new BusinessException("LETTRAGE", "Les lignes doivent porter sur le même compte et le même tiers.");
            }
            solde = solde.add((BigDecimal) l.get("debit")).subtract((BigDecimal) l.get("credit"));
        }
        scope.verifierEntite(entite);
        boolean total = solde.signum() == 0;
        String code = prochainCode(entite, compte, total);
        jdbc.update("INSERT INTO lettrages (entite_id, compte_comptable_id, code_lettrage, date_lettrage, type_lettrage, statut, utilisateur_id, created_at) "
                        + "VALUES (?,?,?,?,?,?,?,?)", entite, compte, code, LocalDate.now(), total ? "TOTAL" : "PARTIEL", "ACTIF",
                SecurityUtils.utilisateurIdCourant(), Timestamp.valueOf(LocalDateTime.now()));
        Long lettrageId = jdbc.queryForObject("SELECT MAX(id) FROM lettrages WHERE entite_id = ? AND compte_comptable_id = ? AND code_lettrage = ?",
                Long.class, entite, compte, code);
        for (Map<String, Object> l : ls) {
            BigDecimal m = ((BigDecimal) l.get("debit")).add((BigDecimal) l.get("credit"));
            jdbc.update("INSERT INTO lettrages_lignes (lettrage_id, piece_comptable_ligne_id, montant_lettrage, created_at) VALUES (?,?,?,?)",
                    lettrageId, l.get("id"), m, Timestamp.valueOf(LocalDateTime.now()));
            jdbc.update("UPDATE pieces_comptables_lignes SET code_lettrage = ? WHERE id = ?", code, l.get("id"));
        }
        audit.action("comptabilite", "lettrages", lettrageId, entite, "VALIDATION", "Lettrage " + code + " (" + ls.size() + " lignes, écart " + solde + ")");
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("lettrageId", lettrageId);
        r.put("code", code);
        r.put("type", total ? "TOTAL" : "PARTIEL");
        r.put("ecart", solde);
        return r;
    }

    @Transactional
    public void delettrer(Long lettrageId) {
        Map<String, Object> l = jdbc.queryForMap("SELECT id, entite_id, code_lettrage, statut FROM lettrages WHERE id = ?", lettrageId);
        scope.verifierEntite(((Number) l.get("entite_id")).longValue());
        if (!"ACTIF".equals(l.get("statut"))) {
            throw new BusinessException("LETTRAGE", "Ce lettrage est déjà annulé.");
        }
        jdbc.update("UPDATE pieces_comptables_lignes SET code_lettrage = NULL WHERE id IN (SELECT piece_comptable_ligne_id FROM lettrages_lignes WHERE lettrage_id = ?)",
                lettrageId);
        jdbc.update("UPDATE lettrages SET statut = 'ANNULE', updated_at = ? WHERE id = ?", Timestamp.valueOf(LocalDateTime.now()), lettrageId);
        audit.action("comptabilite", "lettrages", lettrageId, ((Number) l.get("entite_id")).longValue(), "MODIFICATION",
                "Délettrage " + l.get("code_lettrage"));
    }

    @Transactional
    public void delettrerLigne(Long ligneId) {
        List<Long> ids = jdbc.queryForList("SELECT ll.lettrage_id FROM lettrages_lignes ll JOIN lettrages l ON l.id = ll.lettrage_id "
                + "WHERE ll.piece_comptable_ligne_id = ? AND l.statut = 'ACTIF'", Long.class, ligneId);
        for (Long id : ids) {
            delettrer(id);
        }
    }

    /**
     * Lettrage automatique : rapproche, tiers par tiers, une ligne au débit et une ligne au crédit de même montant
     * (en privilégiant la même référence).
     */
    @Transactional
    public Map<String, Object> automatique(Long entiteId, Long compteId, Long tiersId) {
        scope.verifierEntite(entiteId);
        List<Object> args = new ArrayList<>(List.of(entiteId, compteId));
        String ft = "";
        if (tiersId != null) {
            ft = " AND l.tiers_id = ?";
            args.add(tiersId);
        }
        List<Map<String, Object>> ls = jdbc.queryForList("SELECT l.id, l.tiers_id, l.debit, l.credit, l.reference FROM pieces_comptables_lignes l "
                + "JOIN pieces_comptables p ON p.id = l.piece_comptable_id WHERE p.entite_id = ? AND l.compte_comptable_id = ? "
                + "AND p.statut IN ('COMPTABILISEE','EXTOURNEE') AND p.deleted_at IS NULL AND (l.code_lettrage IS NULL OR l.code_lettrage = '')" + ft
                + " ORDER BY p.date_piece, l.id", args.toArray());
        Set<Long> utilisees = new HashSet<>();
        int nb = 0;
        for (Map<String, Object> d : ls) {
            Long did = ((Number) d.get("id")).longValue();
            BigDecimal dm = (BigDecimal) d.get("debit");
            if (utilisees.contains(did) || dm.signum() == 0) {
                continue;
            }
            Map<String, Object> best = null;
            for (Map<String, Object> c : ls) {
                Long cid = ((Number) c.get("id")).longValue();
                if (utilisees.contains(cid) || !Objects.equals(c.get("tiers_id"), d.get("tiers_id"))) {
                    continue;
                }
                if (((BigDecimal) c.get("credit")).compareTo(dm) == 0) {
                    if (best == null || (d.get("reference") != null && Objects.equals(d.get("reference"), c.get("reference")))) {
                        best = c;
                    }
                }
            }
            if (best != null) {
                Long bid = ((Number) best.get("id")).longValue();
                lettrer(List.of(did, bid));
                utilisees.add(did);
                utilisees.add(bid);
                nb++;
            }
        }
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("lettragesEffectues", nb);
        return r;
    }

    private String prochainCode(Long entite, Long compte, boolean total) {
        List<String> codes = jdbc.queryForList("SELECT code_lettrage FROM lettrages WHERE entite_id = ? AND compte_comptable_id = ? "
                + "ORDER BY LENGTH(code_lettrage) DESC, UPPER(code_lettrage) DESC LIMIT 1", String.class, entite, compte);
        String dernier = codes.isEmpty() ? null : codes.get(0).toUpperCase();
        String next = suivant(dernier);
        return total ? next : next.toLowerCase();
    }

    static String suivant(String code) {
        if (code == null || code.isBlank()) {
            return "AA";
        }
        char[] c = code.toCharArray();
        int i = c.length - 1;
        while (i >= 0) {
            if (c[i] < 'Z') {
                c[i]++;
                return new String(c);
            }
            c[i] = 'A';
            i--;
        }
        return "A" + new String(c);
    }
}
