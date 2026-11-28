// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour auxiliaires comptables.
 */
public class AuxiliaireComptableRequest {

    private Long entiteId;

    @NotNull(message = "Compte collectif est obligatoire")
    private Long compteCollectifId;

    @NotNull(message = "Tiers est obligatoire")
    private Long tiersId;

    @NotBlank(message = "Code auxiliaire est obligatoire")
    @Size(max = 30)
    private String codeAuxiliaire;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 200)
    private String libelle;

    private Integer dateEcheanceJours;

    @Size(max = 20)
    private String statut;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getCompteCollectifId() {
        return compteCollectifId;
    }

    public void setCompteCollectifId(Long compteCollectifId) {
        this.compteCollectifId = compteCollectifId;
    }

    public Long getTiersId() {
        return tiersId;
    }

    public void setTiersId(Long tiersId) {
        this.tiersId = tiersId;
    }

    public String getCodeAuxiliaire() {
        return codeAuxiliaire;
    }

    public void setCodeAuxiliaire(String codeAuxiliaire) {
        this.codeAuxiliaire = codeAuxiliaire;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Integer getDateEcheanceJours() {
        return dateEcheanceJours;
    }

    public void setDateEcheanceJours(Integer dateEcheanceJours) {
        this.dateEcheanceJours = dateEcheanceJours;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
