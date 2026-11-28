// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Réquisitions stock lignes — table `requisitions_stock_lignes`.
 */
@Entity
@Table(name = "requisitions_stock_lignes")
public class RequisitionStockLigne extends BaseEntity {

    @Column(name = "requisition_stock_id", nullable = false)
    private Long requisitionStockId;

    @Column(name = "article_id", nullable = false)
    private Long articleId;

    @Column(name = "quantite_demandee", nullable = false)
    private BigDecimal quantiteDemandee;

    @Column(name = "quantite_disponible", nullable = false)
    private BigDecimal quantiteDisponible = BigDecimal.ZERO;

    @Column(name = "quantite_accordee", nullable = false)
    private BigDecimal quantiteAccordee = BigDecimal.ZERO;

    @Column(name = "quantite_servie", nullable = false)
    private BigDecimal quantiteServie = BigDecimal.ZERO;

    @Column(name = "unite_mesure_id", nullable = false)
    private Long uniteMesureId;

    @Column(name = "observation")
    private String observation;

    public Long getRequisitionStockId() {
        return requisitionStockId;
    }

    public void setRequisitionStockId(Long requisitionStockId) {
        this.requisitionStockId = requisitionStockId;
    }

    public Long getArticleId() {
        return articleId;
    }

    public void setArticleId(Long articleId) {
        this.articleId = articleId;
    }

    public BigDecimal getQuantiteDemandee() {
        return quantiteDemandee;
    }

    public void setQuantiteDemandee(BigDecimal quantiteDemandee) {
        this.quantiteDemandee = quantiteDemandee;
    }

    public BigDecimal getQuantiteDisponible() {
        return quantiteDisponible;
    }

    public void setQuantiteDisponible(BigDecimal quantiteDisponible) {
        this.quantiteDisponible = quantiteDisponible;
    }

    public BigDecimal getQuantiteAccordee() {
        return quantiteAccordee;
    }

    public void setQuantiteAccordee(BigDecimal quantiteAccordee) {
        this.quantiteAccordee = quantiteAccordee;
    }

    public BigDecimal getQuantiteServie() {
        return quantiteServie;
    }

    public void setQuantiteServie(BigDecimal quantiteServie) {
        this.quantiteServie = quantiteServie;
    }

    public Long getUniteMesureId() {
        return uniteMesureId;
    }

    public void setUniteMesureId(Long uniteMesureId) {
        this.uniteMesureId = uniteMesureId;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}
