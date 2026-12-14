// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour tiers fournisseurs.
 */
public class TiersFournisseurRequest {

    @NotNull(message = "Tiers est obligatoire")
    private Long tiersId;

    private Long compteCollectifId;

    @Size(max = 100)
    private String numeroAgrement;

    @Size(max = 150)
    private String domaineActivite;

    private Integer delaiPaiementJours;

    private BigDecimal plafondCredit;

    @Size(max = 30)
    private String statutFournisseur;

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
}
