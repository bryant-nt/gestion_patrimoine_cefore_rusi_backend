// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.dto.response;

import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour réceptions.
 */
public class ReceptionResponse {

    private Long id;
    private Long entiteId;
    private Long commandeAchatId;
    private String numeroReception;
    private LocalDateTime dateReception;
    private String typeReception;
    private String lieuReception;
    private String livreur;
    private String referenceBonLivraison;
    private String conformiteGlobale;
    private String observations;
    private String statut;
    private Long receptionnePar;
    private Long controlePar;
    private LocalDateTime dateControle;
    private Long documentId;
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

    public Long getCommandeAchatId() {
        return commandeAchatId;
    }

    public void setCommandeAchatId(Long commandeAchatId) {
        this.commandeAchatId = commandeAchatId;
    }

    public String getNumeroReception() {
        return numeroReception;
    }

    public void setNumeroReception(String numeroReception) {
        this.numeroReception = numeroReception;
    }

    public LocalDateTime getDateReception() {
        return dateReception;
    }

    public void setDateReception(LocalDateTime dateReception) {
        this.dateReception = dateReception;
    }

    public String getTypeReception() {
        return typeReception;
    }

    public void setTypeReception(String typeReception) {
        this.typeReception = typeReception;
    }

    public String getLieuReception() {
        return lieuReception;
    }

    public void setLieuReception(String lieuReception) {
        this.lieuReception = lieuReception;
    }

    public String getLivreur() {
        return livreur;
    }

    public void setLivreur(String livreur) {
        this.livreur = livreur;
    }

    public String getReferenceBonLivraison() {
        return referenceBonLivraison;
    }

    public void setReferenceBonLivraison(String referenceBonLivraison) {
        this.referenceBonLivraison = referenceBonLivraison;
    }

    public String getConformiteGlobale() {
        return conformiteGlobale;
    }

    public void setConformiteGlobale(String conformiteGlobale) {
        this.conformiteGlobale = conformiteGlobale;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getReceptionnePar() {
        return receptionnePar;
    }

    public void setReceptionnePar(Long receptionnePar) {
        this.receptionnePar = receptionnePar;
    }

    public Long getControlePar() {
        return controlePar;
    }

    public void setControlePar(Long controlePar) {
        this.controlePar = controlePar;
    }

    public LocalDateTime getDateControle() {
        return dateControle;
    }

    public void setDateControle(LocalDateTime dateControle) {
        this.dateControle = dateControle;
    }

    public Long getDocumentId() {
        return documentId;
    }

    public void setDocumentId(Long documentId) {
        this.documentId = documentId;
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
