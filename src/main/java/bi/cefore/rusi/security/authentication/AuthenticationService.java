package bi.cefore.rusi.security.authentication;

import bi.cefore.rusi.config.ApplicationProperties;
import bi.cefore.rusi.organisation.entity.SessionUtilisateur;
import bi.cefore.rusi.organisation.entity.Utilisateur;
import bi.cefore.rusi.security.jwt.JwtProperties;
import bi.cefore.rusi.security.jwt.JwtTokenProvider;
import bi.cefore.rusi.security.mfa.MfaService;
import bi.cefore.rusi.security.mfa.MfaVerificationService;
import bi.cefore.rusi.security.password.PasswordService;
import bi.cefore.rusi.security.repository.SecuriteUtilisateurRepository;
import bi.cefore.rusi.security.session.HistoriqueAccesService;
import bi.cefore.rusi.security.session.RefreshTokenService;
import bi.cefore.rusi.security.session.SessionService;
import bi.cefore.rusi.shared.event.EventPublisher;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.util.HashUtils;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Connexion, renouvellement des jetons, déconnexion, changement et réinitialisation de mot de passe, MFA.
 */
@Service
public class AuthenticationService {

    private static final Logger LOG = LoggerFactory.getLogger(AuthenticationService.class);

    private final SecuriteUtilisateurRepository utilisateurs;
    private final PasswordService passwords;
    private final JwtTokenProvider tokens;
    private final JwtProperties jwtProps;
    private final SessionService sessions;
    private final RefreshTokenService refreshTokens;
    private final HistoriqueAccesService historique;
    private final CustomUserDetailsService userDetails;
    private final MfaVerificationService mfaVerification;
    private final MfaService mfa;
    private final ApplicationProperties props;
    private final EventPublisher events;

    public AuthenticationService(SecuriteUtilisateurRepository utilisateurs, PasswordService passwords, JwtTokenProvider tokens,
                                 JwtProperties jwtProps, SessionService sessions, RefreshTokenService refreshTokens,
                                 HistoriqueAccesService historique, CustomUserDetailsService userDetails,
                                 MfaVerificationService mfaVerification, MfaService mfa, ApplicationProperties props,
                                 EventPublisher events) {
        this.utilisateurs = utilisateurs;
        this.passwords = passwords;
        this.tokens = tokens;
        this.jwtProps = jwtProps;
        this.sessions = sessions;
        this.refreshTokens = refreshTokens;
        this.historique = historique;
        this.userDetails = userDetails;
        this.mfaVerification = mfaVerification;
        this.mfa = mfa;
        this.props = props;
        this.events = events;
    }

    @Transactional(noRollbackFor = {BadCredentialsException.class, LockedException.class, DisabledException.class})
    public AuthenticationResponse connecter(AuthenticationRequest req, String ip, String ua) {
        String ident = req.getIdentifiant().trim();
        Optional<Utilisateur> ou = utilisateurs.findFirstByNomUtilisateurIgnoreCaseAndDeletedAtIsNull(ident);
        if (ou.isEmpty()) {
            ou = utilisateurs.findFirstByEmailIgnoreCaseAndDeletedAtIsNull(ident);
        }
        if (ou.isEmpty()) {
            historique.tracer(null, null, null, "LOGIN_ECHEC", false, ip, ua, "Identifiant inconnu : " + ident);
            throw new BadCredentialsException("Identifiant ou mot de passe incorrect");
        }
        Utilisateur u = ou.get();
        int max = props.getSecurite().getTentativesMax();
        if ("BLOQUE".equals(u.getStatut())) {
            LocalDateTime fin = u.getDateVerrouillage() == null ? null
                    : u.getDateVerrouillage().plusMinutes(props.getSecurite().getDureeBlocageMinutes());
            if (fin != null && fin.isBefore(LocalDateTime.now())) {
                u.setStatut("ACTIF");
                u.setTentativesEchec(0);
                u.setDateVerrouillage(null);
            } else {
                historique.tracer(u.getId(), null, u.getEntiteId(), "LOGIN_BLOQUE", false, ip, ua, null);
                throw new LockedException("Compte temporairement bloqué après plusieurs échecs. Réessayez plus tard ou contactez l'administrateur.");
            }
        }
        if (!"ACTIF".equals(u.getStatut())) {
            historique.tracer(u.getId(), null, u.getEntiteId(), "LOGIN_INACTIF", false, ip, ua, null);
            throw new DisabledException("Compte désactivé");
        }
        if (!passwords.verifier(req.getMotDePasse(), u.getMotDePasseHash())) {
            int t = (u.getTentativesEchec() == null ? 0 : u.getTentativesEchec()) + 1;
            u.setTentativesEchec(t);
            if (t >= max) {
                u.setStatut("BLOQUE");
                u.setDateVerrouillage(LocalDateTime.now());
            }
            utilisateurs.save(u);
            historique.tracer(u.getId(), null, u.getEntiteId(), "LOGIN_ECHEC", false, ip, ua, "Tentative " + t + "/" + max);
            throw new BadCredentialsException("Identifiant ou mot de passe incorrect");
        }
        mfaVerification.verifier(u, req.getCodeMfa());
        u.setTentativesEchec(0);
        u.setDerniereConnexion(LocalDateTime.now());
        utilisateurs.save(u);
        SessionUtilisateur s = sessions.ouvrir(u.getId(), ip, ua, jwtProps.dureeRefreshToken());
        String refresh = refreshTokens.emettre(u.getId(), s.getId(), ip, jwtProps.dureeRefreshToken());
        historique.tracer(u.getId(), s.getId(), u.getEntiteId(), "LOGIN_SUCCES", true, ip, ua, null);
        userDetails.invalider(u.getId());
        return reponse(u, s.getId(), refresh);
    }

