// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Seuils stock — table `seuils_stock`.
 */
@Entity
@Table(name = "seuils_stock")
public class SeuilStock extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "article_id", nullable = false)
    private Long articleId;

    @Column(name = "entrepot_id", nullable = false)
    private Long entrepotId;

    @Column(name = "quantite_minimale", nullable = false)
    private BigDecimal quantiteMinimale = BigDecimal.ZERO;

    @Column(name = "quantite_maximale")
    private BigDecimal quantiteMaximale;

    @Column(name = "stock_securite", nullable = false)
    private BigDecimal stockSecurite = BigDecimal.ZERO;

    @Column(name = "point_commande", nullable = false)
    private BigDecimal pointCommande = BigDecimal.ZERO;

    @Column(name = "quantite_reapprovisionnement", nullable = false)
    private BigDecimal quantiteReapprovisionnement = BigDecimal.ZERO;

    @Column(name = "delai_approvisionnement")
    private Integer delaiApprovisionnement;

    @Column(name = "est_actif", nullable = false)
    private Boolean estActif = Boolean.TRUE;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getArticleId() {
        return articleId;
    }

    public void setArticleId(Long articleId) {
        this.articleId = articleId;
    }

    public Long getEntrepotId() {
        return entrepotId;
    }

    public void setEntrepotId(Long entrepotId) {
        this.entrepotId = entrepotId;
    }

    public BigDecimal getQuantiteMinimale() {
        return quantiteMinimale;
    }

    public void setQuantiteMinimale(BigDecimal quantiteMinimale) {
        this.quantiteMinimale = quantiteMinimale;
    }

    public BigDecimal getQuantiteMaximale() {
        return quantiteMaximale;
    }

    public void setQuantiteMaximale(BigDecimal quantiteMaximale) {
        this.quantiteMaximale = quantiteMaximale;
    }

    public BigDecimal getStockSecurite() {
        return stockSecurite;
    }

    public void setStockSecurite(BigDecimal stockSecurite) {
        this.stockSecurite = stockSecurite;
    }

    public BigDecimal getPointCommande() {
        return pointCommande;
    }

    public void setPointCommande(BigDecimal pointCommande) {
        this.pointCommande = pointCommande;
    }

    public BigDecimal getQuantiteReapprovisionnement() {
        return quantiteReapprovisionnement;
    }

    public void setQuantiteReapprovisionnement(BigDecimal quantiteReapprovisionnement) {
        this.quantiteReapprovisionnement = quantiteReapprovisionnement;
    }

    public Integer getDelaiApprovisionnement() {
        return delaiApprovisionnement;
    }

    public void setDelaiApprovisionnement(Integer delaiApprovisionnement) {
        this.delaiApprovisionnement = delaiApprovisionnement;
    }

    public Boolean getEstActif() {
        return estActif;
    }

    public void setEstActif(Boolean estActif) {
        this.estActif = estActif;
    }
}
