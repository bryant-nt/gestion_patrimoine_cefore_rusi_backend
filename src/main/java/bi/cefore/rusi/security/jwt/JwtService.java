package bi.cefore.rusi.security.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Service;

/**
 * Vérification et lecture des jetons d'accès.
 */
@Service
public class JwtService {

    private final JwtTokenProvider provider;
    private final JwtProperties props;

    public JwtService(JwtTokenProvider provider, JwtProperties props) {
        this.provider = provider;
        this.props = props;
    }

    /**
     * Renvoie les informations du jeton, ou null si le jeton est invalide ou expiré.
     */
    public JetonInfo lire(String token) {
        try {
            Claims c = Jwts.parser().verifyWith(provider.cle()).requireIssuer(props.emetteur()).build()
                    .parseSignedClaims(token).getPayload();
            Long uid = Long.valueOf(c.getSubject());
            Number sid = c.get("sid", Number.class);
            Number ent = c.get("ent", Number.class);
            return new JetonInfo(uid, c.get("usr", String.class), sid == null ? null : sid.longValue(),
                    ent == null ? null : ent.longValue());
        } catch (JwtException | IllegalArgumentException e) {
            return null;
        }
    }

    /**
     * Contenu utile d'un jeton d'accès.
     */
    public static final class JetonInfo {
        private final Long utilisateurId;
        private final String nomUtilisateur;
        private final Long sessionId;
        private final Long entiteId;

        public JetonInfo(Long utilisateurId, String nomUtilisateur, Long sessionId, Long entiteId) {
            this.utilisateurId = utilisateurId;
            this.nomUtilisateur = nomUtilisateur;
            this.sessionId = sessionId;
            this.entiteId = entiteId;
        }

        public Long getUtilisateurId() {
            return utilisateurId;
        }

        public String getNomUtilisateur() {
            return nomUtilisateur;
        }

        public Long getSessionId() {
            return sessionId;
        }

        public Long getEntiteId() {
            return entiteId;
        }
    }
}
