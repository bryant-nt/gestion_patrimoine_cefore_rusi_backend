// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour factures clients.
 */
public class FactureClientRequest {

    private Long entiteId;

    private Long exerciceComptableId;

    private Long exerciceBudgetaireId;

    @NotNull(message = "Client est obligatoire")
    private Long clientId;

    private Long commandeClientId;

    @Size(max = 100)
    private String numeroFacture;

    @NotNull(message = "Date facture est obligatoire")
    private LocalDate dateFacture;

    private LocalDate dateEcheance;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantHt;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantTaxes;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantRemise;

    @NotNull(message = "Montant ttc est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantTtc;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantEncaisse;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantRestant;

    @NotNull(message = "Devise est obligatoire")
    private Long deviseId;

    @Size(max = 100)
    private String referenceExterne;

    @Size(max = 500)
    private String fichierFacture;

    @Size(max = 30)
    private String statut;

    private Long emisPar;

    private Long validePar;

    private LocalDateTime dateValidation;

    private String observation;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getExerciceComptableId() {
        return exerciceComptableId;
    }

    public void setExerciceComptableId(Long exerciceComptableId) {
        this.exerciceComptableId = exerciceComptableId;
    }

    public Long getExerciceBudgetaireId() {
        return exerciceBudgetaireId;
    }

    public void setExerciceBudgetaireId(Long exerciceBudgetaireId) {
        this.exerciceBudgetaireId = exerciceBudgetaireId;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public Long getCommandeClientId() {
        return commandeClientId;
    }

    public void setCommandeClientId(Long commandeClientId) {
        this.commandeClientId = commandeClientId;
    }

    public String getNumeroFacture() {
        return numeroFacture;
    }

    public void setNumeroFacture(String numeroFacture) {
        this.numeroFacture = numeroFacture;
    }

    public LocalDate getDateFacture() {
        return dateFacture;
    }

    public void setDateFacture(LocalDate dateFacture) {
        this.dateFacture = dateFacture;
    }

    public LocalDate getDateEcheance() {
        return dateEcheance;
    }

    public void setDateEcheance(LocalDate dateEcheance) {
        this.dateEcheance = dateEcheance;
    }

    public BigDecimal getMontantHt() {
        return montantHt;
    }

    public void setMontantHt(BigDecimal montantHt) {
        this.montantHt = montantHt;
    }

    public BigDecimal getMontantTaxes() {
        return montantTaxes;
    }

    public void setMontantTaxes(BigDecimal montantTaxes) {
        this.montantTaxes = montantTaxes;
    }

    public BigDecimal getMontantRemise() {
        return montantRemise;
    }

    public void setMontantRemise(BigDecimal montantRemise) {
        this.montantRemise = montantRemise;
    }

    public BigDecimal getMontantTtc() {
        return montantTtc;
    }

    public void setMontantTtc(BigDecimal montantTtc) {
        this.montantTtc = montantTtc;
    }

    public BigDecimal getMontantEncaisse() {
        return montantEncaisse;
    }

    public void setMontantEncaisse(BigDecimal montantEncaisse) {
        this.montantEncaisse = montantEncaisse;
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

    public String getReferenceExterne() {
        return referenceExterne;
    }

    public void setReferenceExterne(String referenceExterne) {
        this.referenceExterne = referenceExterne;
    }

    public String getFichierFacture() {
        return fichierFacture;
    }

    public void setFichierFacture(String fichierFacture) {
        this.fichierFacture = fichierFacture;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getEmisPar() {
        return emisPar;
    }

    public void setEmisPar(Long emisPar) {
        this.emisPar = emisPar;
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
