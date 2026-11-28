// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour présences.
 */
public class PresenceRequest {

    private Long entiteId;

    @NotNull(message = "Employé est obligatoire")
    private Long employeId;

    @NotNull(message = "Date presence est obligatoire")
    private LocalDate datePresence;

    private Long horaireId;

    private LocalDateTime heureArrivee;

    private LocalDateTime heureDepart;

    private BigDecimal heuresPrevues;

    private BigDecimal heuresEffectuees;

    private BigDecimal heuresManquantes;

    @Pattern(regexp = "PRESENT|ABSENT|RETARD|PARTIEL|AUTORISE", message = "Valeurs autorisées : PRESENT, ABSENT, RETARD, PARTIEL, AUTORISE")
    private String statut;

    private String commentaire;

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
