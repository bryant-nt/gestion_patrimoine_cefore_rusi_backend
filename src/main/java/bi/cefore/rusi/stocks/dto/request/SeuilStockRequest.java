// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.dto.request;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour seuils stock.
 */
public class SeuilStockRequest {

    private Long entiteId;

    @NotNull(message = "Article est obligatoire")
    private Long articleId;

    @NotNull(message = "Entrepot est obligatoire")
    private Long entrepotId;

    private BigDecimal quantiteMinimale;

    private BigDecimal quantiteMaximale;

    private BigDecimal stockSecurite;

    private BigDecimal pointCommande;

    private BigDecimal quantiteReapprovisionnement;

    private Integer delaiApprovisionnement;

    private Boolean estActif;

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
