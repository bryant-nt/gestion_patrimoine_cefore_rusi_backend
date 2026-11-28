package bi.cefore.rusi.security.authentication;

import bi.cefore.rusi.organisation.entity.Utilisateur;
import bi.cefore.rusi.security.authorization.PermissionService;
import bi.cefore.rusi.security.repository.SecuriteUtilisateurRepository;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Chargement de l'utilisateur et de ses droits, avec un cache court (60 s) invalidé lors des changements de rôles.
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private static final long TTL_MS = 60_000;

    private final SecuriteUtilisateurRepository utilisateurs;
    private final PermissionService permissionService;
    private final Map<Long, Entree> cache = new ConcurrentHashMap<>();

    public CustomUserDetailsService(SecuriteUtilisateurRepository utilisateurs, PermissionService permissionService) {
        this.utilisateurs = utilisateurs;
        this.permissionService = permissionService;
    }

    @Override
    public UserDetails loadUserByUsername(String username) {
        Utilisateur u = utilisateurs.findFirstByNomUtilisateurIgnoreCaseAndDeletedAtIsNull(username)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur inconnu"));
        return construire(u, null);
    }

    public CustomUserDetails charger(Long utilisateurId, Long sessionId) {
        Entree e = cache.get(utilisateurId);
        long now = System.currentTimeMillis();
        if (e != null && now - e.instant < TTL_MS && java.util.Objects.equals(e.details.getSessionId(), sessionId)) {
            return e.details;
        }
        Utilisateur u = utilisateurs.findById(utilisateurId).orElse(null);
        if (u == null || u.getDeletedAt() != null) {
            cache.remove(utilisateurId);
            return null;
        }
        CustomUserDetails d = construire(u, sessionId);
        cache.put(utilisateurId, new Entree(d, now));
        return d;
    }

    public CustomUserDetails construire(Utilisateur u, Long sessionId) {
        Set<String> roles = permissionService.roles(u.getId());
        Set<String> perms = permissionService.permissions(u.getId());
        PermissionService.Perimetre p = permissionService.perimetre(u.getId(), u.getEntiteId());
        boolean actif = "ACTIF".equals(u.getStatut());
        String nom = (u.getPrenom() == null ? "" : u.getPrenom() + " ") + u.getNom();
        return new CustomUserDetails(u.getId(), u.getNomUtilisateur(), nom, u.getEntiteId(), sessionId, actif, roles, perms,
                p.isToutes(), p.getEntites());
    }

    public void invalider(Long utilisateurId) {
        cache.remove(utilisateurId);
    }

    public void invaliderTout() {
        cache.clear();
    }

    private static final class Entree {
        private final CustomUserDetails details;
        private final long instant;

        private Entree(CustomUserDetails details, long instant) {
            this.details = details;
            this.instant = instant;
        }
    }
}