    @Transactional(noRollbackFor = BadCredentialsException.class)
    public AuthenticationResponse rafraichir(String refreshToken, String ip) {
        if (refreshToken == null || refreshToken.isBlank()) {
            throw new BadCredentialsException("Jeton de rafraîchissement manquant");
        }
        RefreshTokenService.Rotation r = refreshTokens.rotation(refreshToken, ip, jwtProps.dureeRefreshToken());
        Utilisateur u = utilisateurs.findById(r.getUtilisateurId())
                .orElseThrow(() -> new BadCredentialsException("Utilisateur introuvable"));
        if (!"ACTIF".equals(u.getStatut()) || u.getDeletedAt() != null) {
            sessions.revoquer(r.getSessionId(), "REVOQUEE");
            throw new BadCredentialsException("Compte inactif");
        }
        sessions.prolonger(r.getSessionId(), jwtProps.dureeRefreshToken());
        return reponse(u, r.getSessionId(), r.getNouveauJeton());
    }

    @Transactional
    public void deconnecter(CustomUserDetails u, String ip, String ua) {
        if (u == null || u.getSessionId() == null) {
            return;
        }
        refreshTokens.revoquerSession(u.getSessionId());
        sessions.revoquer(u.getSessionId(), "REVOQUEE");
        historique.tracer(u.getId(), u.getSessionId(), u.getEntiteId(), "DECONNEXION", true, ip, ua, null);
        userDetails.invalider(u.getId());
    }

    public CurrentUserResponse profil(CustomUserDetails cu) {
        Utilisateur u = utilisateurs.findById(cu.getId()).orElseThrow(() -> new BadCredentialsException("Utilisateur introuvable"));
        return profil(u, userDetails.construire(u, cu.getSessionId()));
    }

    @Transactional
    public void changerMotDePasse(Long utilisateurId, ChangePasswordRequest req) {
        Utilisateur u = utilisateurs.findById(utilisateurId).orElseThrow(() -> new BusinessException("Utilisateur introuvable"));
        if (!passwords.verifier(req.getAncienMotDePasse(), u.getMotDePasseHash())) {
            throw new BusinessException("MOT_DE_PASSE", "L'ancien mot de passe est incorrect.");
        }
        if (req.getNouveauMotDePasse() != null && req.getNouveauMotDePasse().equals(req.getAncienMotDePasse())) {
            throw new BusinessException("MOT_DE_PASSE", "Le nouveau mot de passe doit être différent de l'ancien.");
        }
        passwords.validerPolitique(req.getNouveauMotDePasse());
        u.setMotDePasseHash(passwords.encoder(req.getNouveauMotDePasse()));
        u.setChangementMotDePasse(Boolean.FALSE);
        u.setDateChangementMotDePasse(LocalDateTime.now());
        utilisateurs.save(u);
    }

    /**
     * Génère un jeton de réinitialisation (valable 1 h). La réponse est identique que l'adresse existe ou non.
     */
    @Transactional
    public void motDePasseOublie(String email, String ip) {
        Optional<Utilisateur> ou = utilisateurs.findFirstByEmailIgnoreCaseAndDeletedAtIsNull(email == null ? "" : email.trim());
        if (ou.isEmpty()) {
            return;
        }
        Utilisateur u = ou.get();
        String jeton = HashUtils.jetonAleatoire(32);
        u.setJetonReinitialisationHash(HashUtils.sha256(jeton));
        u.setDateExpirationReinitialisation(LocalDateTime.now().plusHours(1));
        utilisateurs.save(u);
        String lien = props.getApplication().getUrlFrontend() + "/reinitialiser-mot-de-passe?jeton=" + jeton;
        events.notifier(u.getId(), u.getEntiteId(), "EMAIL_REINITIALISATION", "Réinitialisation du mot de passe",
                "Utilisez ce lien (valable 1 heure) : " + lien, lien);
        historique.tracer(u.getId(), null, u.getEntiteId(), "MOT_DE_PASSE_OUBLIE", true, ip, null, null);
        LOG.info("Jeton de réinitialisation émis pour l'utilisateur #{}", u.getId());
    }

