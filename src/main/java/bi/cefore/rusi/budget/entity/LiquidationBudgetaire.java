// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Liquidations budgétaires — table `liquidations_budgetaires`.
 */
@Entity
@Table(name = "liquidations_budgetaires")
public class LiquidationBudgetaire extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "exercice_budgetaire_id", nullable = false)
    private Long exerciceBudgetaireId;

    @Column(name = "engagement_id")
    private Long engagementId;

    @Column(name = "ligne_budgetaire_id")
    private Long ligneBudgetaireId;

    @Column(name = "tiers_id")
    private Long tiersId;

    @Column(name = "numero_liquidation", nullable = false)
    private String numeroLiquidation;

    @Column(name = "date_liquidation", nullable = false)
    private LocalDate dateLiquidation;

    @Column(name = "objet", nullable = false)
    private String objet;

    @Column(name = "montant_demande", nullable = false)
    private BigDecimal montantDemande;

    @Column(name = "montant_liquide", nullable = false)
    private BigDecimal montantLiquide;

    @Column(name = "reference_justificative")
    private String referenceJustificative;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    @Column(name = "liquide_par")
    private Long liquidePar;

    @Column(name = "valide_par")
    private Long validePar;

    @Column(name = "date_validation")
    private LocalDateTime dateValidation;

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
}
