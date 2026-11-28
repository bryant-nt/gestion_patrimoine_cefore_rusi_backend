// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ged.dto.response;

import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour catégories documents.
 */
public class CategorieDocumentResponse {

    private Long id;
    private Long entiteId;
    private String code;
    private String libelle;
    private String description;
    private Long categorieParentId;
    private Integer dureeConservation;
    private String confidentialiteDefaut;
    private String extensionAutorisees;
    private Long tailleMaximaleOctets;
    private Boolean estActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long createdBy;
    private Long updatedBy;
    private Long version;
    private LocalDateTime deletedAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public Long getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }
}
