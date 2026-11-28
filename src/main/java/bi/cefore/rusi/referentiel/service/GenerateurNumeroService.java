package bi.cefore.rusi.referentiel.service;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Numérotation sans trou : le compteur de la table numerotations est verrouillé (SELECT … FOR UPDATE)
 * et incrémenté dans la transaction de l'opération ; une transaction annulée ne consomme aucun numéro.
 */
@Service
public class GenerateurNumeroService {

    private final JdbcTemplate jdbc;

    public GenerateurNumeroService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    /**
     * Numéro de document de gestion (engagement, commande, bulletin…) : PREFIXE-AAAA-00001.
     */
    @Transactional
    public String prochainNumero(Long entiteId, String typeDocument) {
        Map<String, Object> row = verrouiller(entiteId, null, null, typeDocument, prefixeParDefaut(typeDocument));
        long n = ((Number) row.get("dernier_numero")).longValue() + 1;
        jdbc.update("UPDATE numerotations SET dernier_numero = ?, updated_at = ? WHERE id = ?", n, Timestamp.valueOf(LocalDateTime.now()), row.get("id"));
        String prefixe = row.get("prefixe") == null ? "" : String.valueOf(row.get("prefixe"));
        int longueur = row.get("longueur_numero") == null ? 5 : ((Number) row.get("longueur_numero")).intValue();
        return prefixe + LocalDate.now().getYear() + "-" + String.format("%0" + longueur + "d", n);
    }

    /**
     * Numéro définitif de pièce comptable, par entité, journal et exercice : JOURNAL-EXERCICE-000001.
     */
    @Transactional
    public String numeroPiece(Long entiteId, Long journalId, Long exerciceId, String codeJournal, String codeExercice) {
        Map<String, Object> row = verrouiller(entiteId, journalId, exerciceId, "PIECE_COMPTABLE", codeJournal + "-" + codeExercice + "-");
        long n = ((Number) row.get("dernier_numero")).longValue() + 1;
        jdbc.update("UPDATE numerotations SET dernier_numero = ?, updated_at = ? WHERE id = ?", n, Timestamp.valueOf(LocalDateTime.now()), row.get("id"));
        String prefixe = row.get("prefixe") == null ? "" : String.valueOf(row.get("prefixe"));
        return prefixe + String.format("%06d", n);
    }

    private Map<String, Object> verrouiller(Long entiteId, Long journalId, Long exerciceId, String type, String prefixe) {
        String sql = "SELECT id, dernier_numero, prefixe, longueur_numero FROM numerotations WHERE entite_id = ? AND type_document = ? "
                + "AND " + (journalId == null ? "journal_id IS NULL" : "journal_id = " + journalId.longValue())
                + " AND " + (exerciceId == null ? "exercice_comptable_id IS NULL" : "exercice_comptable_id = " + exerciceId.longValue())
                + " AND deleted_at IS NULL FOR UPDATE";
        List<Map<String, Object>> rs = jdbc.queryForList(sql, entiteId, type);
        if (rs.isEmpty()) {
            try {
                jdbc.update("INSERT INTO numerotations (entite_id, exercice_comptable_id, journal_id, type_document, prefixe, dernier_numero, "
                                + "longueur_numero, actif, created_at) VALUES (?,?,?,?,?,0,?,TRUE,?)",
                        entiteId, exerciceId, journalId, type, prefixe, 5, Timestamp.valueOf(LocalDateTime.now()));
            } catch (DuplicateKeyException concurrent) {
                // créé simultanément par une autre transaction : on relit
            }
            rs = jdbc.queryForList(sql, entiteId, type);
        }
        return rs.get(0);
    }

    static String prefixeParDefaut(String table) {
        StringBuilder sb = new StringBuilder();
        for (String p : table.split("_")) {
            if (!p.isEmpty() && sb.length() < 4) {
                sb.append(Character.toUpperCase(p.charAt(0)));
            }
        }
        return sb.append('-').toString();
    }
}
