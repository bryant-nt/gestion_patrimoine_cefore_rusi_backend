package bi.cefore.rusi.organisation.service;

import bi.cefore.rusi.audit.service.AuditService;
import bi.cefore.rusi.security.authentication.CustomUserDetailsService;
import bi.cefore.rusi.security.password.PasswordService;
import bi.cefore.rusi.security.session.SessionService;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.util.SecurityUtils;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Administration de la sécurité : matrice rôles × permissions, rôles des utilisateurs (datés, par entité),
 * réinitialisation de mot de passe, blocage / déblocage, sessions actives.
 */
@Service
public class SecuriteAdministrationService {

    private final JdbcTemplate jdbc;
    private final CustomUserDetailsService userDetails;
    private final PasswordService passwords;
    private final SessionService sessions;
    private final AuditService audit;

    public SecuriteAdministrationService(JdbcTemplate jdbc, CustomUserDetailsService userDetails, PasswordService passwords, SessionService sessions, AuditService audit) {
        this.jdbc = jdbc;
        this.userDetails = userDetails;
        this.passwords = passwords;
        this.sessions = sessions;
        this.audit = audit;
    }

    /** Affectation d'un rôle à un utilisateur. */
    public record AffectationRole(Long roleId, Long entiteId, LocalDateTime dateDebut, LocalDateTime dateFin) {
    }

    public List<Map<String, Object>> catalogue() {
        return jdbc.queryForList("SELECT id, code, nom, module, action, ressource FROM permissions WHERE deleted_at IS NULL ORDER BY module, ressource, id");
    }

    public List<Long> permissionsDuRole(Long roleId) {
        return jdbc.queryForList("SELECT permission_id FROM role_permissions WHERE role_id = ? AND deleted_at IS NULL", Long.class, roleId);
    }

    @Transactional
    public int definirPermissions(Long roleId, List<Long> permissionIds) {
        String code = jdbc.queryForObject("SELECT code FROM roles WHERE id = ?", String.class, roleId);
        if ("SUPER_ADMIN".equals(code)) {
            throw new BusinessException("ROLE", "Le rôle SUPER_ADMIN dispose de toutes les permissions et ne peut pas être modifié.");
        }
        jdbc.update("DELETE FROM role_permissions WHERE role_id = ?", roleId);
        for (Long p : permissionIds) {
            jdbc.update("INSERT INTO role_permissions (role_id, permission_id, created_at, created_by) VALUES (?,?,NOW(),?)", roleId, p, SecurityUtils.utilisateurIdCourant());
        }
        userDetails.invaliderTout();
        audit.action("organisation", "role_permissions", roleId, null, "MODIFICATION", "Matrice du rôle " + code + " : " + permissionIds.size() + " permissions");
        return permissionIds.size();
    }

    public List<Map<String, Object>> rolesUtilisateur(Long utilisateurId) {
        return jdbc.queryForList("SELECT ur.id, ur.role_id, r.code, r.nom, ur.entite_id, e.nom AS entite, ur.date_debut, ur.date_fin FROM utilisateur_roles ur "
                + "JOIN roles r ON r.id = ur.role_id LEFT JOIN entites e ON e.id = ur.entite_id WHERE ur.utilisateur_id = ? AND ur.deleted_at IS NULL ORDER BY r.code", utilisateurId);
    }

    @Transactional
    public void definirRoles(Long utilisateurId, List<AffectationRole> roles) {
        jdbc.update("UPDATE utilisateur_roles SET deleted_at = NOW() WHERE utilisateur_id = ? AND deleted_at IS NULL", utilisateurId);
        for (AffectationRole a : roles) {
            jdbc.update("INSERT INTO utilisateur_roles (utilisateur_id, role_id, entite_id, date_debut, date_fin, attribue_par, created_at) VALUES (?,?,?,?,?,?,NOW())",
                    utilisateurId, a.roleId(), a.entiteId(), a.dateDebut() == null ? LocalDateTime.now() : a.dateDebut(), a.dateFin(), SecurityUtils.utilisateurIdCourant());
        }
        userDetails.invalider(utilisateurId);
        audit.action("organisation", "utilisateur_roles", utilisateurId, null, "MODIFICATION", roles.size() + " rôle(s) attribué(s)");
    }

