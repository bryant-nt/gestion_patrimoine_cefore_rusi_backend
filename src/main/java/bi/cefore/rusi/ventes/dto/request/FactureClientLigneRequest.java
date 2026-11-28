// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour factures clients lignes.
 */
public class FactureClientLigneRequest {

    @NotNull(message = "Facture client est obligatoire")
    private Long factureClientId;

    private Long commandeClientLigneId;

    private Long articleVenduId;

    private Long catalogueServiceId;

    @NotBlank(message = "Designation est obligatoire")
    @Size(max = 255)
    private String designation;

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

    private Long compteComptableId;

    private String observation;

    public Long getFactureClientId() {
        return factureClientId;
    }

    public void setFactureClientId(Long factureClientId) {
        this.factureClientId = factureClientId;
    }

    public Long getCommandeClientLigneId() {
        return commandeClientLigneId;
    }

    public void setCommandeClientLigneId(Long commandeClientLigneId) {
        this.commandeClientLigneId = commandeClientLigneId;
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

    public Long getCompteComptableId() {
        return compteComptableId;
    }

    public void setCompteComptableId(Long compteComptableId) {
        this.compteComptableId = compteComptableId;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}
