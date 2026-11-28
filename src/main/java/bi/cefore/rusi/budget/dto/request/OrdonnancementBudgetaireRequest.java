// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour ordonnancements budgétaires.
 */
public class OrdonnancementBudgetaireRequest {

    private Long entiteId;

    private Long exerciceBudgetaireId;

    private Long liquidationId;

    @Size(max = 50)
    private String numeroOrdonnancement;

    @NotNull(message = "Date ordonnancement est obligatoire")
    private LocalDate dateOrdonnancement;

    @NotNull(message = "Montant ordonnance est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantOrdonnance;

    private Long beneficiaireId;

    private Long modePaiementId;

    @Size(max = 150)
    private String reference;

    @Size(max = 30)
    private String statut;

    private Long ordonnePar;

    private Long approuvePar;

    private LocalDateTime dateApprobation;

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

    public Long getLiquidationId() {
        return liquidationId;
    }

    public void setLiquidationId(Long liquidationId) {
        this.liquidationId = liquidationId;
    }

    public String getNumeroOrdonnancement() {
        return numeroOrdonnancement;
    }

    public void setNumeroOrdonnancement(String numeroOrdonnancement) {
        this.numeroOrdonnancement = numeroOrdonnancement;
    }

    public LocalDate getDateOrdonnancement() {
        return dateOrdonnancement;
    }

    public void setDateOrdonnancement(LocalDate dateOrdonnancement) {
        this.dateOrdonnancement = dateOrdonnancement;
    }

    public BigDecimal getMontantOrdonnance() {
        return montantOrdonnance;
    }

    public void setMontantOrdonnance(BigDecimal montantOrdonnance) {
        this.montantOrdonnance = montantOrdonnance;
    }

    public Long getBeneficiaireId() {
        return beneficiaireId;
    }

    public void setBeneficiaireId(Long beneficiaireId) {
        this.beneficiaireId = beneficiaireId;
    }

    public Long getModePaiementId() {
        return modePaiementId;
    }

    public void setModePaiementId(Long modePaiementId) {
        this.modePaiementId = modePaiementId;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getOrdonnePar() {
        return ordonnePar;
    }

    public void setOrdonnePar(Long ordonnePar) {
        this.ordonnePar = ordonnePar;
    }

    public Long getApprouvePar() {
        return approuvePar;
    }

    public void setApprouvePar(Long approuvePar) {
        this.approuvePar = approuvePar;
    }

    public LocalDateTime getDateApprobation() {
        return dateApprobation;
    }

    public void setDateApprobation(LocalDateTime dateApprobation) {
        this.dateApprobation = dateApprobation;
    }
}
