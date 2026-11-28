package bi.cefore.rusi.security.authentication;

import jakarta.validation.constraints.NotBlank;

/**
 * Demande de connexion.
 */
public class AuthenticationRequest {

    @NotBlank(message = "Identifiant obligatoire")
    private String identifiant;
    @NotBlank(message = "Mot de passe obligatoire")
    private String motDePasse;
    private String codeMfa;

    public String getIdentifiant() {
        return identifiant;
    }

    public void setIdentifiant(String identifiant) {
        this.identifiant = identifiant;
    }

    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }

    public String getCodeMfa() {
        return codeMfa;
    }

    public void setCodeMfa(String codeMfa) {
        this.codeMfa = codeMfa;
    }

}
