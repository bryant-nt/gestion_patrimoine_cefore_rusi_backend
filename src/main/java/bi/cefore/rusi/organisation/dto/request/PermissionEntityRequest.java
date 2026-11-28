// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour permissions.
 */
public class PermissionEntityRequest {

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 120)
    private String code;

    @NotBlank(message = "Nom est obligatoire")
    @Size(max = 150)
    private String nom;

    @NotBlank(message = "Module est obligatoire")
    @Size(max = 80)
    private String module;

    private String description;

    @Size(max = 40)
    private String action;

    @Size(max = 80)
    private String ressource;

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

    public String getModule() {
        return module;
    }

    public void setModule(String module) {
        this.module = module;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getRessource() {
        return ressource;
    }

    public void setRessource(String ressource) {
        this.ressource = ressource;
    }
}
