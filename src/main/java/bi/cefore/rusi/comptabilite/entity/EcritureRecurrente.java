// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Écritures récurrentes — table `ecritures_recurrentes`.
 */
@Entity
@Table(name = "ecritures_recurrentes")
public class EcritureRecurrente extends BaseEntity {

    @Column(name = "entite_id")
    private Long entiteId;

    @Column(name = "modele_ecriture_id")
    private Long modeleEcritureId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "periodicite", nullable = false)
    private String periodicite;

    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;

    @Column(name = "date_fin")
    private LocalDate dateFin;

    @Column(name = "prochaine_execution")
    private LocalDate prochaineExecution;

    @Column(name = "derniere_execution")
    private LocalDateTime derniereExecution;

    @Column(name = "statut", nullable = false)
    private String statut = "ACTIF";

    @Column(name = "cree_par")
    private Long creePar;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getModeleEcritureId() {
        return modeleEcritureId;
    }

    public void setModeleEcritureId(Long modeleEcritureId) {
        this.modeleEcritureId = modeleEcritureId;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getPeriodicite() {
        return periodicite;
    }

    public void setPeriodicite(String periodicite) {
        this.periodicite = periodicite;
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

    public LocalDate getProchaineExecution() {
        return prochaineExecution;
    }

    public void setProchaineExecution(LocalDate prochaineExecution) {
        this.prochaineExecution = prochaineExecution;
    }

    public LocalDateTime getDerniereExecution() {
        return derniereExecution;
    }

    public void setDerniereExecution(LocalDateTime derniereExecution) {
        this.derniereExecution = derniereExecution;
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
