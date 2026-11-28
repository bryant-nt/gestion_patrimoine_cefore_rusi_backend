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
 * Plans amortissement — table `plans_amortissement`.
 */
@Entity
@Table(name = "plans_amortissement")
public class PlanAmortissement extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "immobilisation_id", nullable = false)
    private Long immobilisationId;

    @Column(name = "exercice_comptable_id", nullable = false)
    private Long exerciceComptableId;

    @Column(name = "code_plan", nullable = false)
    private String codePlan;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "methode_amortissement", nullable = false)
    private String methodeAmortissement;

    @Column(name = "base_amortissable", nullable = false)
    private BigDecimal baseAmortissable;

    @Column(name = "valeur_residuelle", nullable = false)
    private BigDecimal valeurResiduelle = BigDecimal.ZERO;

    @Column(name = "duree_mois", nullable = false)
    private Integer dureeMois;

    @Column(name = "taux_annuel")
    private BigDecimal tauxAnnuel;

    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;

    @Column(name = "date_fin_prevue")
    private LocalDate dateFinPrevue;

    @Column(name = "periodicite")
    private String periodicite = "MENSUELLE";

    @Column(name = "montant_amortissement_previsionnel", nullable = false)
    private BigDecimal montantAmortissementPrevisionnel = BigDecimal.ZERO;

    @Column(name = "statut", nullable = false)
    private String statut = "ACTIF";

    @Column(name = "cree_par", nullable = false)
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
