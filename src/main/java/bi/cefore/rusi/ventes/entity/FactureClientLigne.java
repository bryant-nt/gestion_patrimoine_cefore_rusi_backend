// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Factures clients lignes — table `factures_clients_lignes`.
 */
@Entity
@Table(name = "factures_clients_lignes")
public class FactureClientLigne extends BaseEntity {

    @Column(name = "facture_client_id", nullable = false)
    private Long factureClientId;

    @Column(name = "commande_client_ligne_id")
    private Long commandeClientLigneId;

    @Column(name = "article_vendu_id")
    private Long articleVenduId;

    @Column(name = "catalogue_service_id")
    private Long catalogueServiceId;

    @Column(name = "designation", nullable = false)
    private String designation;

    @Column(name = "quantite", nullable = false)
    private BigDecimal quantite;

    @Column(name = "unite_mesure_id")
    private Long uniteMesureId;

    @Column(name = "prix_unitaire", nullable = false)
    private BigDecimal prixUnitaire;

    @Column(name = "remise", nullable = false)
    private BigDecimal remise = BigDecimal.ZERO;

    @Column(name = "taux_taxe", nullable = false)
    private BigDecimal tauxTaxe = BigDecimal.ZERO;

    @Column(name = "montant_ht", nullable = false)
    private BigDecimal montantHt;

    @Column(name = "montant_taxe", nullable = false)
    private BigDecimal montantTaxe = BigDecimal.ZERO;

    @Column(name = "montant_ttc", nullable = false)
    private BigDecimal montantTtc;

    @Column(name = "compte_comptable_id")
    private Long compteComptableId;

    @Column(name = "observation")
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
