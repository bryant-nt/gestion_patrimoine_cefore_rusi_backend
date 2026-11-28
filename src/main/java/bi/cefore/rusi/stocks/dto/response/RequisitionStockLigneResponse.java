// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour réquisitions stock lignes.
 */
public class RequisitionStockLigneResponse {

    private Long id;
    private Long requisitionStockId;
    private Long articleId;
    private BigDecimal quantiteDemandee;
    private BigDecimal quantiteDisponible;
    private BigDecimal quantiteAccordee;
    private BigDecimal quantiteServie;
    private Long uniteMesureId;
    private String observation;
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
