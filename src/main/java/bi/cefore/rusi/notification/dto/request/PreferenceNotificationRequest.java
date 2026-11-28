// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.notification.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Données reçues du frontend pour préférences notifications.
 */
public class PreferenceNotificationRequest {

    @NotNull(message = "Utilisateur est obligatoire")
    private Long utilisateurId;

    @NotBlank(message = "Type evenement est obligatoire")
    @Size(max = 150)
    private String typeEvenement;

    @Size(max = 100)
    private String module;

    @NotBlank(message = "Canal est obligatoire")
    @Pattern(regexp = "APPLICATION|EMAIL|SMS|PUSH", message = "Valeurs autorisées : APPLICATION, EMAIL, SMS, PUSH")
    private String canal;

    private Boolean estActive;

    private Boolean recevoirImmediatement;

    @Pattern(regexp = "IMMEDIATE|QUOTIDIENNE|HEBDOMADAIRE", message = "Valeurs autorisées : IMMEDIATE, QUOTIDIENNE, HEBDOMADAIRE")
    private String frequence;

    private LocalTime heureDebut;

    private LocalTime heureFin;

    public Long getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(Long utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public String getTypeEvenement() {
        return typeEvenement;
    }

    public void setTypeEvenement(String typeEvenement) {
        this.typeEvenement = typeEvenement;
    }

    public String getModule() {
        return module;
    }

    public void setModule(String module) {
        this.module = module;
    }

    public String getCanal() {
        return canal;
    }

    public void setCanal(String canal) {
        this.canal = canal;
    }

    public Boolean getEstActive() {
        return estActive;
    }

    public void setEstActive(Boolean estActive) {
        this.estActive = estActive;
    }

    public Boolean getRecevoirImmediatement() {
        return recevoirImmediatement;
    }

    public void setRecevoirImmediatement(Boolean recevoirImmediatement) {
        this.recevoirImmediatement = recevoirImmediatement;
    }

    public String getFrequence() {
        return frequence;
    }

    public void setFrequence(String frequence) {
        this.frequence = frequence;
    }

    public LocalTime getHeureDebut() {
        return heureDebut;
    }

    public void setHeureDebut(LocalTime heureDebut) {
        this.heureDebut = heureDebut;
    }

    public LocalTime getHeureFin() {
        return heureFin;
    }

    public void setHeureFin(LocalTime heureFin) {
        this.heureFin = heureFin;
    }
}
