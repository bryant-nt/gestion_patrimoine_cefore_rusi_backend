// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Absences — table `absences`.
 */
@Entity
@Table(name = "absences")
public class Absence extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "employe_id", nullable = false)
    private Long employeId;

    @Column(name = "type_absence_id", nullable = false)
    private Long typeAbsenceId;

    @Column(name = "date_debut", nullable = false)
    private LocalDateTime dateDebut;

    @Column(name = "date_fin", nullable = false)
    private LocalDateTime dateFin;

    @Column(name = "duree_jours")
    private BigDecimal dureeJours;

    @Column(name = "duree_heures")
    private BigDecimal dureeHeures;

    @Column(name = "motif")
    private String motif;

    @Column(name = "justificatif")
    private String justificatif;

    @Column(name = "statut", nullable = false)
    private String statut = "EN_ATTENTE";

    @Column(name = "declare_par")
    private Long declarePar;

    @Column(name = "valide_par")
    private Long validePar;

    @Column(name = "date_validation")
    private LocalDateTime dateValidation;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getEmployeId() {
        return employeId;
    }

    public void setEmployeId(Long employeId) {
        this.employeId = employeId;
    }

    public Long getTypeAbsenceId() {
        return typeAbsenceId;
    }

    public void setTypeAbsenceId(Long typeAbsenceId) {
        this.typeAbsenceId = typeAbsenceId;
    }

    public LocalDateTime getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDateTime dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDateTime getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDateTime dateFin) {
        this.dateFin = dateFin;
    }

    public BigDecimal getDureeJours() {
        return dureeJours;
    }

    public void setDureeJours(BigDecimal dureeJours) {
        this.dureeJours = dureeJours;
    }

    public BigDecimal getDureeHeures() {
        return dureeHeures;
    }

    public void setDureeHeures(BigDecimal dureeHeures) {
        this.dureeHeures = dureeHeures;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public String getJustificatif() {
        return justificatif;
    }

    public void setJustificatif(String justificatif) {
        this.justificatif = justificatif;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getDeclarePar() {
        return declarePar;
    }

    public void setDeclarePar(Long declarePar) {
        this.declarePar = declarePar;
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
}
