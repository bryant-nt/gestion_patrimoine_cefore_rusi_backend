// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour délégations.
 */
public class DelegationRequest {

    private Long entiteId;

    @NotNull(message = "Delegant est obligatoire")
    private Long delegantId;

    @NotNull(message = "Delegataire est obligatoire")
    private Long delegataireId;

    @NotBlank(message = "Objet est obligatoire")
    @Size(max = 200)
    private String objet;

    private String description;

    private LocalDateTime dateDebut;

    private LocalDateTime dateFin;

    @Pattern(regexp = "EN_ATTENTE|ACTIVE|EXPIREE|ANNULEE", message = "Valeurs autorisées : EN_ATTENTE, ACTIVE, EXPIREE, ANNULEE")
    private String statut;

    private Long approuvePar;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getDelegantId() {
        return delegantId;
    }

    public void setDelegantId(Long delegantId) {
        this.delegantId = delegantId;
    }

    public Long getDelegataireId() {
        return delegataireId;
    }

    public void setDelegataireId(Long delegataireId) {
        this.delegataireId = delegataireId;
    }

    public String getObjet() {
        return objet;
    }

    public void setObjet(String objet) {
        this.objet = objet;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getApprouvePar() {
        return approuvePar;
    }

    public void setApprouvePar(Long approuvePar) {
        this.approuvePar = approuvePar;
    }
}
