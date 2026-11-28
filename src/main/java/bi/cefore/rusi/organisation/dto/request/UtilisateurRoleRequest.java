// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.dto.request;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour utilisateur roles.
 */
public class UtilisateurRoleRequest {

    @NotNull(message = "Utilisateur est obligatoire")
    private Long utilisateurId;

    @NotNull(message = "Role est obligatoire")
    private Long roleId;

    private Long entiteId;

    private LocalDateTime dateDebut;

    private LocalDateTime dateFin;

    private Long attribuePar;

    public Long getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(Long utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public Long getRoleId() {
        return roleId;
    }

    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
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

    public Long getAttribuePar() {
        return attribuePar;
    }

    public void setAttribuePar(Long attribuePar) {
        this.attribuePar = attribuePar;
    }
}
