package bi.cefore.rusi.security.jwt;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Date;
import java.util.UUID;
import javax.crypto.SecretKey;
import org.springframework.stereotype.Component;

/**
 * Émission des jetons d'accès JWT signés (HS256), de courte durée.
 */
@Component
public class JwtTokenProvider {

    private final JwtProperties props;
    private final SecretKey cle;

    public JwtTokenProvider(JwtProperties props) {
        this.props = props;
        this.cle = Keys.hmacShaKeyFor(cleBrute(props.secret()));
    }

    static byte[] cleBrute(String secret) {
        byte[] b = secret.getBytes(StandardCharsets.UTF_8);
        if (b.length >= 32) {
            return b;
        }
        try {
            return MessageDigest.getInstance("SHA-256").digest(b);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    public String genererAccessToken(Long utilisateurId, String nomUtilisateur, Long sessionId, Long entiteId) {
        long now = System.currentTimeMillis();
        return Jwts.builder()
                .id(UUID.randomUUID().toString())
                .issuer(props.emetteur())
                .subject(String.valueOf(utilisateurId))
                .claim("usr", nomUtilisateur)
                .claim("sid", sessionId)
                .claim("ent", entiteId)
                .issuedAt(new Date(now))
                .expiration(new Date(now + props.dureeAccessToken().toMillis()))
                .signWith(cle)
                .compact();
    }

    public SecretKey cle() {
        return cle;
    }
}
