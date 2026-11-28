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
 * Réallocations budgétaires — table `reallocations_budgetaires`.
 */
@Entity
@Table(name = "reallocations_budgetaires")
public class ReallocationBudgetaire extends BaseEntity {

    @Column(name = "budget_id")
    private Long budgetId;

    @Column(name = "ligne_source_id")
    private Long ligneSourceId;

    @Column(name = "ligne_destination_id")
    private Long ligneDestinationId;

    @Column(name = "numero_reallocation", nullable = false)
    private String numeroReallocation;

    @Column(name = "date_reallocation", nullable = false)
    private LocalDate dateReallocation;

    @Column(name = "montant", nullable = false)
    private BigDecimal montant;

    @Column(name = "motif", nullable = false)
    private String motif;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    @Column(name = "demande_par")
    private Long demandePar;

    @Column(name = "approuve_par")
    private Long approuvePar;

    @Column(name = "date_approbation")
    private LocalDateTime dateApprobation;

    public Long getBudgetId() {
        return budgetId;
    }

    public void setBudgetId(Long budgetId) {
        this.budgetId = budgetId;
    }

    public Long getLigneSourceId() {
        return ligneSourceId;
    }

    public void setLigneSourceId(Long ligneSourceId) {
        this.ligneSourceId = ligneSourceId;
    }

    public Long getLigneDestinationId() {
        return ligneDestinationId;
    }

    public void setLigneDestinationId(Long ligneDestinationId) {
        this.ligneDestinationId = ligneDestinationId;
    }

    public String getNumeroReallocation() {
        return numeroReallocation;
    }

    public void setNumeroReallocation(String numeroReallocation) {
        this.numeroReallocation = numeroReallocation;
    }

    public LocalDate getDateReallocation() {
        return dateReallocation;
    }

    public void setDateReallocation(LocalDate dateReallocation) {
        this.dateReallocation = dateReallocation;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public void setMontant(BigDecimal montant) {
        this.montant = montant;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getDemandePar() {
        return demandePar;
    }

    public void setDemandePar(Long demandePar) {
        this.demandePar = demandePar;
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
