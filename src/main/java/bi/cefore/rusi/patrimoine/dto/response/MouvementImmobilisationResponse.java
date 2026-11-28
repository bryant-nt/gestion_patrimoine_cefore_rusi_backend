// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.dto.response;

import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour mouvements immobilisations.
 */
public class MouvementImmobilisationResponse {

    private Long id;
    private Long entiteId;
    private Long immobilisationId;
    private String numeroMouvement;
    private String typeMouvement;
    private LocalDateTime dateMouvement;
    private Long serviceSourceId;
    private Long serviceDestinationId;
    private Long utilisateurSourceId;
    private Long utilisateurDestinationId;
    private String lieuSource;
    private String lieuDestination;
    private String motif;
    private Long effectuePar;
    private Long validePar;
    private LocalDateTime dateValidation;
    private String statut;
    private String documentReference;
    private String observation;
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

    public Long getImmobilisationId() {
        return immobilisationId;
    }

    public void setImmobilisationId(Long immobilisationId) {
        this.immobilisationId = immobilisationId;
    }

    public String getNumeroMouvement() {
        return numeroMouvement;
    }

    public void setNumeroMouvement(String numeroMouvement) {
        this.numeroMouvement = numeroMouvement;
    }

    public String getTypeMouvement() {
        return typeMouvement;
    }

    public void setTypeMouvement(String typeMouvement) {
        this.typeMouvement = typeMouvement;
    }

    public LocalDateTime getDateMouvement() {
        return dateMouvement;
    }

    public void setDateMouvement(LocalDateTime dateMouvement) {
        this.dateMouvement = dateMouvement;
    }

    public Long getServiceSourceId() {
        return serviceSourceId;
    }

    public void setServiceSourceId(Long serviceSourceId) {
        this.serviceSourceId = serviceSourceId;
    }

    public Long getServiceDestinationId() {
        return serviceDestinationId;
    }

    public void setServiceDestinationId(Long serviceDestinationId) {
        this.serviceDestinationId = serviceDestinationId;
    }

    public Long getUtilisateurSourceId() {
        return utilisateurSourceId;
    }

    public void setUtilisateurSourceId(Long utilisateurSourceId) {
        this.utilisateurSourceId = utilisateurSourceId;
    }

    public Long getUtilisateurDestinationId() {
        return utilisateurDestinationId;
    }

    public void setUtilisateurDestinationId(Long utilisateurDestinationId) {
        this.utilisateurDestinationId = utilisateurDestinationId;
    }

    public String getLieuSource() {
        return lieuSource;
    }

    public void setLieuSource(String lieuSource) {
        this.lieuSource = lieuSource;
    }

    public String getLieuDestination() {
        return lieuDestination;
    }

    public void setLieuDestination(String lieuDestination) {
        this.lieuDestination = lieuDestination;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public Long getEffectuePar() {
        return effectuePar;
    }

    public void setEffectuePar(Long effectuePar) {
        this.effectuePar = effectuePar;
    }

    public Long getValidePar() {
        return validePar;
    }

    public void setValidePar(Long validePar) {
        this.validePar = validePar;
    }

    public LocalDateTime getDateValidation() {
        return dateValidation;
    }

    public void setDateValidation(LocalDateTime dateValidation) {
        this.dateValidation = dateValidation;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getDocumentReference() {
        return documentReference;
    }

    public void setDocumentReference(String documentReference) {
        this.documentReference = documentReference;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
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
