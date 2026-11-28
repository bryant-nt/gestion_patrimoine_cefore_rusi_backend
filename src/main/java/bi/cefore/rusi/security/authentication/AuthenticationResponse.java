package bi.cefore.rusi.security.authentication;

/**
 * Résultat d'une authentification réussie.
 */
public class AuthenticationResponse {

    private String accessToken;
    private String refreshToken;
    private String tokenType;
    private Long expiresIn;
    private Boolean changementMotDePasseRequis;
    private CurrentUserResponse utilisateur;

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public String getTokenType() {
        return tokenType;
    }

    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }

    public Long getExpiresIn() {
        return expiresIn;
    }

    public void setExpiresIn(Long expiresIn) {
        this.expiresIn = expiresIn;
    }

    public Boolean getChangementMotDePasseRequis() {
        return changementMotDePasseRequis;
    }

    public void setChangementMotDePasseRequis(Boolean changementMotDePasseRequis) {
        this.changementMotDePasseRequis = changementMotDePasseRequis;
    }

    public CurrentUserResponse getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(CurrentUserResponse utilisateur) {
        this.utilisateur = utilisateur;
    }

}
