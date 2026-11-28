// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour immobilisations.
 */
public class ImmobilisationResponse {

    private Long id;
    private Long entiteId;
    private Long categorieImmobilisationId;
    private Long exerciceComptableId;
    private Long compteComptableId;
    private Long compteAmortissementId;
    private Long compteDotationsId;
    private String codeImmobilisation;
    private String numeroInventaire;
    private String designation;
    private String description;
    private String numeroSerie;
    private String marque;
    private String modele;
    private Long fournisseurId;
    private Long factureFournisseurId;
    private LocalDate dateAcquisition;
    private LocalDate dateMiseService;
    private LocalDate dateDebutAmortissement;
    private BigDecimal valeurAcquisition;
    private BigDecimal valeurResiduelle;
    private BigDecimal valeurComptableNette;
    private Long deviseId;
    private Integer dureeAmortissement;
    private String methodeAmortissement;
    private BigDecimal tauxAmortissement;
    private String etatBien;
    private String statut;
    private String observation;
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
