// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.dto.response;

import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour horodatages signature.
 */
public class HorodatageSignatureResponse {

    private Long id;
    private Long signatureElectroniqueId;
    private String referenceHorodatage;
    private LocalDateTime dateHeureUtc;
    private String fuseauHoraire;
    private String autoriteHorodatage;
    private String empreinteDocument;
    private String jetonHorodatage;
    private String algorithme;
    private String statutValidation;
    private LocalDateTime dateVerification;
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

    public String getReferenceHorodatage() {
        return referenceHorodatage;
    }

    public void setReferenceHorodatage(String referenceHorodatage) {
        this.referenceHorodatage = referenceHorodatage;
    }

    public LocalDateTime getDateHeureUtc() {
        return dateHeureUtc;
    }

    public void setDateHeureUtc(LocalDateTime dateHeureUtc) {
        this.dateHeureUtc = dateHeureUtc;
    }

    public String getFuseauHoraire() {
        return fuseauHoraire;
    }

    public void setFuseauHoraire(String fuseauHoraire) {
        this.fuseauHoraire = fuseauHoraire;
    }

    public String getAutoriteHorodatage() {
        return autoriteHorodatage;
    }

    public void setAutoriteHorodatage(String autoriteHorodatage) {
        this.autoriteHorodatage = autoriteHorodatage;
    }

    public String getEmpreinteDocument() {
        return empreinteDocument;
    }

    public void setEmpreinteDocument(String empreinteDocument) {
        this.empreinteDocument = empreinteDocument;
    }

    public String getJetonHorodatage() {
        return jetonHorodatage;
    }

    public void setJetonHorodatage(String jetonHorodatage) {
        this.jetonHorodatage = jetonHorodatage;
    }

    public String getAlgorithme() {
        return algorithme;
    }

    public void setAlgorithme(String algorithme) {
        this.algorithme = algorithme;
    }

    public String getStatutValidation() {
        return statutValidation;
    }

    public void setStatutValidation(String statutValidation) {
        this.statutValidation = statutValidation;
    }

    public LocalDateTime getDateVerification() {
        return dateVerification;
    }

    public void setDateVerification(LocalDateTime dateVerification) {
        this.dateVerification = dateVerification;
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
