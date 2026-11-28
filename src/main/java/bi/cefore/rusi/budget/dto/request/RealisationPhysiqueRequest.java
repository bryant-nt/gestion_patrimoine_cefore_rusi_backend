// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour réalisations physiques.
 */
public class RealisationPhysiqueRequest {

    private Long entiteId;

    private Long activitePtbaId;

    private Long exerciceBudgetaireId;

    @NotNull(message = "Date realisation est obligatoire")
    private LocalDate dateRealisation;

    private BigDecimal valeurPrevue;

    @NotNull(message = "Valeur realisee est obligatoire")
    private BigDecimal valeurRealisee;

    private Long uniteMesureId;

    private BigDecimal tauxRealisation;

    private String observations;

    private Long justificatifDocumentId;

    private Long declarePar;

    private Long validePar;

    @Size(max = 30)
    private String statut;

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
