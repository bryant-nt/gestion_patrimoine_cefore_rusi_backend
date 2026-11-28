// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour organisations.
 */
public class OrganisationRequest {

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 30)
    private String code;

    @NotBlank(message = "Nom est obligatoire")
    @Size(max = 150)
    private String nom;

    @Size(max = 30)
    private String sigle;

    private String description;

    @Size(max = 255)
    private String adresse;

    @Size(max = 30)
    private String telephone;

    @Size(max = 150)
    @Email
    private String email;

    @Size(max = 100)
    private String pays;

    @Size(max = 255)
    private String logo;

    @Pattern(regexp = "ACTIF|INACTIF", message = "Valeurs autorisées : ACTIF, INACTIF")
    private String statut;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getSigle() {
        return sigle;
    }

    public void setSigle(String sigle) {
        this.sigle = sigle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPays() {
        return pays;
    }

    public void setPays(String pays) {
        this.pays = pays;
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
