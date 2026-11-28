// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Inventaires stock lignes — table `inventaires_stock_lignes`.
 */
@Entity
@Table(name = "inventaires_stock_lignes")
public class InventaireStockLigne extends BaseEntity {

    @Column(name = "inventaire_stock_id", nullable = false)
    private Long inventaireStockId;

    @Column(name = "article_id", nullable = false)
    private Long articleId;

    @Column(name = "emplacement_id")
    private Long emplacementId;

    @Column(name = "lot_stock_id")
    private Long lotStockId;

    @Column(name = "quantite_theorique", nullable = false)
    private BigDecimal quantiteTheorique;

    @Column(name = "quantite_physique", nullable = false)
    private BigDecimal quantitePhysique;

    @Column(name = "ecart_quantite", nullable = false)
    private BigDecimal ecartQuantite;

    @Column(name = "cout_unitaire", nullable = false)
    private BigDecimal coutUnitaire = BigDecimal.ZERO;

    @Column(name = "montant_ecart", nullable = false)
    private BigDecimal montantEcart = BigDecimal.ZERO;

    @Column(name = "unite_mesure_id", nullable = false)
    private Long uniteMesureId;

    @Column(name = "compte_par")
    private Long comptePar;

    @Column(name = "observation")
    private String observation;

    public Long getInventaireStockId() {
        return inventaireStockId;
    }

    public void setInventaireStockId(Long inventaireStockId) {
        this.inventaireStockId = inventaireStockId;
    }

    public Long getArticleId() {
        return articleId;
    }

    public void setArticleId(Long articleId) {
        this.articleId = articleId;
    }

    public Long getEmplacementId() {
        return emplacementId;
    }

    public void setEmplacementId(Long emplacementId) {
        this.emplacementId = emplacementId;
    }

    public Long getLotStockId() {
        return lotStockId;
    }

    public void setLotStockId(Long lotStockId) {
        this.lotStockId = lotStockId;
    }

    public BigDecimal getQuantiteTheorique() {
        return quantiteTheorique;
    }

    public void setQuantiteTheorique(BigDecimal quantiteTheorique) {
        this.quantiteTheorique = quantiteTheorique;
    }

    public BigDecimal getQuantitePhysique() {
        return quantitePhysique;
    }

    public void setQuantitePhysique(BigDecimal quantitePhysique) {
        this.quantitePhysique = quantitePhysique;
    }

    public BigDecimal getEcartQuantite() {
        return ecartQuantite;
    }

    public void setEcartQuantite(BigDecimal ecartQuantite) {
        this.ecartQuantite = ecartQuantite;
    }

    public BigDecimal getCoutUnitaire() {
        return coutUnitaire;
    }

    public void setCoutUnitaire(BigDecimal coutUnitaire) {
        this.coutUnitaire = coutUnitaire;
    }

    public BigDecimal getMontantEcart() {
        return montantEcart;
    }

    public void setMontantEcart(BigDecimal montantEcart) {
        this.montantEcart = montantEcart;
    }

    public Long getUniteMesureId() {
        return uniteMesureId;
    }

    public void setUniteMesureId(Long uniteMesureId) {
        this.uniteMesureId = uniteMesureId;
    }

    public Long getComptePar() {
        return comptePar;
    }

    public void setComptePar(Long comptePar) {
        this.comptePar = comptePar;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}
