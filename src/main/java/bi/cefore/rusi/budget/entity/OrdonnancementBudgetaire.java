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
 * Ordonnancements budgétaires — table `ordonnancements_budgetaires`.
 */
@Entity
@Table(name = "ordonnancements_budgetaires")
public class OrdonnancementBudgetaire extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "exercice_budgetaire_id", nullable = false)
    private Long exerciceBudgetaireId;

    @Column(name = "liquidation_id")
    private Long liquidationId;

    @Column(name = "numero_ordonnancement", nullable = false)
    private String numeroOrdonnancement;

    @Column(name = "date_ordonnancement", nullable = false)
    private LocalDate dateOrdonnancement;

    @Column(name = "montant_ordonnance", nullable = false)
    private BigDecimal montantOrdonnance;

    @Column(name = "beneficiaire_id")
    private Long beneficiaireId;

    @Column(name = "mode_paiement_id")
    private Long modePaiementId;

    @Column(name = "reference")
    private String reference;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    @Column(name = "ordonne_par")
    private Long ordonnePar;

    @Column(name = "approuve_par")
    private Long approuvePar;

    @Column(name = "date_approbation")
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
