// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Règles calcul paie — table `regles_calcul_paie`.
 */
@Entity
@Table(name = "regles_calcul_paie")
public class RegleCalculPaie extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "rubrique_id", nullable = false)
    private Long rubriqueId;

    @Column(name = "code_regle", nullable = false)
    private String codeRegle;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "formule", nullable = false)
    private String formule;

    @Column(name = "conditions_application", columnDefinition = "json")
    private String conditionsApplication;

    @Column(name = "priorite", nullable = false)
    private Integer priorite = Integer.valueOf(0);

    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;

    @Column(name = "date_fin")
    private LocalDate dateFin;

    @Column(name = "statut", nullable = false)
    private String statut = "ACTIVE";

    @Column(name = "cree_par")
    private Long creePar;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getRubriqueId() {
        return rubriqueId;
    }

    public void setRubriqueId(Long rubriqueId) {
        this.rubriqueId = rubriqueId;
    }

    public String getCodeRegle() {
        return codeRegle;
    }

    public void setCodeRegle(String codeRegle) {
        this.codeRegle = codeRegle;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getFormule() {
        return formule;
    }

    public void setFormule(String formule) {
        this.formule = formule;
    }

    public String getConditionsApplication() {
        return conditionsApplication;
    }

    public void setConditionsApplication(String conditionsApplication) {
        this.conditionsApplication = conditionsApplication;
    }

    public Integer getPriorite() {
        return priorite;
    }

    public void setPriorite(Integer priorite) {
        this.priorite = priorite;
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

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getCreePar() {
        return creePar;
    }

    public void setCreePar(Long creePar) {
        this.creePar = creePar;
    }
}
