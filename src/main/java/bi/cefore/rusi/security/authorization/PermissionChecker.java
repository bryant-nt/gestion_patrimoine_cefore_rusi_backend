package bi.cefore.rusi.security.authorization;

import bi.cefore.rusi.security.authentication.CustomUserDetails;
import bi.cefore.rusi.shared.exception.AccessDeniedBusinessException;
import bi.cefore.rusi.shared.util.SecurityUtils;
import org.springframework.stereotype.Component;

/**
 * Vérification serveur des permissions granulaires (le masquage des boutons côté Angular ne suffit pas).
 * Utilisable aussi en SpEL : @PreAuthorize("@perm.a('PIECES_COMPTABLES_COMPTABILISER')").
 */
@Component("perm")
public class PermissionChecker {

    public void exiger(String ressource, String action) {
        exiger(ressource + "_" + action);
    }

    public void exiger(String code) {
        CustomUserDetails u = SecurityUtils.utilisateurCourant();
        if (u == null) {
            throw new AccessDeniedBusinessException("Authentification requise");
        }
        if (!u.aPermission(code)) {
            throw new AccessDeniedBusinessException("Permission requise : " + code);
        }
    }

    public void exigerUne(String... codes) {
        for (String c : codes) {
            if (a(c)) {
                return;
            }
        }
        throw new AccessDeniedBusinessException("Permission requise : " + String.join(" ou ", codes));
    }

    public boolean a(String code) {
        CustomUserDetails u = SecurityUtils.utilisateurCourant();
        return u != null && u.aPermission(code);
    }

    public void exigerAuthentification() {
        if (SecurityUtils.utilisateurCourant() == null) {
            throw new AccessDeniedBusinessException("Authentification requise");
        }
    }
}
