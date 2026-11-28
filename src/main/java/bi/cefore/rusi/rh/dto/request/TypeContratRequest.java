// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour types contrats.
 */
public class TypeContratRequest {

    private Long entiteId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 30)
    private String code;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 150)
    private String libelle;

    private String description;

    private Boolean dureeDeterminable;

    private Integer dureeMaxMois;

    private Boolean renouvelable;

    private Boolean estActif;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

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

    public Boolean getDureeDeterminable() {
        return dureeDeterminable;
    }

    public void setDureeDeterminable(Boolean dureeDeterminable) {
        this.dureeDeterminable = dureeDeterminable;
    }

    public Integer getDureeMaxMois() {
        return dureeMaxMois;
    }

    public void setDureeMaxMois(Integer dureeMaxMois) {
        this.dureeMaxMois = dureeMaxMois;
    }

    public Boolean getRenouvelable() {
        return renouvelable;
    }

    public void setRenouvelable(Boolean renouvelable) {
        this.renouvelable = renouvelable;
    }

    public Boolean getEstActif() {
        return estActif;
    }

    public void setEstActif(Boolean estActif) {
        this.estActif = estActif;
    }
}
