// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour emprunts échéances.
 */
public class EmpruntEcheanceRequest {

    private Long entiteId;

    @NotNull(message = "Source financement est obligatoire")
    private Long sourceFinancementId;

    private Long projetPrevisionId;

    @NotBlank(message = "Reference emprunt est obligatoire")
    @Size(max = 100)
    private String referenceEmprunt;

    @NotNull(message = "Numero echeance est obligatoire")
    private Integer numeroEcheance;

    @NotNull(message = "Date echeance est obligatoire")
    private LocalDate dateEcheance;

    @NotNull(message = "Capital initial est obligatoire")
    private BigDecimal capitalInitial;

    @NotNull(message = "Capital à rembourser est obligatoire")
    private BigDecimal capitalARembourser;

    private BigDecimal interetsAPayer;

    private BigDecimal frais;

    @NotNull(message = "Montant total est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantTotal;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantPaye;

    private BigDecimal soldeRestant;

    @NotNull(message = "Devise est obligatoire")
    private Long deviseId;

    private LocalDate datePaiement;

    @Size(max = 30)
    private String statut;

    private String observation;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getSourceFinancementId() {
        return sourceFinancementId;
    }

    public void setSourceFinancementId(Long sourceFinancementId) {
        this.sourceFinancementId = sourceFinancementId;
    }

    public Long getProjetPrevisionId() {
        return projetPrevisionId;
    }

    public void setProjetPrevisionId(Long projetPrevisionId) {
        this.projetPrevisionId = projetPrevisionId;
    }

    public String getReferenceEmprunt() {
        return referenceEmprunt;
    }

    public void setReferenceEmprunt(String referenceEmprunt) {
        this.referenceEmprunt = referenceEmprunt;
    }

    public Integer getNumeroEcheance() {
        return numeroEcheance;
    }

    public void setNumeroEcheance(Integer numeroEcheance) {
        this.numeroEcheance = numeroEcheance;
    }

    public LocalDate getDateEcheance() {
        return dateEcheance;
    }

    public void setDateEcheance(LocalDate dateEcheance) {
        this.dateEcheance = dateEcheance;
    }

    public BigDecimal getCapitalInitial() {
        return capitalInitial;
    }

    public void setCapitalInitial(BigDecimal capitalInitial) {
        this.capitalInitial = capitalInitial;
    }

    public BigDecimal getCapitalARembourser() {
        return capitalARembourser;
    }

    public void setCapitalARembourser(BigDecimal capitalARembourser) {
        this.capitalARembourser = capitalARembourser;
    }

    public BigDecimal getInteretsAPayer() {
        return interetsAPayer;
    }

    public void setInteretsAPayer(BigDecimal interetsAPayer) {
        this.interetsAPayer = interetsAPayer;
    }

    public BigDecimal getFrais() {
        return frais;
    }

    public void setFrais(BigDecimal frais) {
        this.frais = frais;
    }

    public BigDecimal getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(BigDecimal montantTotal) {
        this.montantTotal = montantTotal;
    }

    public BigDecimal getMontantPaye() {
        return montantPaye;
    }

    public void setMontantPaye(BigDecimal montantPaye) {
        this.montantPaye = montantPaye;
    }

    public BigDecimal getSoldeRestant() {
        return soldeRestant;
    }

    public void setSoldeRestant(BigDecimal soldeRestant) {
        this.soldeRestant = soldeRestant;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public LocalDate getDatePaiement() {
        return datePaiement;
    }

    public void setDatePaiement(LocalDate datePaiement) {
        this.datePaiement = datePaiement;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}
