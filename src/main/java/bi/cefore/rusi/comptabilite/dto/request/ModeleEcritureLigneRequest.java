// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour modèles écritures lignes.
 */
public class ModeleEcritureLigneRequest {

    private Long modeleEcritureId;

    private Long compteComptableId;

    @NotBlank(message = "Sens est obligatoire")
    @Size(max = 10)
    private String sens;

    @Size(max = 255)
    private String formuleMontant;

    @Size(max = 255)
    private String libelle;

    @NotNull(message = "Ordre ligne est obligatoire")
    private Integer ordreLigne;

    public Long getModeleEcritureId() {
        return modeleEcritureId;
    }

    public void setModeleEcritureId(Long modeleEcritureId) {
        this.modeleEcritureId = modeleEcritureId;
    }

    public Long getCompteComptableId() {
        return compteComptableId;
    }

    public void setCompteComptableId(Long compteComptableId) {
        this.compteComptableId = compteComptableId;
    }

    public String getSens() {
        return sens;
    }

    public void setSens(String sens) {
        this.sens = sens;
    }

    public String getFormuleMontant() {
        return formuleMontant;
    }

    public void setFormuleMontant(String formuleMontant) {
        this.formuleMontant = formuleMontant;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Integer getOrdreLigne() {
        return ordreLigne;
    }

    public void setOrdreLigne(Integer ordreLigne) {
        this.ordreLigne = ordreLigne;
    }
}
