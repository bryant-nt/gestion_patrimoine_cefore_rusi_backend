// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.dto.response;

import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour versions prévisions financières.
 */
public class VersionPrevisionFinanciereResponse {

    private Long id;
    private Long entiteId;
    private Long projetPrevisionId;
    private Integer numeroVersion;
    private String codeVersion;
    private String libelle;
    private String description;
    private String typeScenario;
    private LocalDateTime dateElaboration;
    private LocalDateTime dateValidation;
    private String hypothesesJson;
    private Boolean estVersionReference;
    private String statut;
    private Long creePar;
    private Long validePar;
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

    public Long getProjetPrevisionId() {
        return projetPrevisionId;
    }

    public void setProjetPrevisionId(Long projetPrevisionId) {
        this.projetPrevisionId = projetPrevisionId;
    }

    public Integer getNumeroVersion() {
        return numeroVersion;
    }

    public void setNumeroVersion(Integer numeroVersion) {
        this.numeroVersion = numeroVersion;
    }

    public String getCodeVersion() {
        return codeVersion;
    }

    public void setCodeVersion(String codeVersion) {
        this.codeVersion = codeVersion;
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

    public String getTypeScenario() {
        return typeScenario;
    }

    public void setTypeScenario(String typeScenario) {
        this.typeScenario = typeScenario;
    }

    public LocalDateTime getDateElaboration() {
        return dateElaboration;
    }

    public void setDateElaboration(LocalDateTime dateElaboration) {
        this.dateElaboration = dateElaboration;
    }

    public LocalDateTime getDateValidation() {
        return dateValidation;
    }

    public void setDateValidation(LocalDateTime dateValidation) {
        this.dateValidation = dateValidation;
    }

    public String getHypothesesJson() {
        return hypothesesJson;
    }

    public void setHypothesesJson(String hypothesesJson) {
        this.hypothesesJson = hypothesesJson;
    }

    public Boolean getEstVersionReference() {
        return estVersionReference;
    }

    public void setEstVersionReference(Boolean estVersionReference) {
        this.estVersionReference = estVersionReference;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getCreePar() {
        return creePar;
    }

    public void setCreePar(Long creePar) {
        this.creePar = creePar;
    }

    public Long getValidePar() {
        return validePar;
    }

    public void setValidePar(Long validePar) {
        this.validePar = validePar;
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
