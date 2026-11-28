package bi.cefore.rusi.security.session;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Historique des connexions (succès, échecs, déconnexions) — trace distincte de l'audit métier.
 * La trace s'écrit dans la transaction appelante : une transaction séparée (REQUIRES_NEW) attendait
 * le verrou posé par la connexion sur la ligne de l'utilisateur et de la session (clés étrangères)
 * et provoquait un « Lock wait timeout ». Les échecs de connexion restent tracés car la connexion
 * ne s'annule pas sur BadCredentials / Locked / Disabled (noRollbackFor).
 */
@Service
public class HistoriqueAccesService {

    private final JdbcTemplate jdbc;

    public HistoriqueAccesService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Transactional
    public void tracer(Long utilisateurId, Long sessionId, Long entiteId, String type, boolean succes, String ip, String ua, String details) {
        jdbc.update("INSERT INTO historique_acces (utilisateur_id, session_utilisateur_id, entite_id, type_evenement, adresse_ip, user_agent, "
                        + "date_evenement, resultat, details, created_at) VALUES (?,?,?,?,?,?,?,?,?,?)",
                utilisateurId, sessionId, entiteId, type, ip, ua, Timestamp.valueOf(LocalDateTime.now()), succes ? "SUCCES" : "ECHEC",
                details, Timestamp.valueOf(LocalDateTime.now()));
    }
}