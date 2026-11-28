package bi.cefore.rusi.security.authentication;

/**
 * Activation MFA : secret et URI à scanner.
 */
public class MfaSetupResponse {

    private String secret;
    private String uriOtpAuth;

    public String getSecret() {
        return secret;
    }

    public void setSecret(String secret) {
        this.secret = secret;
    }

    public String getUriOtpAuth() {
        return uriOtpAuth;
    }

    public void setUriOtpAuth(String uriOtpAuth) {
        this.uriOtpAuth = uriOtpAuth;
    }

}
