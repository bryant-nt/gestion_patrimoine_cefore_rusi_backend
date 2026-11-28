package bi.cefore.rusi.security.password;

import bi.cefore.rusi.shared.util.HashUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Hachage BCrypt et génération de mots de passe temporaires.
 */
@Service
public class PasswordService {

    private static final String CARACTERES = "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnpqrstuvwxyz23456789";
    private final PasswordEncoder encoder;
    private final PasswordPolicyValidator policy;

    public PasswordService(PasswordEncoder encoder, PasswordPolicyValidator policy) {
        this.encoder = encoder;
        this.policy = policy;
    }

    public String encoder(String brut) {
        return encoder.encode(brut);
    }

    public boolean verifier(String brut, String hash) {
        return brut != null && hash != null && encoder.matches(brut, hash);
    }

    public void validerPolitique(String mdp) {
        policy.valider(mdp, 8);
    }

    public String genererMotDePasseTemporaire() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            sb.append(CARACTERES.charAt(HashUtils.random().nextInt(CARACTERES.length())));
        }
        return sb.append("@").append(HashUtils.random().nextInt(90) + 10).append("A").toString();
    }
}
