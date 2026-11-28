// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour réallocations budgétaires.
 */
public class ReallocationBudgetaireResponse {

    private Long id;
    private Long budgetId;
    private Long ligneSourceId;
    private Long ligneDestinationId;
    private String numeroReallocation;
    private LocalDate dateReallocation;
    private BigDecimal montant;
    private String motif;
    private String statut;
    private Long demandePar;
    private Long approuvePar;
    private LocalDateTime dateApprobation;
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
