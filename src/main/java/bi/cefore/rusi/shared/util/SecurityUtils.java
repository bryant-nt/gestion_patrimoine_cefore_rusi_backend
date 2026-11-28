package bi.cefore.rusi.shared.util;

import bi.cefore.rusi.security.authentication.CustomUserDetails;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

/**
 * Accès à l'utilisateur connecté.
 */
public final class SecurityUtils {

    private SecurityUtils() {
    }

    public static CustomUserDetails utilisateurCourant() {
        Authentication a = SecurityContextHolder.getContext().getAuthentication();
        if (a != null && a.getPrincipal() instanceof CustomUserDetails) {
            return (CustomUserDetails) a.getPrincipal();
        }
        return null;
    }

    public static Long utilisateurIdCourant() {
        CustomUserDetails u = utilisateurCourant();
        return u == null ? null : u.getId();
    }

    public static Long entiteIdCourante() {
        CustomUserDetails u = utilisateurCourant();
        return u == null ? null : u.getEntiteId();
    }

    public static String nomUtilisateurCourant() {
        CustomUserDetails u = utilisateurCourant();
        return u == null ? "systeme" : u.getUsername();
    }
}
