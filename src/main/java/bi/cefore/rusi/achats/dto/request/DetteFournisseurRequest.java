// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour dettes fournisseurs.
 */
public class DetteFournisseurRequest {

    private Long entiteId;

    private Long exerciceBudgetaireId;

    @NotNull(message = "Fournisseur est obligatoire")
    private Long fournisseurId;

    @NotNull(message = "Facture fournisseur est obligatoire")
    private Long factureFournisseurId;

    @Size(max = 50)
    private String numeroDette;

    @NotNull(message = "Date constatation est obligatoire")
    private LocalDate dateConstatation;

    @NotNull(message = "Date echeance est obligatoire")
    private LocalDate dateEcheance;

    @NotNull(message = "Montant initial est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantInitial;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantRegle;

    @NotNull(message = "Montant restant est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantRestant;

    @NotNull(message = "Devise est obligatoire")
    private Long deviseId;

    @Size(max = 30)
    private String statut;

    private LocalDate derniereDateReglement;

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

    public Long getFournisseurId() {
        return fournisseurId;
    }

    public void setFournisseurId(Long fournisseurId) {
        this.fournisseurId = fournisseurId;
    }

    public Long getFactureFournisseurId() {
        return factureFournisseurId;
    }

    public void setFactureFournisseurId(Long factureFournisseurId) {
        this.factureFournisseurId = factureFournisseurId;
    }

    public String getNumeroDette() {
        return numeroDette;
    }

    public void setNumeroDette(String numeroDette) {
        this.numeroDette = numeroDette;
    }

    public LocalDate getDateConstatation() {
        return dateConstatation;
    }

    public void setDateConstatation(LocalDate dateConstatation) {
        this.dateConstatation = dateConstatation;
    }

    public LocalDate getDateEcheance() {
        return dateEcheance;
    }

    public void setDateEcheance(LocalDate dateEcheance) {
        this.dateEcheance = dateEcheance;
    }

    public BigDecimal getMontantInitial() {
        return montantInitial;
    }

    public void setMontantInitial(BigDecimal montantInitial) {
        this.montantInitial = montantInitial;
    }

    public BigDecimal getMontantRegle() {
        return montantRegle;
    }

    public void setMontantRegle(BigDecimal montantRegle) {
        this.montantRegle = montantRegle;
    }

    public BigDecimal getMontantRestant() {
        return montantRestant;
    }

    public void setMontantRestant(BigDecimal montantRestant) {
        this.montantRestant = montantRestant;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public LocalDate getDerniereDateReglement() {
        return derniereDateReglement;
    }

    public void setDerniereDateReglement(LocalDate derniereDateReglement) {
        this.derniereDateReglement = derniereDateReglement;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}
