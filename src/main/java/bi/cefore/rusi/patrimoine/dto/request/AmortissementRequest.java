// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour amortissements.
 */
public class AmortissementRequest {

    private Long entiteId;

    @NotNull(message = "Immobilisation est obligatoire")
    private Long immobilisationId;

    @NotNull(message = "Plan amortissement est obligatoire")
    private Long planAmortissementId;

    private Long exerciceComptableId;

    private Long periodeComptableId;

    @NotNull(message = "Date amortissement est obligatoire")
    private LocalDate dateAmortissement;

    @NotNull(message = "Date debut période est obligatoire")
    private LocalDate dateDebutPeriode;

    @NotNull(message = "Date fin période est obligatoire")
    private LocalDate dateFinPeriode;

    @NotNull(message = "Base amortissable est obligatoire")
    private BigDecimal baseAmortissable;

    @NotNull(message = "Montant période est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantPeriode;

    @NotNull(message = "Cumul amortissements est obligatoire")
    private BigDecimal cumulAmortissements;

    @NotNull(message = "Valeur comptable nette est obligatoire")
    private BigDecimal valeurComptableNette;

    @NotNull(message = "Devise est obligatoire")
    private Long deviseId;

    private Long pieceComptableId;

    @Size(max = 30)
    private String statut;

    private Long calculePar;

    private Long validePar;

    private LocalDateTime dateValidation;

    private String observation;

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

    public Long getPlanAmortissementId() {
        return planAmortissementId;
    }

    public void setPlanAmortissementId(Long planAmortissementId) {
        this.planAmortissementId = planAmortissementId;
    }

    public Long getExerciceComptableId() {
        return exerciceComptableId;
    }

    public void setExerciceComptableId(Long exerciceComptableId) {
        this.exerciceComptableId = exerciceComptableId;
    }

    public Long getPeriodeComptableId() {
        return periodeComptableId;
    }

    public void setPeriodeComptableId(Long periodeComptableId) {
        this.periodeComptableId = periodeComptableId;
    }

    public LocalDate getDateAmortissement() {
        return dateAmortissement;
    }

    public void setDateAmortissement(LocalDate dateAmortissement) {
        this.dateAmortissement = dateAmortissement;
    }

    public LocalDate getDateDebutPeriode() {
        return dateDebutPeriode;
    }

    public void setDateDebutPeriode(LocalDate dateDebutPeriode) {
        this.dateDebutPeriode = dateDebutPeriode;
    }

    public LocalDate getDateFinPeriode() {
        return dateFinPeriode;
    }

    public void setDateFinPeriode(LocalDate dateFinPeriode) {
        this.dateFinPeriode = dateFinPeriode;
    }

    public BigDecimal getBaseAmortissable() {
        return baseAmortissable;
    }

    public void setBaseAmortissable(BigDecimal baseAmortissable) {
        this.baseAmortissable = baseAmortissable;
    }

    public BigDecimal getMontantPeriode() {
        return montantPeriode;
    }

    public void setMontantPeriode(BigDecimal montantPeriode) {
        this.montantPeriode = montantPeriode;
    }

    public BigDecimal getCumulAmortissements() {
        return cumulAmortissements;
    }

    public void setCumulAmortissements(BigDecimal cumulAmortissements) {
        this.cumulAmortissements = cumulAmortissements;
    }

    public BigDecimal getValeurComptableNette() {
        return valeurComptableNette;
    }

    public void setValeurComptableNette(BigDecimal valeurComptableNette) {
        this.valeurComptableNette = valeurComptableNette;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public Long getPieceComptableId() {
        return pieceComptableId;
    }

    public void setPieceComptableId(Long pieceComptableId) {
        this.pieceComptableId = pieceComptableId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getCalculePar() {
        return calculePar;
    }

    public void setCalculePar(Long calculePar) {
        this.calculePar = calculePar;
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

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}
