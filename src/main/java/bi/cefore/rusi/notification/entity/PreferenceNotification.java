// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.notification.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Préférences notifications — table `preferences_notifications`.
 */
@Entity
@Table(name = "preferences_notifications")
public class PreferenceNotification extends BaseEntity {

    @Column(name = "utilisateur_id", nullable = false)
    private Long utilisateurId;

    @Column(name = "type_evenement", nullable = false)
    private String typeEvenement;

    @Column(name = "module")
    private String module;

    @Column(name = "canal", nullable = false)
    private String canal;

    @Column(name = "est_active", nullable = false)
    private Boolean estActive = Boolean.TRUE;

    @Column(name = "recevoir_immediatement", nullable = false)
    private Boolean recevoirImmediatement = Boolean.TRUE;

    @Column(name = "frequence", nullable = false)
    private String frequence = "IMMEDIATE";

    @Column(name = "heure_debut")
    private LocalTime heureDebut;

    @Column(name = "heure_fin")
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
