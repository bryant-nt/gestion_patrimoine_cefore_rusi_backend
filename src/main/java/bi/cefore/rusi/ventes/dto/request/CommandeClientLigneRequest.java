// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour commandes clients lignes.
 */
public class CommandeClientLigneRequest {

    @NotNull(message = "Commande client est obligatoire")
    private Long commandeClientId;

    private Long articleVenduId;

    private Long catalogueServiceId;

    @NotBlank(message = "Designation est obligatoire")
    @Size(max = 255)
    private String designation;

    private String description;

    @NotNull(message = "Quantite est obligatoire")
    private BigDecimal quantite;

    private Long uniteMesureId;

    @NotNull(message = "Prix unitaire est obligatoire")
    private BigDecimal prixUnitaire;

    private BigDecimal remise;

    private BigDecimal tauxTaxe;

    @NotNull(message = "Montant ht est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantHt;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantTaxe;

    @NotNull(message = "Montant ttc est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantTtc;

    private BigDecimal quantiteLivree;

    private String observation;

    public Long getCommandeClientId() {
        return commandeClientId;
    }

    public void setCommandeClientId(Long commandeClientId) {
        this.commandeClientId = commandeClientId;
    }

    public Long getArticleVenduId() {
        return articleVenduId;
    }

    public void setArticleVenduId(Long articleVenduId) {
        this.articleVenduId = articleVenduId;
    }

    public Long getCatalogueServiceId() {
        return catalogueServiceId;
    }

    public void setCatalogueServiceId(Long catalogueServiceId) {
        this.catalogueServiceId = catalogueServiceId;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getQuantite() {
        return quantite;
    }

    public void setQuantite(BigDecimal quantite) {
        this.quantite = quantite;
    }

    public Long getUniteMesureId() {
        return uniteMesureId;
    }

    public void setUniteMesureId(Long uniteMesureId) {
        this.uniteMesureId = uniteMesureId;
    }

    public BigDecimal getPrixUnitaire() {
        return prixUnitaire;
    }

    public void setPrixUnitaire(BigDecimal prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }

    public BigDecimal getRemise() {
        return remise;
    }

    public void setRemise(BigDecimal remise) {
        this.remise = remise;
    }

    public BigDecimal getTauxTaxe() {
        return tauxTaxe;
    }

    public void setTauxTaxe(BigDecimal tauxTaxe) {
        this.tauxTaxe = tauxTaxe;
    }

    public BigDecimal getMontantHt() {
        return montantHt;
    }

    public void setMontantHt(BigDecimal montantHt) {
        this.montantHt = montantHt;
    }

    public BigDecimal getMontantTaxe() {
        return montantTaxe;
    }

    public void setMontantTaxe(BigDecimal montantTaxe) {
        this.montantTaxe = montantTaxe;
    }

    public BigDecimal getMontantTtc() {
        return montantTtc;
    }

    public void setMontantTtc(BigDecimal montantTtc) {
        this.montantTtc = montantTtc;
    }

    public BigDecimal getQuantiteLivree() {
        return quantiteLivree;
    }

    public void setQuantiteLivree(BigDecimal quantiteLivree) {
        this.quantiteLivree = quantiteLivree;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}
