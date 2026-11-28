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
 * Immobilisations — table `immobilisations`.
 */
@Entity
@Table(name = "immobilisations")
public class Immobilisation extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "categorie_immobilisation_id", nullable = false)
    private Long categorieImmobilisationId;

    @Column(name = "exercice_comptable_id", nullable = false)
    private Long exerciceComptableId;

    @Column(name = "compte_comptable_id")
    private Long compteComptableId;

    @Column(name = "compte_amortissement_id")
    private Long compteAmortissementId;

    @Column(name = "compte_dotations_id")
    private Long compteDotationsId;

    @Column(name = "code_immobilisation", nullable = false)
    private String codeImmobilisation;

    @Column(name = "numero_inventaire")
    private String numeroInventaire;

    @Column(name = "designation", nullable = false)
    private String designation;

    @Column(name = "description")
    private String description;

    @Column(name = "numero_serie")
    private String numeroSerie;

    @Column(name = "marque")
    private String marque;

    @Column(name = "modele")
    private String modele;

    @Column(name = "fournisseur_id")
    private Long fournisseurId;

    @Column(name = "facture_fournisseur_id")
    private Long factureFournisseurId;

    @Column(name = "date_acquisition", nullable = false)
    private LocalDate dateAcquisition;

    @Column(name = "date_mise_service")
    private LocalDate dateMiseService;

    @Column(name = "date_debut_amortissement")
    private LocalDate dateDebutAmortissement;

    @Column(name = "valeur_acquisition", nullable = false)
    private BigDecimal valeurAcquisition;

    @Column(name = "valeur_residuelle", nullable = false)
    private BigDecimal valeurResiduelle = BigDecimal.ZERO;

    @Column(name = "valeur_comptable_nette", nullable = false)
    private BigDecimal valeurComptableNette = BigDecimal.ZERO;

    @Column(name = "devise_id", nullable = false)
    private Long deviseId;

    @Column(name = "duree_amortissement")
    private Integer dureeAmortissement;

    @Column(name = "methode_amortissement")
    private String methodeAmortissement;

    @Column(name = "taux_amortissement")
    private BigDecimal tauxAmortissement;

    @Column(name = "etat_bien")
    private String etatBien;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    @Column(name = "observation")
    private String observation;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getCategorieImmobilisationId() {
        return categorieImmobilisationId;
    }

    public void setCategorieImmobilisationId(Long categorieImmobilisationId) {
        this.categorieImmobilisationId = categorieImmobilisationId;
    }

    public Long getExerciceComptableId() {
        return exerciceComptableId;
    }

    public void setExerciceComptableId(Long exerciceComptableId) {
        this.exerciceComptableId = exerciceComptableId;
    }

    public Long getCompteComptableId() {
        return compteComptableId;
    }

    public void setCompteComptableId(Long compteComptableId) {
        this.compteComptableId = compteComptableId;
    }

    public Long getCompteAmortissementId() {
        return compteAmortissementId;
    }

    public void setCompteAmortissementId(Long compteAmortissementId) {
        this.compteAmortissementId = compteAmortissementId;
    }

    public Long getCompteDotationsId() {
        return compteDotationsId;
    }

    public void setCompteDotationsId(Long compteDotationsId) {
        this.compteDotationsId = compteDotationsId;
    }

    public String getCodeImmobilisation() {
        return codeImmobilisation;
    }

    public void setCodeImmobilisation(String codeImmobilisation) {
        this.codeImmobilisation = codeImmobilisation;
    }

    public String getNumeroInventaire() {
        return numeroInventaire;
    }

    public void setNumeroInventaire(String numeroInventaire) {
        this.numeroInventaire = numeroInventaire;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getNumeroSerie() {
        return numeroSerie;
    }

    public void setNumeroSerie(String numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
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

    public LocalDate getDateAcquisition() {
        return dateAcquisition;
    }

    public void setDateAcquisition(LocalDate dateAcquisition) {
        this.dateAcquisition = dateAcquisition;
    }

    public LocalDate getDateMiseService() {
        return dateMiseService;
    }

    public void setDateMiseService(LocalDate dateMiseService) {
        this.dateMiseService = dateMiseService;
    }

    public LocalDate getDateDebutAmortissement() {
        return dateDebutAmortissement;
    }

    public void setDateDebutAmortissement(LocalDate dateDebutAmortissement) {
        this.dateDebutAmortissement = dateDebutAmortissement;
    }

    public BigDecimal getValeurAcquisition() {
        return valeurAcquisition;
    }

    public void setValeurAcquisition(BigDecimal valeurAcquisition) {
        this.valeurAcquisition = valeurAcquisition;
    }

    public BigDecimal getValeurResiduelle() {
        return valeurResiduelle;
    }

    public void setValeurResiduelle(BigDecimal valeurResiduelle) {
        this.valeurResiduelle = valeurResiduelle;
    }

    public BigDecimal getValeurComptableNette() {
        return valeurComptableNette;
    }

    public void setValeurComptableNette(BigDecimal valeurComptableNette) {
        this.valeurComptableNette = valeurComptableNette;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public Integer getDureeAmortissement() {
        return dureeAmortissement;
    }

    public void setDureeAmortissement(Integer dureeAmortissement) {
        this.dureeAmortissement = dureeAmortissement;
    }

    public String getMethodeAmortissement() {
        return methodeAmortissement;
    }

    public void setMethodeAmortissement(String methodeAmortissement) {
        this.methodeAmortissement = methodeAmortissement;
    }

    public BigDecimal getTauxAmortissement() {
        return tauxAmortissement;
    }

    public void setTauxAmortissement(BigDecimal tauxAmortissement) {
        this.tauxAmortissement = tauxAmortissement;
    }

    public String getEtatBien() {
        return etatBien;
    }

    public void setEtatBien(String etatBien) {
        this.etatBien = etatBien;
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
