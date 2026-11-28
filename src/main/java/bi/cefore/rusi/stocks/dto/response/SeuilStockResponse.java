// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour seuils stock.
 */
public class SeuilStockResponse {

    private Long id;
    private Long entiteId;
    private Long articleId;
    private Long entrepotId;
    private BigDecimal quantiteMinimale;
    private BigDecimal quantiteMaximale;
    private BigDecimal stockSecurite;
    private BigDecimal pointCommande;
    private BigDecimal quantiteReapprovisionnement;
    private Integer delaiApprovisionnement;
    private Boolean estActif;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long createdBy;
    private Long updatedBy;
    private Long version;
    private LocalDateTime deletedAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public Long getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }
}
