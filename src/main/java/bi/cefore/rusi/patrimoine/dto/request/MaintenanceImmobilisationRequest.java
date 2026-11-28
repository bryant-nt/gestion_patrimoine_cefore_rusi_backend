// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour maintenances immobilisations.
 */
public class MaintenanceImmobilisationRequest {

    private Long entiteId;

    @NotNull(message = "Immobilisation est obligatoire")
    private Long immobilisationId;

    private Long fournisseurId;

    @Size(max = 50)
    private String numeroMaintenance;

    @NotBlank(message = "Type maintenance est obligatoire")
    @Size(max = 50)
    private String typeMaintenance;

    private LocalDate dateDemande;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    private String descriptionProbleme;

    private String travauxEffectues;

    private BigDecimal coutMaintenance;

    private Long deviseId;

    private Long responsableId;

    @Size(max = 150)
    private String technicien;

    private LocalDate prochaineMaintenance;

    private Long pieceComptableId;

    @Size(max = 30)
    private String statut;

    private String observation;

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
}
