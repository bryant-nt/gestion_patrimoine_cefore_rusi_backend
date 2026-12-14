// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Tiers fournisseurs — table `tiers_fournisseurs`.
 */
@Entity
@Table(name = "tiers_fournisseurs")
public class TiersFournisseur extends BaseEntity {

    @Column(name = "tiers_id", nullable = false)
    private Long tiersId;

    @Column(name = "compte_collectif_id")
    private Long compteCollectifId;

    @Column(name = "compte_auxiliaire")
    private String compteAuxiliaire;

    @Column(name = "numero_agrement")
    private String numeroAgrement;

    @Column(name = "domaine_activite")
    private String domaineActivite;

    @Column(name = "delai_paiement_jours", nullable = false)
    private Integer delaiPaiementJours = Integer.valueOf(0);

    @Column(name = "plafond_credit")
    private BigDecimal plafondCredit;

    @Column(name = "statut_fournisseur")
    private String statutFournisseur = "ACTIF";

    public Long getTiersId() {
        return tiersId;
    }

    public void setTiersId(Long tiersId) {
        this.tiersId = tiersId;
    }

    public String getNumeroAgrement() {
        return numeroAgrement;
    }

    public void setNumeroAgrement(String numeroAgrement) {
        this.numeroAgrement = numeroAgrement;
    }

    public String getDomaineActivite() {
        return domaineActivite;
    }

    public void setDomaineActivite(String domaineActivite) {
        this.domaineActivite = domaineActivite;
    }

    public Integer getDelaiPaiementJours() {
        return delaiPaiementJours;
    }

    public void setDelaiPaiementJours(Integer delaiPaiementJours) {
        this.delaiPaiementJours = delaiPaiementJours;
    }

    public BigDecimal getPlafondCredit() {
        return plafondCredit;
    }

    public void setPlafondCredit(BigDecimal plafondCredit) {
        this.plafondCredit = plafondCredit;
    }

    public String getStatutFournisseur() {
        return statutFournisseur;
    }

    public void setStatutFournisseur(String statutFournisseur) {
        this.statutFournisseur = statutFournisseur;
    }

    public Long getCompteCollectifId() {
        return compteCollectifId;
    }

    public void setCompteCollectifId(Long compteCollectifId) {
        this.compteCollectifId = compteCollectifId;
    }

    public String getCompteAuxiliaire() {
        return compteAuxiliaire;
    }

    public void setCompteAuxiliaire(String compteAuxiliaire) {
        this.compteAuxiliaire = compteAuxiliaire;
    }
}
