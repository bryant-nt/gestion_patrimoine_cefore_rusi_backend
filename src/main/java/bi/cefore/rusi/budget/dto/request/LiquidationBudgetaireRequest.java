// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour liquidations budgétaires.
 */
public class LiquidationBudgetaireRequest {

    private Long entiteId;

    private Long exerciceBudgetaireId;

    private Long engagementId;

    private Long ligneBudgetaireId;

    private Long tiersId;

    @Size(max = 50)
    private String numeroLiquidation;

    @NotNull(message = "Date liquidation est obligatoire")
    private LocalDate dateLiquidation;

    @NotBlank(message = "Objet est obligatoire")
    @Size(max = 255)
    private String objet;

    @NotNull(message = "Montant demande est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantDemande;

    @NotNull(message = "Montant liquide est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantLiquide;

    @Size(max = 150)
    private String referenceJustificative;

    @Size(max = 30)
    private String statut;

    private Long liquidePar;

    private Long validePar;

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
