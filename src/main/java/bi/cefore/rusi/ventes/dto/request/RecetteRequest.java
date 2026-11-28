// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour recettes.
 */
public class RecetteRequest {

    private Long entiteId;

    private Long exerciceBudgetaireId;

    private Long exerciceComptableId;

    private Long clientId;

    private Long factureClientId;

    private Long encaissementClientId;

    private Long ligneBudgetaireId;

    @Size(max = 50)
    private String numeroRecette;

    @NotNull(message = "Date recette est obligatoire")
    private LocalDate dateRecette;

    @NotBlank(message = "Nature recette est obligatoire")
    @Size(max = 100)
    private String natureRecette;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 255)
    private String libelle;

    @NotNull(message = "Montant est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montant;

    @NotNull(message = "Devise est obligatoire")
    private Long deviseId;

    private Long compteComptableId;

    @Size(max = 30)
    private String statut;

    private Long saisiPar;

    private Long validePar;

    private LocalDateTime dateValidation;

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

    public Long getExerciceComptableId() {
        return exerciceComptableId;
    }

    public void setExerciceComptableId(Long exerciceComptableId) {
        this.exerciceComptableId = exerciceComptableId;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public Long getFactureClientId() {
        return factureClientId;
    }

    public void setFactureClientId(Long factureClientId) {
        this.factureClientId = factureClientId;
    }

    public Long getEncaissementClientId() {
        return encaissementClientId;
    }

    public void setEncaissementClientId(Long encaissementClientId) {
        this.encaissementClientId = encaissementClientId;
    }

    public Long getLigneBudgetaireId() {
        return ligneBudgetaireId;
    }

    public void setLigneBudgetaireId(Long ligneBudgetaireId) {
        this.ligneBudgetaireId = ligneBudgetaireId;
    }

    public String getNumeroRecette() {
        return numeroRecette;
    }

    public void setNumeroRecette(String numeroRecette) {
        this.numeroRecette = numeroRecette;
    }

    public LocalDate getDateRecette() {
        return dateRecette;
    }

    public void setDateRecette(LocalDate dateRecette) {
        this.dateRecette = dateRecette;
    }

    public String getNatureRecette() {
        return natureRecette;
    }

    public void setNatureRecette(String natureRecette) {
        this.natureRecette = natureRecette;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public void setMontant(BigDecimal montant) {
        this.montant = montant;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public Long getCompteComptableId() {
        return compteComptableId;
    }

    public void setCompteComptableId(Long compteComptableId) {
        this.compteComptableId = compteComptableId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getSaisiPar() {
        return saisiPar;
    }

    public void setSaisiPar(Long saisiPar) {
        this.saisiPar = saisiPar;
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
