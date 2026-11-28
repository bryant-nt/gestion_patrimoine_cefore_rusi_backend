// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour immobilisations.
 */
public class ImmobilisationRequest {

    private Long entiteId;

    @NotNull(message = "Catégorie immobilisation est obligatoire")
    private Long categorieImmobilisationId;

    private Long exerciceComptableId;

    private Long compteComptableId;

    private Long compteAmortissementId;

    private Long compteDotationsId;

    @NotBlank(message = "Code immobilisation est obligatoire")
    @Size(max = 50)
    private String codeImmobilisation;

    @Size(max = 100)
    private String numeroInventaire;

    @NotBlank(message = "Designation est obligatoire")
    @Size(max = 255)
    private String designation;

    private String description;

    @Size(max = 150)
    private String numeroSerie;

    @Size(max = 100)
    private String marque;

    @Size(max = 100)
    private String modele;

    private Long fournisseurId;

    private Long factureFournisseurId;

    @NotNull(message = "Date acquisition est obligatoire")
    private LocalDate dateAcquisition;

    private LocalDate dateMiseService;

    private LocalDate dateDebutAmortissement;

    @NotNull(message = "Valeur acquisition est obligatoire")
    private BigDecimal valeurAcquisition;

    private BigDecimal valeurResiduelle;

    private BigDecimal valeurComptableNette;

    @NotNull(message = "Devise est obligatoire")
    private Long deviseId;

    private Integer dureeAmortissement;

    @Size(max = 30)
    private String methodeAmortissement;

    private BigDecimal tauxAmortissement;

    @Size(max = 50)
    private String etatBien;

    @Size(max = 30)
    private String statut;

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
