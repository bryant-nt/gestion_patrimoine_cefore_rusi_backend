// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ged.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour catégories documents.
 */
public class CategorieDocumentRequest {

    private Long entiteId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 50)
    private String code;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 150)
    private String libelle;

    private String description;

    private Long categorieParentId;

    private Integer dureeConservation;

    @Size(max = 30)
    private String confidentialiteDefaut;

    @Size(max = 500)
    private String extensionAutorisees;

    private Long tailleMaximaleOctets;

    private Boolean estActive;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getCategorieParentId() {
        return categorieParentId;
    }

    public void setCategorieParentId(Long categorieParentId) {
        this.categorieParentId = categorieParentId;
    }

    public Integer getDureeConservation() {
        return dureeConservation;
    }

    public void setDureeConservation(Integer dureeConservation) {
        this.dureeConservation = dureeConservation;
    }

    public String getConfidentialiteDefaut() {
        return confidentialiteDefaut;
    }

    public void setConfidentialiteDefaut(String confidentialiteDefaut) {
        this.confidentialiteDefaut = confidentialiteDefaut;
    }

    public String getExtensionAutorisees() {
        return extensionAutorisees;
    }

    public void setExtensionAutorisees(String extensionAutorisees) {
        this.extensionAutorisees = extensionAutorisees;
    }

    public Long getTailleMaximaleOctets() {
        return tailleMaximaleOctets;
    }

    public void setTailleMaximaleOctets(Long tailleMaximaleOctets) {
        this.tailleMaximaleOctets = tailleMaximaleOctets;
    }

    public Boolean getEstActive() {
        return estActive;
    }

    public void setEstActive(Boolean estActive) {
        this.estActive = estActive;
    }
}
