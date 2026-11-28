// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Maintenances immobilisations — table `maintenances_immobilisations`.
 */
@Entity
@Table(name = "maintenances_immobilisations")
public class MaintenanceImmobilisation extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "immobilisation_id", nullable = false)
    private Long immobilisationId;

    @Column(name = "fournisseur_id")
    private Long fournisseurId;

    @Column(name = "numero_maintenance", nullable = false)
    private String numeroMaintenance;

    @Column(name = "type_maintenance", nullable = false)
    private String typeMaintenance;

    @Column(name = "date_demande", nullable = false)
    private LocalDate dateDemande;

    @Column(name = "date_debut")
    private LocalDate dateDebut;

    @Column(name = "date_fin")
    private LocalDate dateFin;

    @Column(name = "description_probleme")
    private String descriptionProbleme;

    @Column(name = "travaux_effectues")
    private String travauxEffectues;

    @Column(name = "cout_maintenance", nullable = false)
    private BigDecimal coutMaintenance = BigDecimal.ZERO;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "responsable_id")
    private Long responsableId;

    @Column(name = "technicien")
    private String technicien;

    @Column(name = "prochaine_maintenance")
    private LocalDate prochaineMaintenance;

    @Column(name = "piece_comptable_id")
    private Long pieceComptableId;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    @Column(name = "observation")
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
