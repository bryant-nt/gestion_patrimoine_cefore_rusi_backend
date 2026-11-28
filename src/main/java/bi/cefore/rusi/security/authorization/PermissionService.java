package bi.cefore.rusi.security.authorization;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

/**
 * Calcul des rôles, permissions et entités autorisées d'un utilisateur
 * (affectations datées, rôles actifs, périmètres).
 */
@Service
public class PermissionService {

    private final JdbcTemplate jdbc;

    public PermissionService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public Set<String> roles(Long utilisateurId) {
        return new LinkedHashSet<>(jdbc.queryForList(
                "SELECT DISTINCT r.code FROM utilisateur_roles ur JOIN roles r ON r.id = ur.role_id "
                        + "WHERE ur.utilisateur_id = ? AND ur.deleted_at IS NULL AND r.deleted_at IS NULL AND r.statut = 'ACTIF' "
                        + "AND ur.date_debut <= NOW() AND (ur.date_fin IS NULL OR ur.date_fin > NOW())",
                String.class, utilisateurId));
    }

    public Set<String> permissions(Long utilisateurId) {
        return new HashSet<>(jdbc.queryForList(
                "SELECT DISTINCT p.code FROM utilisateur_roles ur JOIN roles r ON r.id = ur.role_id "
                        + "JOIN role_permissions rp ON rp.role_id = r.id AND rp.deleted_at IS NULL "
                        + "JOIN permissions p ON p.id = rp.permission_id AND p.deleted_at IS NULL "
                        + "WHERE ur.utilisateur_id = ? AND ur.deleted_at IS NULL AND r.deleted_at IS NULL AND r.statut = 'ACTIF' "
                        + "AND ur.date_debut <= NOW() AND (ur.date_fin IS NULL OR ur.date_fin > NOW())",
                String.class, utilisateurId));
    }

    /**
     * Périmètre d'entités : null dans une affectation de rôle = toutes les entités.
     */
    public Perimetre perimetre(Long utilisateurId, Long entiteRattachement) {
        Set<Long> ids = new HashSet<>();
        boolean toutes = false;
        if (entiteRattachement != null) {
            ids.add(entiteRattachement);
        }
        List<Map<String, Object>> rs = jdbc.queryForList(
                "SELECT ur.entite_id FROM utilisateur_roles ur WHERE ur.utilisateur_id = ? AND ur.deleted_at IS NULL "
                        + "AND ur.date_debut <= NOW() AND (ur.date_fin IS NULL OR ur.date_fin > NOW())", utilisateurId);
        for (Map<String, Object> r : rs) {
            Object e = r.get("entite_id");
            if (e == null) {
                toutes = true;
            } else {
                ids.add(((Number) e).longValue());
            }
        }
        List<Map<String, Object>> ps = jdbc.queryForList(
                "SELECT entite_id FROM utilisateur_perimetres WHERE utilisateur_id = ? AND deleted_at IS NULL AND entite_id IS NOT NULL "
                        + "AND date_debut <= NOW() AND (date_fin IS NULL OR date_fin > NOW())", utilisateurId);
        for (Map<String, Object> r : ps) {
            ids.add(((Number) r.get("entite_id")).longValue());
        }
        return new Perimetre(toutes, ids);
    }

    /**
     * Périmètre calculé.
     */
    public static final class Perimetre {
        private final boolean toutes;
        private final Set<Long> entites;

        public Perimetre(boolean toutes, Set<Long> entites) {
            this.toutes = toutes;
            this.entites = entites;
        }

        public boolean isToutes() {
            return toutes;
        }

        public Set<Long> getEntites() {
            return entites;
        }
    }
}
