// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour maintenances immobilisations.
 */
public class MaintenanceImmobilisationResponse {

    private Long id;
    private Long entiteId;
    private Long immobilisationId;
    private Long fournisseurId;
    private String numeroMaintenance;
    private String typeMaintenance;
    private LocalDate dateDemande;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String descriptionProbleme;
    private String travauxEffectues;
    private BigDecimal coutMaintenance;
    private Long deviseId;
    private Long responsableId;
    private String technicien;
    private LocalDate prochaineMaintenance;
    private Long pieceComptableId;
    private String statut;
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

    public Long getFournisseurId() {
        return fournisseurId;
    }

    public void setFournisseurId(Long fournisseurId) {
        this.fournisseurId = fournisseurId;
    }

    public String getNumeroMaintenance() {
        return numeroMaintenance;
    }

    public void setNumeroMaintenance(String numeroMaintenance) {
        this.numeroMaintenance = numeroMaintenance;
    }

    public String getTypeMaintenance() {
        return typeMaintenance;
    }

    public void setTypeMaintenance(String typeMaintenance) {
        this.typeMaintenance = typeMaintenance;
    }

    public LocalDate getDateDemande() {
        return dateDemande;
    }

    public void setDateDemande(LocalDate dateDemande) {
        this.dateDemande = dateDemande;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public String getDescriptionProbleme() {
        return descriptionProbleme;
    }

    public void setDescriptionProbleme(String descriptionProbleme) {
        this.descriptionProbleme = descriptionProbleme;
    }

    public String getTravauxEffectues() {
        return travauxEffectues;
    }

    public void setTravauxEffectues(String travauxEffectues) {
        this.travauxEffectues = travauxEffectues;
    }

    public BigDecimal getCoutMaintenance() {
        return coutMaintenance;
    }

    public void setCoutMaintenance(BigDecimal coutMaintenance) {
        this.coutMaintenance = coutMaintenance;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public Long getResponsableId() {
        return responsableId;
    }

    public void setResponsableId(Long responsableId) {
        this.responsableId = responsableId;
    }

    public String getTechnicien() {
        return technicien;
    }

    public void setTechnicien(String technicien) {
        this.technicien = technicien;
    }

    public LocalDate getProchaineMaintenance() {
        return prochaineMaintenance;
    }

    public void setProchaineMaintenance(LocalDate prochaineMaintenance) {
        this.prochaineMaintenance = prochaineMaintenance;
    }

    public Long getPieceComptableId() {
        return pieceComptableId;
    }

    public void setPieceComptableId(Long pieceComptableId) {
        this.pieceComptableId = pieceComptableId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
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
