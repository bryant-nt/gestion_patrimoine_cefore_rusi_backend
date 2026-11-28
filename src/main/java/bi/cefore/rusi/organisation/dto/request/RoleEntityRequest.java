// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour roles.
 */
public class RoleEntityRequest {

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 50)
    private String code;

    @NotBlank(message = "Nom est obligatoire")
    @Size(max = 100)
    private String nom;

    private String description;

    private Boolean estSysteme;

    @Pattern(regexp = "ACTIF|INACTIF", message = "Valeurs autorisées : ACTIF, INACTIF")
    private String statut;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getEstSysteme() {
        return estSysteme;
    }

    public void setEstSysteme(Boolean estSysteme) {
        this.estSysteme = estSysteme;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
