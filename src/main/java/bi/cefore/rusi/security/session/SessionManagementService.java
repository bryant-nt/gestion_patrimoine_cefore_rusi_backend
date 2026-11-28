package bi.cefore.rusi.security.session;

import bi.cefore.rusi.organisation.entity.SessionUtilisateur;
import bi.cefore.rusi.shared.exception.AccessDeniedBusinessException;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Gestion par l'utilisateur de ses sessions actives (déconnexion à distance).
 */
@Service
public class SessionManagementService {

    private final SessionService sessions;
    private final RefreshTokenService refresh;

    public SessionManagementService(SessionService sessions, RefreshTokenService refresh) {
        this.sessions = sessions;
        this.refresh = refresh;
    }

    public List<SessionUtilisateur> mesSessions(Long utilisateurId) {
        return sessions.actives(utilisateurId);
    }

    @Transactional
    public void fermer(Long utilisateurId, Long sessionId, boolean admin) {
        SessionUtilisateur s = sessions.get(sessionId);
        if (s == null) {
            return;
        }
        if (!admin && !Objects.equals(s.getUtilisateurId(), utilisateurId)) {
            throw new AccessDeniedBusinessException("Session d'un autre utilisateur");
        }
        refresh.revoquerSession(sessionId);
        sessions.revoquer(sessionId, "REVOQUEE");
    }
}
