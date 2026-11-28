package bi.cefore.rusi.security.authentication;

/**
 * Demande de réinitialisation (mot de passe oublié).
 */
public class ForgotPasswordRequest {

    private String email;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

}
