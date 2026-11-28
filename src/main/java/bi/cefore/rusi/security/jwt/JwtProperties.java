package bi.cefore.rusi.security.jwt;

import bi.cefore.rusi.config.ApplicationProperties;
import java.time.Duration;
import org.springframework.stereotype.Component;

/**
 * Durées et paramètres des jetons, lus depuis la configuration externalisée.
 */
@Component
public class JwtProperties {

    private final ApplicationProperties props;

    public JwtProperties(ApplicationProperties props) {
        this.props = props;
    }

    public String secret() {
        return props.getJwt().getSecret();
    }

    public Duration dureeAccessToken() {
        return Duration.ofMinutes(props.getJwt().getAccessTokenMinutes());
    }

    public Duration dureeRefreshToken() {
        return Duration.ofDays(props.getJwt().getRefreshTokenJours());
    }

    public String emetteur() {
        return props.getJwt().getEmetteur();
    }
}
