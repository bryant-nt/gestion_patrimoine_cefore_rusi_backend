// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.notification.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour notifications.
 */
public class NotificationMessageRequest {

    private Long entiteId;

    private Long alerteId;

    @NotNull(message = "Utilisateur est obligatoire")
    private Long utilisateurId;

    @NotBlank(message = "Type notification est obligatoire")
    @Pattern(regexp = "INFO|SUCCES|AVERTISSEMENT|ERREUR|ACTION_REQUISE", message = "Valeurs autorisées : INFO, SUCCES, AVERTISSEMENT, ERREUR, ACTION_REQUISE")
    private String typeNotification;

    @NotBlank(message = "Canal est obligatoire")
    @Pattern(regexp = "APPLICATION|EMAIL|SMS|PUSH", message = "Valeurs autorisées : APPLICATION, EMAIL, SMS, PUSH")
    private String canal;

    @NotBlank(message = "Titre est obligatoire")
    @Size(max = 200)
    private String titre;

    @NotBlank(message = "Message est obligatoire")
    private String message;

    @Size(max = 500)
    private String lienInterne;

    @Pattern(regexp = "EN_ATTENTE|ENVOYEE|ECHEC|ANNULEE", message = "Valeurs autorisées : EN_ATTENTE, ENVOYEE, ECHEC, ANNULEE")
    private String statutEnvoi;

    private Integer nombreTentatives;

    private LocalDateTime datePlanifiee;

    private LocalDateTime dateEnvoi;

    private LocalDateTime dateLecture;

    private String erreurEnvoi;

    @Size(max = 200)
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
