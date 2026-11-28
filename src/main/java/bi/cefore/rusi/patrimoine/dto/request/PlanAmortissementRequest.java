// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour plans amortissement.
 */
public class PlanAmortissementRequest {

    private Long entiteId;

    @NotNull(message = "Immobilisation est obligatoire")
    private Long immobilisationId;

    private Long exerciceComptableId;

    @NotBlank(message = "Code plan est obligatoire")
    @Size(max = 50)
    private String codePlan;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 255)
    private String libelle;

    @NotBlank(message = "Methode amortissement est obligatoire")
    @Size(max = 30)
    private String methodeAmortissement;

    @NotNull(message = "Base amortissable est obligatoire")
    private BigDecimal baseAmortissable;

    private BigDecimal valeurResiduelle;

    @NotNull(message = "Duree mois est obligatoire")
    private Integer dureeMois;

    private BigDecimal tauxAnnuel;

    @NotNull(message = "Date debut est obligatoire")
    private LocalDate dateDebut;

    private LocalDate dateFinPrevue;

    @Size(max = 30)
    private String periodicite;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantAmortissementPrevisionnel;

    @Size(max = 30)
    private String statut;

    private Long creePar;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getImmobilisationId() {
        return immobilisationId;
    }

    public void setImmobilisationId(Long immobilisationId) {
        this.immobilisationId = immobilisationId;
    }

    public Long getExerciceComptableId() {
        return exerciceComptableId;
    }

    public void setExerciceComptableId(Long exerciceComptableId) {
        this.exerciceComptableId = exerciceComptableId;
    }

    public String getCodePlan() {
        return codePlan;
    }

    public void setCodePlan(String codePlan) {
        this.codePlan = codePlan;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getMethodeAmortissement() {
        return methodeAmortissement;
    }

    public void setMethodeAmortissement(String methodeAmortissement) {
        this.methodeAmortissement = methodeAmortissement;
    }

    public BigDecimal getBaseAmortissable() {
        return baseAmortissable;
    }

    public void setBaseAmortissable(BigDecimal baseAmortissable) {
        this.baseAmortissable = baseAmortissable;
    }

    public BigDecimal getValeurResiduelle() {
        return valeurResiduelle;
    }

    public void setValeurResiduelle(BigDecimal valeurResiduelle) {
        this.valeurResiduelle = valeurResiduelle;
    }

    public Integer getDureeMois() {
        return dureeMois;
    }

    public void setDureeMois(Integer dureeMois) {
        this.dureeMois = dureeMois;
    }

    public BigDecimal getTauxAnnuel() {
        return tauxAnnuel;
    }

    public void setTauxAnnuel(BigDecimal tauxAnnuel) {
        this.tauxAnnuel = tauxAnnuel;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFinPrevue() {
        return dateFinPrevue;
    }

    public void setDateFinPrevue(LocalDate dateFinPrevue) {
        this.dateFinPrevue = dateFinPrevue;
    }

    public String getPeriodicite() {
        return periodicite;
    }

    public void setPeriodicite(String periodicite) {
        this.periodicite = periodicite;
    }

    public BigDecimal getMontantAmortissementPrevisionnel() {
        return montantAmortissementPrevisionnel;
    }

    public void setMontantAmortissementPrevisionnel(BigDecimal montantAmortissementPrevisionnel) {
        this.montantAmortissementPrevisionnel = montantAmortissementPrevisionnel;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getCreePar() {
        return creePar;
    }

    public void setCreePar(Long creePar) {
        this.creePar = creePar;
    }
}
