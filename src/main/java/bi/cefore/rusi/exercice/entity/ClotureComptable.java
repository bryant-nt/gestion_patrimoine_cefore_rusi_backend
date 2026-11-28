// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Clôtures comptables — table `clotures_comptables`.
 */
@Entity
@Table(name = "clotures_comptables")
public class ClotureComptable extends BaseEntity {

    @Column(name = "entite_id")
    private Long entiteId;

    @Column(name = "exercice_comptable_id")
    private Long exerciceComptableId;

    @Column(name = "periode_comptable_id")
    private Long periodeComptableId;

    @Column(name = "type_cloture", nullable = false)
    private String typeCloture;

    @Column(name = "date_cloture")
    private LocalDateTime dateCloture;

    @Column(name = "cloture_par")
    private Long cloturePar;

    @Column(name = "approuve_par")
    private Long approuvePar;

    @Column(name = "date_approbation")
    private LocalDateTime dateApprobation;

    @Column(name = "statut", nullable = false)
    private String statut = "ACTIF";

    @Column(name = "motif")
    private String motif;

    @Column(name = "observations")
    private String observations;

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

    public Long getPeriodeComptableId() {
        return periodeComptableId;
    }

    public void setPeriodeComptableId(Long periodeComptableId) {
        this.periodeComptableId = periodeComptableId;
    }

    public String getTypeCloture() {
        return typeCloture;
    }

    public void setTypeCloture(String typeCloture) {
        this.typeCloture = typeCloture;
    }

    public LocalDateTime getDateCloture() {
        return dateCloture;
    }

    public void setDateCloture(LocalDateTime dateCloture) {
        this.dateCloture = dateCloture;
    }

    public Long getCloturePar() {
        return cloturePar;
    }

    public void setCloturePar(Long cloturePar) {
        this.cloturePar = cloturePar;
    }

    public Long getApprouvePar() {
        return approuvePar;
    }

    public void setApprouvePar(Long approuvePar) {
        this.approuvePar = approuvePar;
    }

    public LocalDateTime getDateApprobation() {
        return dateApprobation;
    }

    public void setDateApprobation(LocalDateTime dateApprobation) {
        this.dateApprobation = dateApprobation;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }
}
