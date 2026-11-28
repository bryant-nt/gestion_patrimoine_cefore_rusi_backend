package bi.cefore.rusi.organisation.controller;

import bi.cefore.rusi.organisation.service.SecuriteAdministrationService;
import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.dto.IdsRequest;
import bi.cefore.rusi.shared.response.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Administration de la sécurité : permissions des rôles, rôles des utilisateurs, mots de passe, blocages, sessions.
 */
@RestController
@RequestMapping("/api/v1/organisation/administration")
@Tag(name = "Organisation & sécurité — Administration")
public class SecuriteAdministrationController {

    private final SecuriteAdministrationService service;
    private final PermissionChecker perm;

    public SecuriteAdministrationController(SecuriteAdministrationService service, PermissionChecker perm) {
        this.service = service;
        this.perm = perm;
    }

    @GetMapping("/permissions")
    public ApiResponse<List<Map<String, Object>>> catalogue() {
        perm.exigerUne("ROLES_CONSULTER", "ADMIN_GERER_PERMISSIONS");
        return ApiResponse.ok(service.catalogue());
    }

    @GetMapping("/roles/{id}/permissions")
    public ApiResponse<List<Long>> permissionsDuRole(@PathVariable Long id) {
        perm.exigerUne("ROLES_CONSULTER", "ADMIN_GERER_PERMISSIONS");
        return ApiResponse.ok(service.permissionsDuRole(id));
    }

    @PutMapping("/roles/{id}/permissions")
    public ApiResponse<Integer> definirPermissions(@PathVariable Long id, @RequestBody IdsRequest req) {
        perm.exiger("ADMIN_GERER_PERMISSIONS");
        return ApiResponse.ok(service.definirPermissions(id, req.ids()), "Matrice des permissions enregistrée");
    }

    @GetMapping("/utilisateurs/{id}/roles")
    public ApiResponse<List<Map<String, Object>>> roles(@PathVariable Long id) {
        perm.exiger("UTILISATEUR_ROLES", "CONSULTER");
        return ApiResponse.ok(service.rolesUtilisateur(id));
    }

    @PutMapping("/utilisateurs/{id}/roles")
    public ApiResponse<Void> definirRoles(@PathVariable Long id, @RequestBody List<SecuriteAdministrationService.AffectationRole> roles) {
        perm.exiger("UTILISATEUR_ROLES", "MODIFIER");
        service.definirRoles(id, roles);
        return ApiResponse.ok(null, "Rôles enregistrés");
    }

    @PostMapping("/utilisateurs/{id}/reinitialiser-mot-de-passe")
    public ApiResponse<String> reinitialiser(@PathVariable Long id) {
        perm.exiger("UTILISATEURS", "REINITIALISER_MOT_DE_PASSE");
        return ApiResponse.ok(service.reinitialiserMotDePasse(id), "Mot de passe temporaire généré : communiquez-le de façon sécurisée");
    }

    @PostMapping("/utilisateurs/{id}/bloquer")
    public ApiResponse<Void> bloquer(@PathVariable Long id) {
        perm.exiger("UTILISATEURS", "BLOQUER");
        service.bloquer(id, true);
        return ApiResponse.ok(null, "Compte bloqué");
    }

    @PostMapping("/utilisateurs/{id}/debloquer")
    public ApiResponse<Void> debloquer(@PathVariable Long id) {
        perm.exiger("UTILISATEURS", "BLOQUER");
        service.bloquer(id, false);
        return ApiResponse.ok(null, "Compte débloqué");
    }

    @PostMapping("/utilisateurs/{id}/desactiver")
    public ApiResponse<Void> desactiver(@PathVariable Long id) {
        perm.exiger("UTILISATEURS", "MODIFIER");
        service.activer(id, false);
        return ApiResponse.ok(null, "Compte désactivé");
    }

    @PostMapping("/utilisateurs/{id}/activer")
    public ApiResponse<Void> activer(@PathVariable Long id) {
        perm.exiger("UTILISATEURS", "MODIFIER");
        service.activer(id, true);
        return ApiResponse.ok(null, "Compte réactivé");
    }

    @GetMapping("/sessions")
    public ApiResponse<List<Map<String, Object>>> sessions() {
        perm.exiger("SESSIONS_UTILISATEURS", "CONSULTER");
        return ApiResponse.ok(service.sessionsActives());
    }

    @GetMapping("/resume")
    public ApiResponse<Map<String, Object>> resume() {
        perm.exiger("UTILISATEURS", "CONSULTER");
        return ApiResponse.ok(service.resume());
    }
}
