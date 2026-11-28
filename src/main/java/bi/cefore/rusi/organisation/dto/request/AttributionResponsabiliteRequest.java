// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour attributions responsabilités.
 */
public class AttributionResponsabiliteRequest {

    @NotNull(message = "Responsabilite est obligatoire")
    private Long responsabiliteId;

    @NotNull(message = "Utilisateur est obligatoire")
    private Long utilisateurId;

    private Long entiteId;

    private Long serviceId;

    @NotNull(message = "Date debut est obligatoire")
    private LocalDate dateDebut;

    private LocalDate dateFin;

    private Long attribuePar;

    @Pattern(regexp = "ACTIVE|TERMINEE|ANNULEE", message = "Valeurs autorisées : ACTIVE, TERMINEE, ANNULEE")
    private String statut;

    public Long getResponsabiliteId() {
        return responsabiliteId;
    }

    public void setResponsabiliteId(Long responsabiliteId) {
        this.responsabiliteId = responsabiliteId;
    }

    public Long getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(Long utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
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

    public Long getAttribuePar() {
        return attribuePar;
    }

    public void setAttribuePar(Long attribuePar) {
        this.attribuePar = attribuePar;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
