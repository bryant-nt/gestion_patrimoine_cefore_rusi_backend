package bi.cefore.rusi.security.authorization;

import bi.cefore.rusi.shared.exception.BusinessException;
import java.util.Objects;
import org.springframework.stereotype.Service;

/**
 * Règles de séparation des tâches (saisie / contrôle / validation / paiement par des personnes distinctes).
 */
@Service
public class AuthorizationService {

    private final PermissionChecker permissions;

    public AuthorizationService(PermissionChecker permissions) {
        this.permissions = permissions;
    }

    public void separationDesTaches(Long auteurId, Long acteurId, String action) {
        if (auteurId != null && Objects.equals(auteurId, acteurId) && !permissions.a("SUPER_ADMIN_DEROGATION")) {
            throw new BusinessException("SEPARATION_TACHES",
                    "Séparation des tâches : l'auteur d'une opération ne peut pas « " + action + " » sa propre saisie.");
        }
    }
}
