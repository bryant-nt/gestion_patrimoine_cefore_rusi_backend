// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour exécutions budgétaires.
 */
public class ExecutionBudgetaireRequest {

    private Long entiteId;

    private Long exerciceBudgetaireId;

    private Long ligneBudgetaireId;

    @NotNull(message = "Date situation est obligatoire")
    private LocalDate dateSituation;

    @NotNull(message = "Montant initial est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantInitial;

    @NotNull(message = "Montant revise est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantRevise;

    @NotNull(message = "Montant engage est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantEngage;

    @NotNull(message = "Montant liquide est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantLiquide;

    @NotNull(message = "Montant ordonnance est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantOrdonnance;

    @NotNull(message = "Montant paye est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantPaye;

    @NotNull(message = "Credit disponible est obligatoire")
    private BigDecimal creditDisponible;

    private BigDecimal tauxExecution;

    private LocalDateTime calculeLe;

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

    public Long getLigneBudgetaireId() {
        return ligneBudgetaireId;
    }

    public void setLigneBudgetaireId(Long ligneBudgetaireId) {
        this.ligneBudgetaireId = ligneBudgetaireId;
    }

    public LocalDate getDateSituation() {
        return dateSituation;
    }

    public void setDateSituation(LocalDate dateSituation) {
        this.dateSituation = dateSituation;
    }

    public BigDecimal getMontantInitial() {
        return montantInitial;
    }

    public void setMontantInitial(BigDecimal montantInitial) {
        this.montantInitial = montantInitial;
    }

    public BigDecimal getMontantRevise() {
        return montantRevise;
    }

    public void setMontantRevise(BigDecimal montantRevise) {
        this.montantRevise = montantRevise;
    }

    public BigDecimal getMontantEngage() {
        return montantEngage;
    }

    public void setMontantEngage(BigDecimal montantEngage) {
        this.montantEngage = montantEngage;
    }

    public BigDecimal getMontantLiquide() {
        return montantLiquide;
    }

    public void setMontantLiquide(BigDecimal montantLiquide) {
        this.montantLiquide = montantLiquide;
    }

    public BigDecimal getMontantOrdonnance() {
        return montantOrdonnance;
    }

    public void setMontantOrdonnance(BigDecimal montantOrdonnance) {
        this.montantOrdonnance = montantOrdonnance;
    }

    public BigDecimal getMontantPaye() {
        return montantPaye;
    }

    public void setMontantPaye(BigDecimal montantPaye) {
        this.montantPaye = montantPaye;
    }

    public BigDecimal getCreditDisponible() {
        return creditDisponible;
    }

    public void setCreditDisponible(BigDecimal creditDisponible) {
        this.creditDisponible = creditDisponible;
    }

    public BigDecimal getTauxExecution() {
        return tauxExecution;
    }

    public void setTauxExecution(BigDecimal tauxExecution) {
        this.tauxExecution = tauxExecution;
    }

    public LocalDateTime getCalculeLe() {
        return calculeLe;
    }

    public void setCalculeLe(LocalDateTime calculeLe) {
        this.calculeLe = calculeLe;
    }
}
