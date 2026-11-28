package bi.cefore.rusi.security.authentication;

import bi.cefore.rusi.organisation.entity.SessionUtilisateur;
import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.security.session.SessionManagementService;
import bi.cefore.rusi.shared.context.RequestContext;
import bi.cefore.rusi.shared.response.ApiResponse;
import bi.cefore.rusi.shared.util.SecurityUtils;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Authentification : connexion, jetons, profil, mot de passe, MFA et sessions.
 */
@RestController
@RequestMapping("/api/v1/auth")
@Tag(name = "Authentification")
public class AuthenticationController {

    private final AuthenticationService auth;
    private final SessionManagementService sessions;
    private final RequestContext ctx;
    private final PermissionChecker perm;

    public AuthenticationController(AuthenticationService auth, SessionManagementService sessions, RequestContext ctx,
                                    PermissionChecker perm) {
        this.auth = auth;
        this.sessions = sessions;
        this.ctx = ctx;
        this.perm = perm;
    }

    @PostMapping("/login")
    public ApiResponse<AuthenticationResponse> login(@Valid @RequestBody AuthenticationRequest req) {
        return ApiResponse.ok(auth.connecter(req, ctx.adresseIp(), ctx.userAgent()), "Connexion réussie");
    }

    @PostMapping("/refresh")
    public ApiResponse<AuthenticationResponse> refresh(@RequestBody RefreshTokenRequest req) {
        return ApiResponse.ok(auth.rafraichir(req.getRefreshToken(), ctx.adresseIp()));
    }

    @PostMapping("/logout")
    public ApiResponse<Void> logout() {
        auth.deconnecter(SecurityUtils.utilisateurCourant(), ctx.adresseIp(), ctx.userAgent());
        return ApiResponse.ok(null, "Déconnexion effectuée");
    }

    @GetMapping("/me")
    public ApiResponse<CurrentUserResponse> me() {
        perm.exigerAuthentification();
        return ApiResponse.ok(auth.profil(SecurityUtils.utilisateurCourant()));
    }

    @PostMapping("/changer-mot-de-passe")
    public ApiResponse<Void> changerMotDePasse(@RequestBody ChangePasswordRequest req) {
        perm.exigerAuthentification();
        auth.changerMotDePasse(SecurityUtils.utilisateurIdCourant(), req);
        return ApiResponse.ok(null, "Mot de passe modifié");
    }

    @PostMapping("/mot-de-passe-oublie")
    public ApiResponse<Void> motDePasseOublie(@RequestBody ForgotPasswordRequest req) {
        auth.motDePasseOublie(req.getEmail(), ctx.adresseIp());
        return ApiResponse.ok(null, "Si l'adresse existe, un lien de réinitialisation a été envoyé.");
    }

    @PostMapping("/reinitialiser-mot-de-passe")
    public ApiResponse<Void> reinitialiser(@RequestBody ResetPasswordRequest req) {
        auth.reinitialiser(req);
        return ApiResponse.ok(null, "Mot de passe réinitialisé");
    }

    @PostMapping("/mfa/preparer")
    public ApiResponse<MfaSetupResponse> preparerMfa() {
        perm.exigerAuthentification();
        return ApiResponse.ok(auth.preparerMfa(SecurityUtils.utilisateurIdCourant()));
    }

    @PostMapping("/mfa/activer")
    public ApiResponse<Void> activerMfa(@RequestBody MfaCodeRequest req) {
        perm.exigerAuthentification();
        auth.activerMfa(SecurityUtils.utilisateurIdCourant(), req.getCode());
        return ApiResponse.ok(null, "Authentification à deux facteurs activée");
    }

    @PostMapping("/mfa/desactiver")
    public ApiResponse<Void> desactiverMfa(@RequestBody MfaCodeRequest req) {
        perm.exigerAuthentification();
        auth.desactiverMfa(SecurityUtils.utilisateurIdCourant(), req.getCode());
        return ApiResponse.ok(null, "Authentification à deux facteurs désactivée");
    }

    @GetMapping("/sessions")
    public ApiResponse<List<Map<String, Object>>> mesSessions() {
        perm.exigerAuthentification();
        CustomUserDetails u = SecurityUtils.utilisateurCourant();
        List<Map<String, Object>> out = new ArrayList<>();
        for (SessionUtilisateur s : sessions.mesSessions(u.getId())) {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("id", s.getId());
            m.put("adresseIp", s.getAdresseIp());
            m.put("userAgent", s.getUserAgent());
            m.put("dateConnexion", s.getDateConnexion());
            m.put("dateExpiration", s.getDateExpiration());
            m.put("courante", s.getId().equals(u.getSessionId()));
            out.add(m);
        }
        return ApiResponse.ok(out);
    }

    @DeleteMapping("/sessions/{id}")
    public ApiResponse<Void> fermerSession(@PathVariable Long id) {
        perm.exigerAuthentification();
        sessions.fermer(SecurityUtils.utilisateurIdCourant(), id, perm.a("SESSIONS_UTILISATEURS_SUPPRIMER"));
        return ApiResponse.ok(null, "Session fermée");
    }
}
