// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour signataires.
 */
public class SignataireResponse {

    private Long id;
    private Long entiteId;
    private Long utilisateurId;
    private Long circuitSignatureId;
    private String fonctionSignataire;
    private String niveauAutorisation;
    private String identifiantCertificat;
    private String prestataireCertificat;
    private LocalDate dateDebutValidite;
    private LocalDate dateFinValidite;
    private Boolean estActif;
    private Long autorisePar;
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

    public Long getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(Long utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public Long getCircuitSignatureId() {
        return circuitSignatureId;
    }

    public void setCircuitSignatureId(Long circuitSignatureId) {
        this.circuitSignatureId = circuitSignatureId;
    }

    public String getFonctionSignataire() {
        return fonctionSignataire;
    }

    public void setFonctionSignataire(String fonctionSignataire) {
        this.fonctionSignataire = fonctionSignataire;
    }

    public String getNiveauAutorisation() {
        return niveauAutorisation;
    }

    public void setNiveauAutorisation(String niveauAutorisation) {
        this.niveauAutorisation = niveauAutorisation;
    }

    public String getIdentifiantCertificat() {
        return identifiantCertificat;
    }

    public void setIdentifiantCertificat(String identifiantCertificat) {
        this.identifiantCertificat = identifiantCertificat;
    }

    public String getPrestataireCertificat() {
        return prestataireCertificat;
    }

    public void setPrestataireCertificat(String prestataireCertificat) {
        this.prestataireCertificat = prestataireCertificat;
    }

    public LocalDate getDateDebutValidite() {
        return dateDebutValidite;
    }

    public void setDateDebutValidite(LocalDate dateDebutValidite) {
        this.dateDebutValidite = dateDebutValidite;
    }

    public LocalDate getDateFinValidite() {
        return dateFinValidite;
    }

    public void setDateFinValidite(LocalDate dateFinValidite) {
        this.dateFinValidite = dateFinValidite;
    }

    public Boolean getEstActif() {
        return estActif;
    }

    public void setEstActif(Boolean estActif) {
        this.estActif = estActif;
    }

    public Long getAutorisePar() {
        return autorisePar;
    }

    public void setAutorisePar(Long autorisePar) {
        this.autorisePar = autorisePar;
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
