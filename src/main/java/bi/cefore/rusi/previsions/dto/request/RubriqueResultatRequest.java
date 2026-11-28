// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour rubriques résultat.
 */
public class RubriqueResultatRequest {

    private Long entiteId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 50)
    private String code;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 150)
    private String libelle;

    @NotBlank(message = "Type rubrique est obligatoire")
    @Size(max = 20)
    private String typeRubrique;

    private String description;

    private Long rubriqueParentId;

    private Integer ordreAffichage;

    private Boolean estCalculable;

    private Boolean estActive;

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

    public String getTypeRubrique() {
        return typeRubrique;
    }

    public void setTypeRubrique(String typeRubrique) {
        this.typeRubrique = typeRubrique;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getRubriqueParentId() {
        return rubriqueParentId;
    }

    public void setRubriqueParentId(Long rubriqueParentId) {
        this.rubriqueParentId = rubriqueParentId;
    }

    public Integer getOrdreAffichage() {
        return ordreAffichage;
    }

    public void setOrdreAffichage(Integer ordreAffichage) {
        this.ordreAffichage = ordreAffichage;
    }

    public Boolean getEstCalculable() {
        return estCalculable;
    }

    public void setEstCalculable(Boolean estCalculable) {
        this.estCalculable = estCalculable;
    }

    public Boolean getEstActive() {
        return estActive;
    }

    public void setEstActive(Boolean estActive) {
        this.estActive = estActive;
    }
}
