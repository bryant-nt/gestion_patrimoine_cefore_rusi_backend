package bi.cefore.rusi.security.authorization;

import bi.cefore.rusi.security.authentication.CustomUserDetails;
import bi.cefore.rusi.shared.exception.AccessDeniedBusinessException;
import bi.cefore.rusi.shared.util.SecurityUtils;
import java.util.Collection;
import java.util.Collections;
import org.springframework.stereotype.Service;

/**
 * Contrôle de périmètre (data scope) : un utilisateur n'accède qu'aux entités qui lui sont attribuées.
 */
@Service
public class DataScopeService {

    public boolean toutesEntites() {
        CustomUserDetails u = SecurityUtils.utilisateurCourant();
        return u == null || u.isToutesEntites();
    }

    public Collection<Long> entitesAutorisees() {
        CustomUserDetails u = SecurityUtils.utilisateurCourant();
        return u == null ? Collections.emptySet() : u.getEntitesAutorisees();
    }

    public boolean estAutorisee(Long entiteId) {
        if (entiteId == null || toutesEntites()) {
            return true;
        }
        return entitesAutorisees().contains(entiteId);
    }

    public void verifierEntite(Long entiteId) {
        if (!estAutorisee(entiteId)) {
            throw new AccessDeniedBusinessException("L'entité demandée est hors de votre périmètre.");
        }
    }
}
