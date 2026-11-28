// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour méthodes valorisation.
 */
public class MethodeValorisationRequest {

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 30)
    private String code;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 100)
    private String libelle;

    private String description;

    @NotBlank(message = "Methode est obligatoire")
    @Size(max = 30)
    private String methode;

    private Boolean estMethodeParDefaut;

    private Boolean estActive;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMethode() {
        return methode;
    }

    public void setMethode(String methode) {
        this.methode = methode;
    }

    public Boolean getEstMethodeParDefaut() {
        return estMethodeParDefaut;
    }

    public void setEstMethodeParDefaut(Boolean estMethodeParDefaut) {
        this.estMethodeParDefaut = estMethodeParDefaut;
    }

    public Boolean getEstActive() {
        return estActive;
    }

    public void setEstActive(Boolean estActive) {
        this.estActive = estActive;
    }
}
