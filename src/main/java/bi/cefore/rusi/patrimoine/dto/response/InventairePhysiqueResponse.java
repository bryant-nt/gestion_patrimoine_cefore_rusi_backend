// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour inventaires physiques.
 */
public class InventairePhysiqueResponse {

    private Long id;
    private Long entiteId;
    private Long exerciceComptableId;
    private String numeroInventaire;
    private String libelle;
    private String typeInventaire;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private LocalDate dateReference;
    private Long responsableId;
    private Long controleurId;
    private String statut;
    private Integer totalBiensTheoriques;
    private Integer totalBiensConstates;
    private Integer totalBiensAbsents;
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

    public Long getExerciceComptableId() {
        return exerciceComptableId;
    }

    public void setExerciceComptableId(Long exerciceComptableId) {
        this.exerciceComptableId = exerciceComptableId;
    }

    public String getNumeroInventaire() {
        return numeroInventaire;
    }

    public void setNumeroInventaire(String numeroInventaire) {
        this.numeroInventaire = numeroInventaire;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getTypeInventaire() {
        return typeInventaire;
    }

    public void setTypeInventaire(String typeInventaire) {
        this.typeInventaire = typeInventaire;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public LocalDate getDateReference() {
        return dateReference;
    }

    public void setDateReference(LocalDate dateReference) {
        this.dateReference = dateReference;
    }

    public Long getResponsableId() {
        return responsableId;
    }

    public void setResponsableId(Long responsableId) {
        this.responsableId = responsableId;
    }

    public Long getControleurId() {
        return controleurId;
    }

    public void setControleurId(Long controleurId) {
        this.controleurId = controleurId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Integer getTotalBiensTheoriques() {
        return totalBiensTheoriques;
    }

    public void setTotalBiensTheoriques(Integer totalBiensTheoriques) {
        this.totalBiensTheoriques = totalBiensTheoriques;
    }

    public Integer getTotalBiensConstates() {
        return totalBiensConstates;
    }

    public void setTotalBiensConstates(Integer totalBiensConstates) {
        this.totalBiensConstates = totalBiensConstates;
    }

    public Integer getTotalBiensAbsents() {
        return totalBiensAbsents;
    }

    public void setTotalBiensAbsents(Integer totalBiensAbsents) {
        this.totalBiensAbsents = totalBiensAbsents;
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
