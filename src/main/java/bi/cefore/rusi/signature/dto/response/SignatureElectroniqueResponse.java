// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.dto.response;

import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour signatures électroniques.
 */
public class SignatureElectroniqueResponse {

    private Long id;
    private Long entiteId;
    private Long documentId;
    private Long documentVersionId;
    private Long signataireId;
    private Long circuitSignatureId;
    private String referenceSignature;
    private String typeSignature;
    private String algorithmeSignature;
    private String empreinteDocument;
    private String empreinteSignature;
    private String identifiantCertificat;
    private String prestataireSignature;
    private LocalDateTime dateDemande;
    private LocalDateTime dateSignature;
    private String statut;
    private String motifEchec;
    private String referenceExterne;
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

    public Long getDocumentId() {
        return documentId;
    }

    public void setDocumentId(Long documentId) {
        this.documentId = documentId;
    }

    public Long getDocumentVersionId() {
        return documentVersionId;
    }

    public void setDocumentVersionId(Long documentVersionId) {
        this.documentVersionId = documentVersionId;
    }

    public Long getSignataireId() {
        return signataireId;
    }

    public void setSignataireId(Long signataireId) {
        this.signataireId = signataireId;
    }

    public Long getCircuitSignatureId() {
        return circuitSignatureId;
    }

    public void setCircuitSignatureId(Long circuitSignatureId) {
        this.circuitSignatureId = circuitSignatureId;
    }

    public String getReferenceSignature() {
        return referenceSignature;
    }

    public void setReferenceSignature(String referenceSignature) {
        this.referenceSignature = referenceSignature;
    }

    public String getTypeSignature() {
        return typeSignature;
    }

    public void setTypeSignature(String typeSignature) {
        this.typeSignature = typeSignature;
    }

    public String getAlgorithmeSignature() {
        return algorithmeSignature;
    }

    public void setAlgorithmeSignature(String algorithmeSignature) {
        this.algorithmeSignature = algorithmeSignature;
    }

    public String getEmpreinteDocument() {
        return empreinteDocument;
    }

    public void setEmpreinteDocument(String empreinteDocument) {
        this.empreinteDocument = empreinteDocument;
    }

    public String getEmpreinteSignature() {
        return empreinteSignature;
    }

    public void setEmpreinteSignature(String empreinteSignature) {
        this.empreinteSignature = empreinteSignature;
    }

    public String getIdentifiantCertificat() {
        return identifiantCertificat;
    }

    public void setIdentifiantCertificat(String identifiantCertificat) {
        this.identifiantCertificat = identifiantCertificat;
    }

    public String getPrestataireSignature() {
        return prestataireSignature;
    }

    public void setPrestataireSignature(String prestataireSignature) {
        this.prestataireSignature = prestataireSignature;
    }

    public LocalDateTime getDateDemande() {
        return dateDemande;
    }

    public void setDateDemande(LocalDateTime dateDemande) {
        this.dateDemande = dateDemande;
    }

    public LocalDateTime getDateSignature() {
        return dateSignature;
    }

    public void setDateSignature(LocalDateTime dateSignature) {
        this.dateSignature = dateSignature;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getMotifEchec() {
        return motifEchec;
    }

    public void setMotifEchec(String motifEchec) {
        this.motifEchec = motifEchec;
    }

    public String getReferenceExterne() {
        return referenceExterne;
    }

    public void setReferenceExterne(String referenceExterne) {
        this.referenceExterne = referenceExterne;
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
