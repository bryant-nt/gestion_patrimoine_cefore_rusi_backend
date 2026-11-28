package bi.cefore.rusi.security.authentication;

/**
 * Réinitialisation avec le jeton reçu.
 */
public class ResetPasswordRequest {

    private String jeton;
    private String nouveauMotDePasse;

    public String getJeton() {
        return jeton;
    }

    public void setJeton(String jeton) {
        this.jeton = jeton;
    }

    public String getNouveauMotDePasse() {
        return nouveauMotDePasse;
    }

    public void setNouveauMotDePasse(String nouveauMotDePasse) {
        this.nouveauMotDePasse = nouveauMotDePasse;
    }

}
