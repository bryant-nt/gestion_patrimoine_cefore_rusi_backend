// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour règles comptabilisation lignes.
 */
public class RegleComptabilisationLigneRequest {

    @NotNull(message = "Règle comptabilisation est obligatoire")
    private Long regleComptabilisationId;

    private Long compteComptableId;

    @NotBlank(message = "Sens est obligatoire")
    @Pattern(regexp = "DEBIT|CREDIT", message = "Valeurs autorisées : DEBIT, CREDIT")
    private String sens;

    @Size(max = 60)
    private String sourceMontant;

    @Size(max = 255)
    private String libelle;

    private Boolean utiliseCompteTiers;

    private Integer ordreLigne;

    public Long getRegleComptabilisationId() {
        return regleComptabilisationId;
    }

    public void setRegleComptabilisationId(Long regleComptabilisationId) {
        this.regleComptabilisationId = regleComptabilisationId;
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

    public String getSourceMontant() {
        return sourceMontant;
    }

    public void setSourceMontant(String sourceMontant) {
        this.sourceMontant = sourceMontant;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Boolean getUtiliseCompteTiers() {
        return utiliseCompteTiers;
    }

    public void setUtiliseCompteTiers(Boolean utiliseCompteTiers) {
        this.utiliseCompteTiers = utiliseCompteTiers;
    }

    public Integer getOrdreLigne() {
        return ordreLigne;
    }

    public void setOrdreLigne(Integer ordreLigne) {
        this.ordreLigne = ordreLigne;
    }
}
