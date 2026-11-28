// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour inventaires physiques.
 */
public class InventairePhysiqueRequest {

    private Long entiteId;

    private Long exerciceComptableId;

    @Size(max = 50)
    private String numeroInventaire;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 255)
    private String libelle;

    @NotBlank(message = "Type inventaire est obligatoire")
    @Size(max = 50)
    private String typeInventaire;

    @NotNull(message = "Date debut est obligatoire")
    private LocalDate dateDebut;

    private LocalDate dateFin;

    @NotNull(message = "Date reference est obligatoire")
    private LocalDate dateReference;

    @NotNull(message = "Responsable est obligatoire")
    private Long responsableId;

    private Long controleurId;

    @Size(max = 30)
    private String statut;

    private Integer totalBiensTheoriques;

    private Integer totalBiensConstates;

    private Integer totalBiensAbsents;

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
}
