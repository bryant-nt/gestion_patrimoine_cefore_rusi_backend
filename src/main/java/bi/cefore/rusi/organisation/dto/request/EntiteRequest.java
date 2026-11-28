// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour entités.
 */
public class EntiteRequest {

    @NotNull(message = "Organisation est obligatoire")
    private Long organisationId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 30)
    private String code;

    @NotBlank(message = "Nom est obligatoire")
    @Size(max = 150)
    private String nom;

    @Size(max = 30)
    private String sigle;

    @NotBlank(message = "Type entité est obligatoire")
    @Size(max = 50)
    private String typeEntite;

    private Long entiteParentId;

    @Size(max = 255)
    private String adresse;

    @Size(max = 30)
    private String telephone;

    @Size(max = 150)
    @Email
    private String email;

    private Long deviseBaseId;

    @Pattern(regexp = "ACTIF|INACTIF", message = "Valeurs autorisées : ACTIF, INACTIF")
    private String statut;

    public Long getOrganisationId() {
        return organisationId;
    }

    public void setOrganisationId(Long organisationId) {
        this.organisationId = organisationId;
    }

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

    public String getTypeEntite() {
        return typeEntite;
    }

    public void setTypeEntite(String typeEntite) {
        this.typeEntite = typeEntite;
    }

    public Long getEntiteParentId() {
        return entiteParentId;
    }

    public void setEntiteParentId(Long entiteParentId) {
        this.entiteParentId = entiteParentId;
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

    public Long getDeviseBaseId() {
        return deviseBaseId;
    }

    public void setDeviseBaseId(Long deviseBaseId) {
        this.deviseBaseId = deviseBaseId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
