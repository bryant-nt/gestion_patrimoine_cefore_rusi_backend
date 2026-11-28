// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Recettes — table `recettes`.
 */
@Entity
@Table(name = "recettes")
public class Recette extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "exercice_budgetaire_id", nullable = false)
    private Long exerciceBudgetaireId;

    @Column(name = "exercice_comptable_id", nullable = false)
    private Long exerciceComptableId;

    @Column(name = "client_id")
    private Long clientId;

    @Column(name = "facture_client_id")
    private Long factureClientId;

    @Column(name = "encaissement_client_id")
    private Long encaissementClientId;

    @Column(name = "ligne_budgetaire_id")
    private Long ligneBudgetaireId;

    @Column(name = "numero_recette", nullable = false)
    private String numeroRecette;

    @Column(name = "date_recette", nullable = false)
    private LocalDate dateRecette;

    @Column(name = "nature_recette", nullable = false)
    private String natureRecette;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "montant", nullable = false)
    private BigDecimal montant;

    @Column(name = "devise_id", nullable = false)
    private Long deviseId;

    @Column(name = "compte_comptable_id")
    private Long compteComptableId;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    @Column(name = "saisi_par", nullable = false)
    private Long saisiPar;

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
