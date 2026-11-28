package bi.cefore.rusi.security.authentication;

/**
 * Demande de renouvellement du jeton d'accès.
 */
public class RefreshTokenRequest {

    private String refreshToken;

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

}
