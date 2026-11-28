// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour services.
 */
public class ServiceOrganisationnelRequest {

    private Long entiteId;

    private Long serviceParentId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 30)
    private String code;

    @NotBlank(message = "Nom est obligatoire")
    @Size(max = 150)
    private String nom;

    private String description;

    private Long responsableId;

    private LocalDate dateCreation;

    @Pattern(regexp = "ACTIF|INACTIF", message = "Valeurs autorisées : ACTIF, INACTIF")
    private String statut;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getServiceParentId() {
        return serviceParentId;
    }

    public void setServiceParentId(Long serviceParentId) {
        this.serviceParentId = serviceParentId;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getResponsableId() {
        return responsableId;
    }

    public void setResponsableId(Long responsableId) {
        this.responsableId = responsableId;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
