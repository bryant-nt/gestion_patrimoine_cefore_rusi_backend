package bi.cefore.rusi.security.mfa;

import bi.cefore.rusi.organisation.entity.Utilisateur;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;

/**
 * Exige le code TOTP lorsque le MFA est activé sur le compte.
 */
@Service
public class MfaVerificationService {

    private final MfaService mfa;

    public MfaVerificationService(MfaService mfa) {
        this.mfa = mfa;
    }

    public boolean requis(Utilisateur u) {
        return Boolean.TRUE.equals(u.getMfaActive()) && u.getMfaSecret() != null;
    }

    public void verifier(Utilisateur u, String code) {
        if (requis(u) && !mfa.verifier(u.getMfaSecret(), code)) {
            throw new BadCredentialsException(code == null || code.isBlank() ? "MFA_REQUIS" : "Code de vérification invalide");
        }
    }
}
