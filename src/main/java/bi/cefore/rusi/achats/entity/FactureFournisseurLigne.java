// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Factures fournisseurs lignes — table `factures_fournisseurs_lignes`.
 */
@Entity
@Table(name = "factures_fournisseurs_lignes")
public class FactureFournisseurLigne extends BaseEntity {

    @Column(name = "facture_fournisseur_id", nullable = false)
    private Long factureFournisseurId;

    @Column(name = "commande_achat_ligne_id")
    private Long commandeAchatLigneId;

    @Column(name = "reception_ligne_id")
    private Long receptionLigneId;

    @Column(name = "article_id")
    private Long articleId;

    @Column(name = "designation", nullable = false)
    private String designation;

    @Column(name = "quantite", nullable = false)
    private BigDecimal quantite;

    @Column(name = "unite_mesure_id")
    private Long uniteMesureId;

    @Column(name = "prix_unitaire", nullable = false)
    private BigDecimal prixUnitaire;

    @Column(name = "taux_taxe", nullable = false)
    private BigDecimal tauxTaxe = BigDecimal.ZERO;

    @Column(name = "montant_ht", nullable = false)
    private BigDecimal montantHt;

    @Column(name = "montant_taxe", nullable = false)
    private BigDecimal montantTaxe = BigDecimal.ZERO;

    @Column(name = "montant_ttc", nullable = false)
    private BigDecimal montantTtc;

    @Column(name = "ligne_budgetaire_id")
    private Long ligneBudgetaireId;

    @Column(name = "projet_id")
    private Long projetId;

    @Column(name = "compte_comptable_id")
    private Long compteComptableId;

    @Column(name = "observation")
    private String observation;

    @Column(name = "ordre_ligne", nullable = false)
    private Integer ordreLigne = Integer.valueOf(1);

    public Long getFactureFournisseurId() {
        return factureFournisseurId;
    }

    public void setFactureFournisseurId(Long factureFournisseurId) {
        this.factureFournisseurId = factureFournisseurId;
    }

    public Long getCommandeAchatLigneId() {
        return commandeAchatLigneId;
    }

    public void setCommandeAchatLigneId(Long commandeAchatLigneId) {
        this.commandeAchatLigneId = commandeAchatLigneId;
    }

    public Long getReceptionLigneId() {
        return receptionLigneId;
    }

    public void setReceptionLigneId(Long receptionLigneId) {
        this.receptionLigneId = receptionLigneId;
    }

    public Long getArticleId() {
        return articleId;
    }

    public void setArticleId(Long articleId) {
        this.articleId = articleId;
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

    public Long getLigneBudgetaireId() {
        return ligneBudgetaireId;
    }

    public void setLigneBudgetaireId(Long ligneBudgetaireId) {
        this.ligneBudgetaireId = ligneBudgetaireId;
    }

    public Long getProjetId() {
        return projetId;
    }

    public void setProjetId(Long projetId) {
        this.projetId = projetId;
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

    public Integer getOrdreLigne() {
        return ordreLigne;
    }

    public void setOrdreLigne(Integer ordreLigne) {
        this.ordreLigne = ordreLigne;
    }
}
