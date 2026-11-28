package bi.cefore.rusi.security.session;

import bi.cefore.rusi.organisation.entity.SessionUtilisateur;
import bi.cefore.rusi.security.repository.SessionRepository;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Sessions utilisateurs (connexion, expiration, révocation), avec cache court de l'état « active ».
 */
@Service
public class SessionService {

    private static final long TTL_MS = 30_000;
    private final SessionRepository sessions;
    private final Map<Long, long[]> cache = new ConcurrentHashMap<>();

    public SessionService(SessionRepository sessions) {
        this.sessions = sessions;
    }

    @Transactional
    public SessionUtilisateur ouvrir(Long utilisateurId, String ip, String userAgent, Duration duree) {
        SessionUtilisateur s = new SessionUtilisateur();
        s.setUtilisateurId(utilisateurId);
        s.setIdentifiantSession(UUID.randomUUID().toString());
        s.setAdresseIp(ip);
        s.setUserAgent(userAgent);
        s.setDateConnexion(LocalDateTime.now());
        s.setDateExpiration(LocalDateTime.now().plus(duree));
        s.setStatut("ACTIVE");
        return sessions.save(s);
    }

    public boolean estActive(Long sessionId) {
        long now = System.currentTimeMillis();
        long[] c = cache.get(sessionId);
        if (c != null && now - c[0] < TTL_MS) {
            return c[1] == 1;
        }
        boolean actif = sessions.findById(sessionId)
                .map(s -> "ACTIVE".equals(s.getStatut()) && s.getDateExpiration().isAfter(LocalDateTime.now()))
                .orElse(false);
        cache.put(sessionId, new long[] {now, actif ? 1 : 0});
        return actif;
    }

    @Transactional
    public void prolonger(Long sessionId, Duration duree) {
        sessions.findById(sessionId).ifPresent(s -> {
            s.setDateExpiration(LocalDateTime.now().plus(duree));
            sessions.save(s);
        });
    }

    @Transactional
    public void revoquer(Long sessionId, String statut) {
        sessions.findById(sessionId).ifPresent(s -> {
            s.setStatut(statut);
            s.setDateDeconnexion(LocalDateTime.now());
            sessions.save(s);
        });
        cache.remove(sessionId);
    }

    @Transactional
    public void revoquerToutes(Long utilisateurId) {
        for (SessionUtilisateur s : sessions.findByUtilisateurIdAndStatutOrderByDateConnexionDesc(utilisateurId, "ACTIVE")) {
            s.setStatut("REVOQUEE");
            s.setDateDeconnexion(LocalDateTime.now());
            sessions.save(s);
            cache.remove(s.getId());
        }
    }

    public List<SessionUtilisateur> actives(Long utilisateurId) {
        return sessions.findByUtilisateurIdAndStatutOrderByDateConnexionDesc(utilisateurId, "ACTIVE");
    }

    public SessionUtilisateur get(Long id) {
        return sessions.findById(id).orElse(null);
    }
}
