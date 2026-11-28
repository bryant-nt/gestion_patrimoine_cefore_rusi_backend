package bi.cefore.rusi.security.password;

import bi.cefore.rusi.shared.exception.BusinessException;
import org.springframework.stereotype.Component;

/**
 * Politique de mot de passe : longueur minimale, majuscule, minuscule, chiffre et caractère spécial.
 */
@Component
public class PasswordPolicyValidator {

    public void valider(String mdp, int longueurMin) {
        if (mdp == null || mdp.length() < longueurMin) {
            throw new BusinessException("MOT_DE_PASSE", "Le mot de passe doit contenir au moins " + longueurMin + " caractères.");
        }
        boolean maj = false;
        boolean min = false;
        boolean chiffre = false;
        boolean special = false;
        for (char c : mdp.toCharArray()) {
            if (Character.isUpperCase(c)) {
                maj = true;
            } else if (Character.isLowerCase(c)) {
                min = true;
            } else if (Character.isDigit(c)) {
                chiffre = true;
            } else {
                special = true;
            }
        }
        if (!(maj && min && chiffre && special)) {
            throw new BusinessException("MOT_DE_PASSE",
                    "Le mot de passe doit contenir une majuscule, une minuscule, un chiffre et un caractère spécial.");
        }
    }
}
