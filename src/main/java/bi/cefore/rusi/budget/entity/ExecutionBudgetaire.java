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
 * Exécutions budgétaires — table `executions_budgetaires`.
 */
@Entity
@Table(name = "executions_budgetaires")
public class ExecutionBudgetaire extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "exercice_budgetaire_id")
    private Long exerciceBudgetaireId;

    @Column(name = "ligne_budgetaire_id")
    private Long ligneBudgetaireId;

    @Column(name = "date_situation", nullable = false)
    private LocalDate dateSituation;

    @Column(name = "montant_initial", nullable = false)
    private BigDecimal montantInitial;

    @Column(name = "montant_revise", nullable = false)
    private BigDecimal montantRevise;

    @Column(name = "montant_engage", nullable = false)
    private BigDecimal montantEngage;

    @Column(name = "montant_liquide", nullable = false)
    private BigDecimal montantLiquide;

    @Column(name = "montant_ordonnance", nullable = false)
    private BigDecimal montantOrdonnance;

    @Column(name = "montant_paye", nullable = false)
    private BigDecimal montantPaye;

    @Column(name = "credit_disponible", nullable = false)
    private BigDecimal creditDisponible;

    @Column(name = "taux_execution")
    private BigDecimal tauxExecution;

    @Column(name = "calcule_le", nullable = false)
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