    @Transactional
    public String reinitialiserMotDePasse(Long utilisateurId) {
        String tmp = passwords.genererMotDePasseTemporaire();
        jdbc.update("UPDATE utilisateurs SET mot_de_passe_hash = ?, changement_mot_de_passe = TRUE, tentatives_echec = 0, statut = CASE WHEN statut = 'BLOQUE' THEN 'ACTIF' "
                + "ELSE statut END, updated_at = NOW() WHERE id = ?", passwords.encoder(tmp), utilisateurId);
        sessions.revoquerToutes(utilisateurId);
        userDetails.invalider(utilisateurId);
        audit.action("organisation", "utilisateurs", utilisateurId, null, "MODIFICATION", "Mot de passe réinitialisé par l'administrateur");
        return tmp;
    }

    @Transactional
    public void bloquer(Long utilisateurId, boolean bloquer) {
        if (utilisateurId.equals(SecurityUtils.utilisateurIdCourant())) {
            throw new BusinessException("UTILISATEUR", "Vous ne pouvez pas bloquer votre propre compte.");
        }
        jdbc.update("UPDATE utilisateurs SET statut = ?, date_verrouillage = ?, tentatives_echec = 0, updated_at = NOW() WHERE id = ?", bloquer ? "BLOQUE" : "ACTIF",
                bloquer ? LocalDateTime.now().plusYears(100) : null, utilisateurId);
        if (bloquer) {
            sessions.revoquerToutes(utilisateurId);
        }
        userDetails.invalider(utilisateurId);
    }

    /**
     * Désactivation (départ, fin de contrat) ou réactivation d'un compte.
     */
    @Transactional
    public void activer(Long utilisateurId, boolean actif) {
        if (utilisateurId.equals(SecurityUtils.utilisateurIdCourant())) {
            throw new BusinessException("UTILISATEUR", "Vous ne pouvez pas désactiver votre propre compte.");
        }
        jdbc.update("UPDATE utilisateurs SET statut = ?, date_verrouillage = NULL, tentatives_echec = 0, updated_at = NOW() WHERE id = ? AND deleted_at IS NULL",
                actif ? "ACTIF" : "INACTIF", utilisateurId);
        if (!actif) {
            sessions.revoquerToutes(utilisateurId);
        }
        userDetails.invalider(utilisateurId);
    }

    public List<Map<String, Object>> sessionsActives() {
        return jdbc.queryForList("SELECT s.id, s.utilisateur_id, u.nom_utilisateur, CONCAT(COALESCE(u.prenom,''), ' ', COALESCE(u.nom,'')) AS utilisateur, s.adresse_ip, "
                + "s.user_agent, s.date_connexion, s.date_expiration FROM sessions_utilisateurs s JOIN utilisateurs u ON u.id = s.utilisateur_id WHERE s.statut = 'ACTIVE' "
                + "AND s.date_expiration > NOW() ORDER BY s.date_connexion DESC");
    }

    public Map<String, Object> resume() {
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("utilisateurs", jdbc.queryForList("SELECT statut, COUNT(*) AS nombre FROM utilisateurs WHERE deleted_at IS NULL GROUP BY statut"));
        r.put("connexions7j", jdbc.queryForList("SELECT DATE(date_evenement) AS jour, SUM(resultat = 'SUCCES') AS succes, SUM(resultat = 'ECHEC') AS echecs "
                + "FROM historique_acces WHERE date_evenement >= DATE_SUB(CURDATE(), INTERVAL 7 DAY) GROUP BY DATE(date_evenement) ORDER BY jour"));
        return r;
    }
}
