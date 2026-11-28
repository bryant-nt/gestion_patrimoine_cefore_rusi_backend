// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Consommations production — table `consommations_production`.
 */
@Entity
@Table(name = "consommations_production")
public class ConsommationProduction extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "ordre_production_id", nullable = false)
    private Long ordreProductionId;

    @Column(name = "article_id", nullable = false)
    private Long articleId;

    @Column(name = "mouvement_stock_id")
    private Long mouvementStockId;

    @Column(name = "date_consommation", nullable = false)
    private LocalDateTime dateConsommation;

    @Column(name = "quantite_prevue", nullable = false)
    private BigDecimal quantitePrevue = BigDecimal.ZERO;

    @Column(name = "quantite_consommee", nullable = false)
    private BigDecimal quantiteConsommee;

    @Column(name = "unite_mesure_id")
    private Long uniteMesureId;

    @Column(name = "cout_unitaire", nullable = false)
    private BigDecimal coutUnitaire = BigDecimal.ZERO;

    @Column(name = "cout_total", nullable = false)
    private BigDecimal coutTotal;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "consomme_par", nullable = false)
    private Long consommePar;

    @Column(name = "observation")
    private String observation;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getOrdreProductionId() {
        return ordreProductionId;
    }

    public void setOrdreProductionId(Long ordreProductionId) {
        this.ordreProductionId = ordreProductionId;
    }

    public Long getArticleId() {
        return articleId;
    }

    public void setArticleId(Long articleId) {
        this.articleId = articleId;
    }

    public Long getMouvementStockId() {
        return mouvementStockId;
    }

    public void setMouvementStockId(Long mouvementStockId) {
        this.mouvementStockId = mouvementStockId;
    }

    public LocalDateTime getDateConsommation() {
        return dateConsommation;
    }

    public void setDateConsommation(LocalDateTime dateConsommation) {
        this.dateConsommation = dateConsommation;
    }

    public BigDecimal getQuantitePrevue() {
        return quantitePrevue;
    }

    public void setQuantitePrevue(BigDecimal quantitePrevue) {
        this.quantitePrevue = quantitePrevue;
    }

    public BigDecimal getQuantiteConsommee() {
        return quantiteConsommee;
    }

    public void setQuantiteConsommee(BigDecimal quantiteConsommee) {
        this.quantiteConsommee = quantiteConsommee;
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

    public BigDecimal getCoutTotal() {
        return coutTotal;
    }

    public void setCoutTotal(BigDecimal coutTotal) {
        this.coutTotal = coutTotal;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public Long getConsommePar() {
        return consommePar;
    }

    public void setConsommePar(Long consommePar) {
        this.consommePar = consommePar;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}
