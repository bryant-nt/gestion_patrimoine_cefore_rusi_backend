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
 * Réalisations physiques — table `realisations_physiques`.
 */
@Entity
@Table(name = "realisations_physiques")
public class RealisationPhysique extends BaseEntity {

    @Column(name = "entite_id")
    private Long entiteId;

    @Column(name = "activite_ptba_id")
    private Long activitePtbaId;

    @Column(name = "exercice_budgetaire_id")
    private Long exerciceBudgetaireId;

    @Column(name = "date_realisation", nullable = false)
    private LocalDate dateRealisation;

    @Column(name = "valeur_prevue")
    private BigDecimal valeurPrevue;

    @Column(name = "valeur_realisee", nullable = false)
    private BigDecimal valeurRealisee;

    @Column(name = "unite_mesure_id")
    private Long uniteMesureId;

    @Column(name = "taux_realisation")
    private BigDecimal tauxRealisation;

    @Column(name = "observations")
    private String observations;

    @Column(name = "justificatif_document_id")
    private Long justificatifDocumentId;

    @Column(name = "declare_par")
    private Long declarePar;

    @Column(name = "valide_par")
    private Long validePar;

    @Column(name = "statut", nullable = false)
    private String statut = "ACTIF";

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getActivitePtbaId() {
        return activitePtbaId;
    }

    public void setActivitePtbaId(Long activitePtbaId) {
        this.activitePtbaId = activitePtbaId;
    }

    public Long getExerciceBudgetaireId() {
        return exerciceBudgetaireId;
    }

    public void setExerciceBudgetaireId(Long exerciceBudgetaireId) {
        this.exerciceBudgetaireId = exerciceBudgetaireId;
    }

    public LocalDate getDateRealisation() {
        return dateRealisation;
    }

    public void setDateRealisation(LocalDate dateRealisation) {
        this.dateRealisation = dateRealisation;
    }

    public BigDecimal getValeurPrevue() {
        return valeurPrevue;
    }

    public void setValeurPrevue(BigDecimal valeurPrevue) {
        this.valeurPrevue = valeurPrevue;
    }

    public BigDecimal getValeurRealisee() {
        return valeurRealisee;
    }

    public void setValeurRealisee(BigDecimal valeurRealisee) {
        this.valeurRealisee = valeurRealisee;
    }

    public Long getUniteMesureId() {
        return uniteMesureId;
    }

    public void setUniteMesureId(Long uniteMesureId) {
        this.uniteMesureId = uniteMesureId;
    }

    public BigDecimal getTauxRealisation() {
        return tauxRealisation;
    }

    public void setTauxRealisation(BigDecimal tauxRealisation) {
        this.tauxRealisation = tauxRealisation;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }

    public Long getJustificatifDocumentId() {
        return justificatifDocumentId;
    }

    public void setJustificatifDocumentId(Long justificatifDocumentId) {
        this.justificatifDocumentId = justificatifDocumentId;
    }

    public Long getDeclarePar() {
        return declarePar;
    }

    public void setDeclarePar(Long declarePar) {
        this.declarePar = declarePar;
    }

    public Long getValidePar() {
        return validePar;
    }

    public void setValidePar(Long validePar) {
        this.validePar = validePar;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
