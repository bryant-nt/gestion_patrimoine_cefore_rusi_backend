// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.notification.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Notifications — table `notifications`.
 */
@Entity
@Table(name = "notifications")
public class NotificationMessage extends BaseEntity {

    @Column(name = "entite_id")
    private Long entiteId;

    @Column(name = "alerte_id")
    private Long alerteId;

    @Column(name = "utilisateur_id", nullable = false)
    private Long utilisateurId;

    @Column(name = "type_notification", nullable = false)
    private String typeNotification;

    @Column(name = "canal", nullable = false)
    private String canal;

    @Column(name = "titre", nullable = false)
    private String titre;

    @Column(name = "message", nullable = false)
    private String message;

    @Column(name = "lien_interne")
    private String lienInterne;

    @Column(name = "statut_envoi", nullable = false)
    private String statutEnvoi = "EN_ATTENTE";

    @Column(name = "nombre_tentatives", nullable = false)
    private Integer nombreTentatives = Integer.valueOf(0);

    @Column(name = "date_planifiee")
    private LocalDateTime datePlanifiee;

    @Column(name = "date_envoi")
    private LocalDateTime dateEnvoi;

    @Column(name = "date_lecture")
    private LocalDateTime dateLecture;

    @Column(name = "erreur_envoi")
    private String erreurEnvoi;

    @Column(name = "reference_externe")
    private String referenceExterne;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getAlerteId() {
        return alerteId;
    }

    public void setAlerteId(Long alerteId) {
        this.alerteId = alerteId;
    }

    public Long getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(Long utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public String getTypeNotification() {
        return typeNotification;
    }

    public void setTypeNotification(String typeNotification) {
        this.typeNotification = typeNotification;
    }

    public String getCanal() {
        return canal;
    }

    public void setCanal(String canal) {
        this.canal = canal;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getLienInterne() {
        return lienInterne;
    }

    public void setLienInterne(String lienInterne) {
        this.lienInterne = lienInterne;
    }

    public String getStatutEnvoi() {
        return statutEnvoi;
    }

    public void setStatutEnvoi(String statutEnvoi) {
        this.statutEnvoi = statutEnvoi;
    }

    public Integer getNombreTentatives() {
        return nombreTentatives;
    }

    public void setNombreTentatives(Integer nombreTentatives) {
        this.nombreTentatives = nombreTentatives;
    }

    public LocalDateTime getDatePlanifiee() {
        return datePlanifiee;
    }

    public void setDatePlanifiee(LocalDateTime datePlanifiee) {
        this.datePlanifiee = datePlanifiee;
    }

    public LocalDateTime getDateEnvoi() {
        return dateEnvoi;
    }

    public void setDateEnvoi(LocalDateTime dateEnvoi) {
        this.dateEnvoi = dateEnvoi;
    }

    public LocalDateTime getDateLecture() {
        return dateLecture;
    }

    public void setDateLecture(LocalDateTime dateLecture) {
        this.dateLecture = dateLecture;
    }

    public String getErreurEnvoi() {
        return erreurEnvoi;
    }

    public void setErreurEnvoi(String erreurEnvoi) {
        this.erreurEnvoi = erreurEnvoi;
    }

    public String getReferenceExterne() {
        return referenceExterne;
    }

    public void setReferenceExterne(String referenceExterne) {
        this.referenceExterne = referenceExterne;
    }
}
