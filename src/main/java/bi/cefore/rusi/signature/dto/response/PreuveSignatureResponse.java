// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.dto.response;

import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour preuves signature.
 */
public class PreuveSignatureResponse {

    private Long id;
    private Long signatureElectroniqueId;
    private String typePreuve;
    private String referencePreuve;
    private String description;
    private String cheminStockage;
    private String empreinteSha256;
    private String donneesValidation;
    private LocalDateTime dateGeneration;
    private String prestataire;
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

    public Long getSignatureElectroniqueId() {
        return signatureElectroniqueId;
    }

    public void setSignatureElectroniqueId(Long signatureElectroniqueId) {
        this.signatureElectroniqueId = signatureElectroniqueId;
    }

    public String getTypePreuve() {
        return typePreuve;
    }

    public void setTypePreuve(String typePreuve) {
        this.typePreuve = typePreuve;
    }

    public String getReferencePreuve() {
        return referencePreuve;
    }

    public void setReferencePreuve(String referencePreuve) {
        this.referencePreuve = referencePreuve;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCheminStockage() {
        return cheminStockage;
    }

    public void setCheminStockage(String cheminStockage) {
        this.cheminStockage = cheminStockage;
    }

    public String getEmpreinteSha256() {
        return empreinteSha256;
    }

    public void setEmpreinteSha256(String empreinteSha256) {
        this.empreinteSha256 = empreinteSha256;
    }

    public String getDonneesValidation() {
        return donneesValidation;
    }

    public void setDonneesValidation(String donneesValidation) {
        this.donneesValidation = donneesValidation;
    }

    public LocalDateTime getDateGeneration() {
        return dateGeneration;
    }

    public void setDateGeneration(LocalDateTime dateGeneration) {
        this.dateGeneration = dateGeneration;
    }

    public String getPrestataire() {
        return prestataire;
    }

    public void setPrestataire(String prestataire) {
        this.prestataire = prestataire;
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
