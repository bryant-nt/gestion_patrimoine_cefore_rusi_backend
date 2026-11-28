package bi.cefore.rusi.security.session;

import bi.cefore.rusi.organisation.entity.JetonRafraichissement;
import bi.cefore.rusi.security.repository.JetonRepository;
import bi.cefore.rusi.shared.util.HashUtils;
import java.time.Duration;
import java.time.LocalDateTime;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Jetons de rafraîchissement opaques : stockage haché, rotation à chaque usage,
 * détection de rejeu (un jeton déjà utilisé révoque toute la session).
 */
@Service
public class RefreshTokenService {

    private final JetonRepository jetons;
    private final SessionService sessions;

    public RefreshTokenService(JetonRepository jetons, SessionService sessions) {
        this.jetons = jetons;
        this.sessions = sessions;
    }

    @Transactional
    public String emettre(Long utilisateurId, Long sessionId, String ip, Duration duree) {
        String brut = HashUtils.jetonAleatoire(48);
        JetonRafraichissement j = new JetonRafraichissement();
        j.setUtilisateurId(utilisateurId);
        j.setSessionUtilisateurId(sessionId);
        j.setJetonHash(HashUtils.sha256(brut));
        j.setDateCreation(LocalDateTime.now());
        j.setDateExpiration(LocalDateTime.now().plus(duree));
        j.setAdresseIp(ip);
        jetons.save(j);
        return brut;
    }

    /**
     * Consomme un jeton et en émet un nouveau. Renvoie le jeton consommé (pour connaître l'utilisateur et la session).
     */
    @Transactional(noRollbackFor = BadCredentialsException.class)
    public Rotation rotation(String brut, String ip, Duration duree) {
        JetonRafraichissement j = jetons.findFirstByJetonHash(HashUtils.sha256(brut))
                .orElseThrow(() -> new BadCredentialsException("Jeton de rafraîchissement invalide"));
        if (j.getDateRevocation() != null) {
            revoquerSession(j.getSessionUtilisateurId());
            sessions.revoquer(j.getSessionUtilisateurId(), "REVOQUEE");
            throw new BadCredentialsException("Jeton déjà utilisé : session révoquée par sécurité");
        }
        if (j.getDateExpiration().isBefore(LocalDateTime.now()) || !sessions.estActive(j.getSessionUtilisateurId())) {
            throw new BadCredentialsException("Session expirée : veuillez vous reconnecter");
        }
        String nouveau = emettre(j.getUtilisateurId(), j.getSessionUtilisateurId(), ip, duree);
        JetonRafraichissement n = jetons.findFirstByJetonHash(HashUtils.sha256(nouveau)).orElse(null);
        j.setDateRevocation(LocalDateTime.now());
        j.setRemplaceParId(n == null ? null : n.getId());
        jetons.save(j);
        return new Rotation(j.getUtilisateurId(), j.getSessionUtilisateurId(), nouveau);
    }

    @Transactional
    public void revoquerSession(Long sessionId) {
        for (JetonRafraichissement j : jetons.findBySessionUtilisateurIdAndDateRevocationIsNull(sessionId)) {
            j.setDateRevocation(LocalDateTime.now());
            jetons.save(j);
        }
    }

    /**
     * Résultat d'une rotation.
     */
    public static final class Rotation {
        private final Long utilisateurId;
        private final Long sessionId;
        private final String nouveauJeton;

        public Rotation(Long utilisateurId, Long sessionId, String nouveauJeton) {
            this.utilisateurId = utilisateurId;
            this.sessionId = sessionId;
            this.nouveauJeton = nouveauJeton;
        }

        public Long getUtilisateurId() {
            return utilisateurId;
        }

        public Long getSessionId() {
            return sessionId;
        }

        public String getNouveauJeton() {
            return nouveauJeton;
        }
    }
}
