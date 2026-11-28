// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour réquisitions stock.
 */
public class RequisitionStockRequest {

    private Long entiteId;

    private Long exerciceBudgetaireId;

    @NotNull(message = "Entrepot est obligatoire")
    private Long entrepotId;

    private Long serviceId;

    @Size(max = 50)
    private String numeroRequisition;

    @NotNull(message = "Date requisition est obligatoire")
    private LocalDate dateRequisition;

    private Long demandeurId;

    @NotBlank(message = "Motif est obligatoire")
    private String motif;

    @Size(max = 20)
    private String priorite;

    @Size(max = 30)
    private String statut;

    private Long validePar;

    private LocalDateTime dateValidation;

    private Long preparePar;

    private LocalDateTime datePreparation;

    private String observation;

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

    public Long getEntrepotId() {
        return entrepotId;
    }

    public void setEntrepotId(Long entrepotId) {
        this.entrepotId = entrepotId;
    }

    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
    }

    public String getNumeroRequisition() {
        return numeroRequisition;
    }

    public void setNumeroRequisition(String numeroRequisition) {
        this.numeroRequisition = numeroRequisition;
    }

    public LocalDate getDateRequisition() {
        return dateRequisition;
    }

    public void setDateRequisition(LocalDate dateRequisition) {
        this.dateRequisition = dateRequisition;
    }

    public Long getDemandeurId() {
        return demandeurId;
    }

    public void setDemandeurId(Long demandeurId) {
        this.demandeurId = demandeurId;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public String getPriorite() {
        return priorite;
    }

    public void setPriorite(String priorite) {
        this.priorite = priorite;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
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

    public Long getPreparePar() {
        return preparePar;
    }

    public void setPreparePar(Long preparePar) {
        this.preparePar = preparePar;
    }

    public LocalDateTime getDatePreparation() {
        return datePreparation;
    }

    public void setDatePreparation(LocalDateTime datePreparation) {
        this.datePreparation = datePreparation;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}
