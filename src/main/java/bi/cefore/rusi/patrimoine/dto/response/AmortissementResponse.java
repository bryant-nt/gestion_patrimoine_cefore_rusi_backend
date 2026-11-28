// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour amortissements.
 */
public class AmortissementResponse {

    private Long id;
    private Long entiteId;
    private Long immobilisationId;
    private Long planAmortissementId;
    private Long exerciceComptableId;
    private Long periodeComptableId;
    private LocalDate dateAmortissement;
    private LocalDate dateDebutPeriode;
    private LocalDate dateFinPeriode;
    private BigDecimal baseAmortissable;
    private BigDecimal montantPeriode;
    private BigDecimal cumulAmortissements;
    private BigDecimal valeurComptableNette;
    private Long deviseId;
    private Long pieceComptableId;
    private String statut;
    private Long calculePar;
    private Long validePar;
    private LocalDateTime dateValidation;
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

    public Long getPlanAmortissementId() {
        return planAmortissementId;
    }

    public void setPlanAmortissementId(Long planAmortissementId) {
        this.planAmortissementId = planAmortissementId;
    }

    public Long getExerciceComptableId() {
        return exerciceComptableId;
    }

    public void setExerciceComptableId(Long exerciceComptableId) {
        this.exerciceComptableId = exerciceComptableId;
    }

    public Long getPeriodeComptableId() {
        return periodeComptableId;
    }

    public void setPeriodeComptableId(Long periodeComptableId) {
        this.periodeComptableId = periodeComptableId;
    }

    public LocalDate getDateAmortissement() {
        return dateAmortissement;
    }

    public void setDateAmortissement(LocalDate dateAmortissement) {
        this.dateAmortissement = dateAmortissement;
    }

    public LocalDate getDateDebutPeriode() {
        return dateDebutPeriode;
    }

    public void setDateDebutPeriode(LocalDate dateDebutPeriode) {
        this.dateDebutPeriode = dateDebutPeriode;
    }

    public LocalDate getDateFinPeriode() {
        return dateFinPeriode;
    }

    public void setDateFinPeriode(LocalDate dateFinPeriode) {
        this.dateFinPeriode = dateFinPeriode;
    }

    public BigDecimal getBaseAmortissable() {
        return baseAmortissable;
    }

    public void setBaseAmortissable(BigDecimal baseAmortissable) {
        this.baseAmortissable = baseAmortissable;
    }

    public BigDecimal getMontantPeriode() {
        return montantPeriode;
    }

    public void setMontantPeriode(BigDecimal montantPeriode) {
        this.montantPeriode = montantPeriode;
    }

    public BigDecimal getCumulAmortissements() {
        return cumulAmortissements;
    }

    public void setCumulAmortissements(BigDecimal cumulAmortissements) {
        this.cumulAmortissements = cumulAmortissements;
    }

    public BigDecimal getValeurComptableNette() {
        return valeurComptableNette;
    }

    public void setValeurComptableNette(BigDecimal valeurComptableNette) {
        this.valeurComptableNette = valeurComptableNette;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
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

    public Long getCalculePar() {
        return calculePar;
    }

    public void setCalculePar(Long calculePar) {
        this.calculePar = calculePar;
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
