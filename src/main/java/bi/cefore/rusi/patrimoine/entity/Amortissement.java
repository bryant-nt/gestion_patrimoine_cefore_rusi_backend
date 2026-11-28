// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Amortissements — table `amortissements`.
 */
@Entity
@Table(name = "amortissements")
public class Amortissement extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "immobilisation_id", nullable = false)
    private Long immobilisationId;

    @Column(name = "plan_amortissement_id", nullable = false)
    private Long planAmortissementId;

    @Column(name = "exercice_comptable_id")
    private Long exerciceComptableId;

    @Column(name = "periode_comptable_id")
    private Long periodeComptableId;

    @Column(name = "date_amortissement", nullable = false)
    private LocalDate dateAmortissement;

    @Column(name = "date_debut_periode", nullable = false)
    private LocalDate dateDebutPeriode;

    @Column(name = "date_fin_periode", nullable = false)
    private LocalDate dateFinPeriode;

    @Column(name = "base_amortissable", nullable = false)
    private BigDecimal baseAmortissable;

    @Column(name = "montant_periode", nullable = false)
    private BigDecimal montantPeriode;

    @Column(name = "cumul_amortissements", nullable = false)
    private BigDecimal cumulAmortissements;

    @Column(name = "valeur_comptable_nette", nullable = false)
    private BigDecimal valeurComptableNette;

    @Column(name = "devise_id", nullable = false)
    private Long deviseId;

    @Column(name = "piece_comptable_id")
    private Long pieceComptableId;

    @Column(name = "statut", nullable = false)
    private String statut = "ACTIF";

    @Column(name = "calcule_par", nullable = false)
    private Long calculePar;

    @Column(name = "valide_par")
    private Long validePar;

    @Column(name = "date_validation")
    private LocalDateTime dateValidation;

    @Column(name = "observation")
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
