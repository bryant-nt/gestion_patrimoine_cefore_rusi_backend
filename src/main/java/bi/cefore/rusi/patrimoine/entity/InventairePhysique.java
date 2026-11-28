// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Inventaires physiques — table `inventaires_physiques`.
 */
@Entity
@Table(name = "inventaires_physiques")
public class InventairePhysique extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "exercice_comptable_id", nullable = false)
    private Long exerciceComptableId;

    @Column(name = "numero_inventaire", nullable = false)
    private String numeroInventaire;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "type_inventaire", nullable = false)
    private String typeInventaire;

    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;

    @Column(name = "date_fin")
    private LocalDate dateFin;

    @Column(name = "date_reference", nullable = false)
    private LocalDate dateReference;

    @Column(name = "responsable_id", nullable = false)
    private Long responsableId;

    @Column(name = "controleur_id")
    private Long controleurId;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    @Column(name = "total_biens_theoriques", nullable = false)
    private Integer totalBiensTheoriques = Integer.valueOf(0);

    @Column(name = "total_biens_constates", nullable = false)
    private Integer totalBiensConstates = Integer.valueOf(0);

    @Column(name = "total_biens_absents", nullable = false)
    private Integer totalBiensAbsents = Integer.valueOf(0);

    @Column(name = "observation")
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
