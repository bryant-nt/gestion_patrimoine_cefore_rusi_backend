// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour bilans prévisionnels lignes.
 */
public class BilanPrevisionnelLigneRequest {

    @NotNull(message = "Bilan prévisionnel est obligatoire")
    private Long bilanPrevisionnelId;

    @NotNull(message = "Rubrique bilan est obligatoire")
    private Long rubriqueBilanId;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 200)
    private String libelle;

    @NotBlank(message = "Type poste est obligatoire")
    @Size(max = 20)
    private String typePoste;

    @NotNull(message = "Montant prévisionnel est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantPrevisionnel;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantRealise;

    private BigDecimal ecart;

    private String observation;

    private Integer ordreAffichage;

    public Long getBilanPrevisionnelId() {
        return bilanPrevisionnelId;
    }

    public void setBilanPrevisionnelId(Long bilanPrevisionnelId) {
        this.bilanPrevisionnelId = bilanPrevisionnelId;
    }

    public Long getRubriqueBilanId() {
        return rubriqueBilanId;
    }

    public void setRubriqueBilanId(Long rubriqueBilanId) {
        this.rubriqueBilanId = rubriqueBilanId;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getTypePoste() {
        return typePoste;
    }

    public void setTypePoste(String typePoste) {
        this.typePoste = typePoste;
    }

    public BigDecimal getMontantPrevisionnel() {
        return montantPrevisionnel;
    }

    public void setMontantPrevisionnel(BigDecimal montantPrevisionnel) {
        this.montantPrevisionnel = montantPrevisionnel;
    }

    public BigDecimal getMontantRealise() {
        return montantRealise;
    }

    public void setMontantRealise(BigDecimal montantRealise) {
        this.montantRealise = montantRealise;
    }

    public BigDecimal getEcart() {
        return ecart;
    }

    public void setEcart(BigDecimal ecart) {
        this.ecart = ecart;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }

    public Integer getOrdreAffichage() {
        return ordreAffichage;
    }

    public void setOrdreAffichage(Integer ordreAffichage) {
        this.ordreAffichage = ordreAffichage;
    }
}