    @Transactional
    public void reinitialiser(ResetPasswordRequest req) {
        Utilisateur u = utilisateurs.findFirstByJetonReinitialisationHash(HashUtils.sha256(req.getJeton() == null ? "" : req.getJeton()))
                .orElseThrow(() -> new BusinessException("JETON_INVALIDE", "Lien de réinitialisation invalide."));
        if (u.getDateExpirationReinitialisation() == null || u.getDateExpirationReinitialisation().isBefore(LocalDateTime.now())) {
            throw new BusinessException("JETON_EXPIRE", "Lien de réinitialisation expiré.");
        }
        passwords.validerPolitique(req.getNouveauMotDePasse());
        u.setMotDePasseHash(passwords.encoder(req.getNouveauMotDePasse()));
        u.setJetonReinitialisationHash(null);
        u.setDateExpirationReinitialisation(null);
        u.setTentativesEchec(0);
        u.setDateChangementMotDePasse(LocalDateTime.now());
        if ("BLOQUE".equals(u.getStatut())) {
            u.setStatut("ACTIF");
        }
        utilisateurs.save(u);
        sessions.revoquerToutes(u.getId());
    }

    @Transactional
    public MfaSetupResponse preparerMfa(Long utilisateurId) {
        Utilisateur u = utilisateurs.findById(utilisateurId).orElseThrow(() -> new BusinessException("Utilisateur introuvable"));
        String secret = mfa.genererSecret();
        u.setMfaSecret(secret);
        u.setMfaActive(Boolean.FALSE);
        utilisateurs.save(u);
        MfaSetupResponse r = new MfaSetupResponse();
        r.setSecret(secret);
        r.setUriOtpAuth(mfa.uriOtpAuth(u.getNomUtilisateur(), secret));
        return r;
    }

    @Transactional
    public void activerMfa(Long utilisateurId, String code) {
        Utilisateur u = utilisateurs.findById(utilisateurId).orElseThrow(() -> new BusinessException("Utilisateur introuvable"));
        if (!mfa.verifier(u.getMfaSecret(), code)) {
            throw new BusinessException("MFA", "Code invalide : vérifiez l'heure de votre téléphone.");
        }
        u.setMfaActive(Boolean.TRUE);
        utilisateurs.save(u);
    }

    @Transactional
    public void desactiverMfa(Long utilisateurId, String code) {
        Utilisateur u = utilisateurs.findById(utilisateurId).orElseThrow(() -> new BusinessException("Utilisateur introuvable"));
        if (Boolean.TRUE.equals(u.getMfaActive()) && !mfa.verifier(u.getMfaSecret(), code)) {
            throw new BusinessException("MFA", "Code invalide.");
        }
        u.setMfaActive(Boolean.FALSE);
        u.setMfaSecret(null);
        utilisateurs.save(u);
    }

    private AuthenticationResponse reponse(Utilisateur u, Long sessionId, String refresh) {
        CustomUserDetails d = userDetails.construire(u, sessionId);
        AuthenticationResponse r = new AuthenticationResponse();
        r.setAccessToken(tokens.genererAccessToken(u.getId(), u.getNomUtilisateur(), sessionId, u.getEntiteId()));
        r.setRefreshToken(refresh);
        r.setTokenType("Bearer");
        r.setExpiresIn(jwtProps.dureeAccessToken().getSeconds());
        r.setChangementMotDePasseRequis(Boolean.TRUE.equals(u.getChangementMotDePasse()));
        r.setUtilisateur(profil(u, d));
        return r;
    }

    private CurrentUserResponse profil(Utilisateur u, CustomUserDetails d) {
        CurrentUserResponse p = new CurrentUserResponse();
        p.setId(u.getId());
        p.setNomUtilisateur(u.getNomUtilisateur());
        p.setNom(u.getNom());
        p.setPrenom(u.getPrenom());
        p.setEmail(u.getEmail());
        p.setTelephone(u.getTelephone());
        p.setPhoto(u.getPhoto());
        p.setEntiteId(u.getEntiteId());
        p.setEmployeId(u.getEmployeId());
        p.setMfaActive(Boolean.TRUE.equals(u.getMfaActive()));
        p.setSuperAdmin(d.estSuperAdmin());
        p.setToutesEntites(d.isToutesEntites());
        p.setEntitesAutorisees(new ArrayList<>(d.getEntitesAutorisees()));
        p.setRoles(d.getRoles());
        p.setPermissions(d.getPermissions());
        return p;
    }
}
