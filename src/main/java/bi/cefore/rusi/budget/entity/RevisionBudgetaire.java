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
 * Révisions budgétaires — table `revisions_budgetaires`.
 */
@Entity
@Table(name = "revisions_budgetaires")
public class RevisionBudgetaire extends BaseEntity {

    @Column(name = "budget_id")
    private Long budgetId;

    @Column(name = "numero_revision", nullable = false)
    private Integer numeroRevision;

    @Column(name = "date_revision", nullable = false)
    private LocalDate dateRevision;

    @Column(name = "ancienne_version", nullable = false)
    private Integer ancienneVersion;

    @Column(name = "nouvelle_version", nullable = false)
    private Integer nouvelleVersion;

    @Column(name = "montant_avant", nullable = false)
    private BigDecimal montantAvant;

    @Column(name = "montant_apres", nullable = false)
    private BigDecimal montantApres;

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

    public Integer getNumeroRevision() {
        return numeroRevision;
    }

    public void setNumeroRevision(Integer numeroRevision) {
        this.numeroRevision = numeroRevision;
    }

    public LocalDate getDateRevision() {
        return dateRevision;
    }

    public void setDateRevision(LocalDate dateRevision) {
        this.dateRevision = dateRevision;
    }

    public Integer getAncienneVersion() {
        return ancienneVersion;
    }

    public void setAncienneVersion(Integer ancienneVersion) {
        this.ancienneVersion = ancienneVersion;
    }

    public Integer getNouvelleVersion() {
        return nouvelleVersion;
    }

    public void setNouvelleVersion(Integer nouvelleVersion) {
        this.nouvelleVersion = nouvelleVersion;
    }

    public BigDecimal getMontantAvant() {
        return montantAvant;
    }

    public void setMontantAvant(BigDecimal montantAvant) {
        this.montantAvant = montantAvant;
    }

    public BigDecimal getMontantApres() {
        return montantApres;
    }

    public void setMontantApres(BigDecimal montantApres) {
        this.montantApres = montantApres;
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
