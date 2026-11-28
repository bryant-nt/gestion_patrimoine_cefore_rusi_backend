package bi.cefore.rusi.audit.service;

import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import bi.cefore.rusi.shared.util.JsonUtils;
import bi.cefore.rusi.shared.util.SecurityUtils;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

/**
 * Corbeille : trace des suppressions logiques (la ligne source est conservée) et des restaurations.
 */
@Service
public class CorbeilleService {

    private final JdbcTemplate jdbc;

    public CorbeilleService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void enregistrer(ResourceDescriptor d, Long id, Long entiteId, Object instantane, String motif) {
        LocalDateTime now = LocalDateTime.now();
        jdbc.update("INSERT INTO elements_corbeille (entite_id, module, table_origine, enregistrement_id, donnees_archivees, motif_suppression, "
                        + "supprime_par, date_suppression, statut, date_purge_prevue, created_at, created_by) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)",
                entiteId, d.getModule(), d.getTable(), id, instantane == null ? null : JsonUtils.versJson(instantane), motif,
                SecurityUtils.utilisateurIdCourant(), Timestamp.valueOf(now), "SUPPRIME", Timestamp.valueOf(now.plusYears(10)),
                Timestamp.valueOf(now), SecurityUtils.utilisateurIdCourant());
    }

    public void marquerRestaure(String table, Long id) {
        jdbc.update("UPDATE elements_corbeille SET statut = 'RESTAURE', restaure_par = ?, date_restauration = ?, updated_at = ? "
                        + "WHERE table_origine = ? AND enregistrement_id = ? AND statut = 'SUPPRIME'",
                SecurityUtils.utilisateurIdCourant(), Timestamp.valueOf(LocalDateTime.now()), Timestamp.valueOf(LocalDateTime.now()), table, id);
    }
}
