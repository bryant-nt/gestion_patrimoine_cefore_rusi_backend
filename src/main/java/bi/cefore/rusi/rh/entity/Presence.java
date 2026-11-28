// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Présences — table `presences`.
 */
@Entity
@Table(name = "presences")
public class Presence extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "employe_id", nullable = false)
    private Long employeId;

    @Column(name = "date_presence", nullable = false)
    private LocalDate datePresence;

    @Column(name = "horaire_id")
    private Long horaireId;

    @Column(name = "heure_arrivee")
    private LocalDateTime heureArrivee;

    @Column(name = "heure_depart")
    private LocalDateTime heureDepart;

    @Column(name = "heures_prevues", nullable = false)
    private BigDecimal heuresPrevues = BigDecimal.ZERO;

    @Column(name = "heures_effectuees", nullable = false)
    private BigDecimal heuresEffectuees = BigDecimal.ZERO;

    @Column(name = "heures_manquantes", nullable = false)
    private BigDecimal heuresManquantes = BigDecimal.ZERO;

    @Column(name = "statut", nullable = false)
    private String statut = "PRESENT";

    @Column(name = "commentaire")
    private String commentaire;

    @Column(name = "valide_par")
    private Long validePar;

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

    public LocalDate getDatePresence() {
        return datePresence;
    }

    public void setDatePresence(LocalDate datePresence) {
        this.datePresence = datePresence;
    }

    public Long getHoraireId() {
        return horaireId;
    }

    public void setHoraireId(Long horaireId) {
        this.horaireId = horaireId;
    }

    public LocalDateTime getHeureArrivee() {
        return heureArrivee;
    }

    public void setHeureArrivee(LocalDateTime heureArrivee) {
        this.heureArrivee = heureArrivee;
    }

    public LocalDateTime getHeureDepart() {
        return heureDepart;
    }

    public void setHeureDepart(LocalDateTime heureDepart) {
        this.heureDepart = heureDepart;
    }

    public BigDecimal getHeuresPrevues() {
        return heuresPrevues;
    }

    public void setHeuresPrevues(BigDecimal heuresPrevues) {
        this.heuresPrevues = heuresPrevues;
    }

    public BigDecimal getHeuresEffectuees() {
        return heuresEffectuees;
    }

    public void setHeuresEffectuees(BigDecimal heuresEffectuees) {
        this.heuresEffectuees = heuresEffectuees;
    }

    public BigDecimal getHeuresManquantes() {
        return heuresManquantes;
    }

    public void setHeuresManquantes(BigDecimal heuresManquantes) {
        this.heuresManquantes = heuresManquantes;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public Long getValidePar() {
        return validePar;
    }

    public void setValidePar(Long validePar) {
        this.validePar = validePar;
    }
}
