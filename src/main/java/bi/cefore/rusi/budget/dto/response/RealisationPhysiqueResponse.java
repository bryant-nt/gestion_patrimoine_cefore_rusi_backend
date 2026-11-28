// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour réalisations physiques.
 */
public class RealisationPhysiqueResponse {

    private Long id;
    private Long entiteId;
    private Long activitePtbaId;
    private Long exerciceBudgetaireId;
    private LocalDate dateRealisation;
    private BigDecimal valeurPrevue;
    private BigDecimal valeurRealisee;
    private Long uniteMesureId;
    private BigDecimal tauxRealisation;
    private String observations;
    private Long justificatifDocumentId;
    private Long declarePar;
    private Long validePar;
    private String statut;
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
