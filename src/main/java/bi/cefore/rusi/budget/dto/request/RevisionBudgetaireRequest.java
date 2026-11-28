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
 * Données reçues du frontend pour révisions budgétaires.
 */
public class RevisionBudgetaireRequest {

    private Long budgetId;

    @NotNull(message = "Numero revision est obligatoire")
    private Integer numeroRevision;

    @NotNull(message = "Date revision est obligatoire")
    private LocalDate dateRevision;

    @NotNull(message = "Ancienne version est obligatoire")
    private Integer ancienneVersion;

    @NotNull(message = "Nouvelle version est obligatoire")
    private Integer nouvelleVersion;

    @NotNull(message = "Montant avant est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantAvant;

    @NotNull(message = "Montant apres est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantApres;

    @NotBlank(message = "Motif est obligatoire")
    private String motif;

    @Size(max = 30)
    private String statut;

    private Long demandePar;

    private Long approuvePar;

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
