// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Mouvements stock lignes — table `mouvements_stock_lignes`.
 */
@Entity
@Table(name = "mouvements_stock_lignes")
public class MouvementStockLigne extends BaseEntity {

    @Column(name = "mouvement_stock_id", nullable = false)
    private Long mouvementStockId;

    @Column(name = "article_id", nullable = false)
    private Long articleId;

    @Column(name = "emplacement_source_id")
    private Long emplacementSourceId;

    @Column(name = "emplacement_destination_id")
    private Long emplacementDestinationId;

    @Column(name = "lot_stock_id")
    private Long lotStockId;

    @Column(name = "quantite", nullable = false)
    private BigDecimal quantite;

    @Column(name = "unite_mesure_id", nullable = false)
    private Long uniteMesureId;

    @Column(name = "cout_unitaire", nullable = false)
    private BigDecimal coutUnitaire = BigDecimal.ZERO;

    @Column(name = "montant_total", nullable = false)
    private BigDecimal montantTotal = BigDecimal.ZERO;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "observation")
    private String observation;

    public Long getMouvementStockId() {
        return mouvementStockId;
    }

    public void setMouvementStockId(Long mouvementStockId) {
        this.mouvementStockId = mouvementStockId;
    }

    public Long getArticleId() {
        return articleId;
    }

    public void setArticleId(Long articleId) {
        this.articleId = articleId;
    }

    public Long getEmplacementSourceId() {
        return emplacementSourceId;
    }

    public void setEmplacementSourceId(Long emplacementSourceId) {
        this.emplacementSourceId = emplacementSourceId;
    }

    public Long getEmplacementDestinationId() {
        return emplacementDestinationId;
    }

    public void setEmplacementDestinationId(Long emplacementDestinationId) {
        this.emplacementDestinationId = emplacementDestinationId;
    }

    public Long getLotStockId() {
        return lotStockId;
    }

    public void setLotStockId(Long lotStockId) {
        this.lotStockId = lotStockId;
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

    public BigDecimal getCoutUnitaire() {
        return coutUnitaire;
    }

    public void setCoutUnitaire(BigDecimal coutUnitaire) {
        this.coutUnitaire = coutUnitaire;
    }

    public BigDecimal getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(BigDecimal montantTotal) {
        this.montantTotal = montantTotal;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}
