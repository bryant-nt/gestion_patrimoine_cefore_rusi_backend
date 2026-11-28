// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour liquidations budgétaires.
 */
public class LiquidationBudgetaireResponse {

    private Long id;
    private Long entiteId;
    private Long exerciceBudgetaireId;
    private Long engagementId;
    private Long ligneBudgetaireId;
    private Long tiersId;
    private String numeroLiquidation;
    private LocalDate dateLiquidation;
    private String objet;
    private BigDecimal montantDemande;
    private BigDecimal montantLiquide;
    private String referenceJustificative;
    private String statut;
    private Long liquidePar;
    private Long validePar;
    private LocalDateTime dateValidation;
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

    public Long getExerciceBudgetaireId() {
        return exerciceBudgetaireId;
    }

    public void setExerciceBudgetaireId(Long exerciceBudgetaireId) {
        this.exerciceBudgetaireId = exerciceBudgetaireId;
    }

    public Long getEngagementId() {
        return engagementId;
    }

    public void setEngagementId(Long engagementId) {
        this.engagementId = engagementId;
    }

    public Long getLigneBudgetaireId() {
        return ligneBudgetaireId;
    }

    public void setLigneBudgetaireId(Long ligneBudgetaireId) {
        this.ligneBudgetaireId = ligneBudgetaireId;
    }

    public Long getTiersId() {
        return tiersId;
    }

    public void setTiersId(Long tiersId) {
        this.tiersId = tiersId;
    }

    public String getNumeroLiquidation() {
        return numeroLiquidation;
    }

    public void setNumeroLiquidation(String numeroLiquidation) {
        this.numeroLiquidation = numeroLiquidation;
    }

    public LocalDate getDateLiquidation() {
        return dateLiquidation;
    }

    public void setDateLiquidation(LocalDate dateLiquidation) {
        this.dateLiquidation = dateLiquidation;
    }

    public String getObjet() {
        return objet;
    }

    public void setObjet(String objet) {
        this.objet = objet;
    }

    public BigDecimal getMontantDemande() {
        return montantDemande;
    }

    public void setMontantDemande(BigDecimal montantDemande) {
        this.montantDemande = montantDemande;
    }

    public BigDecimal getMontantLiquide() {
        return montantLiquide;
    }

    public void setMontantLiquide(BigDecimal montantLiquide) {
        this.montantLiquide = montantLiquide;
    }

    public String getReferenceJustificative() {
        return referenceJustificative;
    }

    public void setReferenceJustificative(String referenceJustificative) {
        this.referenceJustificative = referenceJustificative;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getLiquidePar() {
        return liquidePar;
    }

    public void setLiquidePar(Long liquidePar) {
        this.liquidePar = liquidePar;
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
