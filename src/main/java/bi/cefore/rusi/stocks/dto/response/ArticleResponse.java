// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour articles.
 */
public class ArticleResponse {

    private Long id;
    private Long entiteId;
    private Long categorieArticleId;
    private String code;

    private String codeAnalytique;
    private String designation;
    private String description;
    private String referenceFabricant;
    private String codeBarres;
    private Long uniteMesureId;
    private BigDecimal prixAchatReference;
    private BigDecimal prixVenteReference;
    private Long deviseId;
    private BigDecimal stockMinimum;
    private BigDecimal stockMaximum;
    private BigDecimal stockSecurite;
    private Boolean estStockable;
    private Boolean estPerissable;
    private Boolean gestionParLot;
    private Boolean gestionParSerie;
    private Long compteStockId;
    private Long compteChargeId;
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

    public Long getCategorieArticleId() {
        return categorieArticleId;
    }

    public void setCategorieArticleId(Long categorieArticleId) {
        this.categorieArticleId = categorieArticleId;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getReferenceFabricant() {
        return referenceFabricant;
    }

    public void setReferenceFabricant(String referenceFabricant) {
        this.referenceFabricant = referenceFabricant;
    }

    public String getCodeBarres() {
        return codeBarres;
    }

    public void setCodeBarres(String codeBarres) {
        this.codeBarres = codeBarres;
    }

    public Long getUniteMesureId() {
        return uniteMesureId;
    }

    public void setUniteMesureId(Long uniteMesureId) {
        this.uniteMesureId = uniteMesureId;
    }

    public BigDecimal getPrixAchatReference() {
        return prixAchatReference;
    }

    public void setPrixAchatReference(BigDecimal prixAchatReference) {
        this.prixAchatReference = prixAchatReference;
    }

    public BigDecimal getPrixVenteReference() {
        return prixVenteReference;
    }

    public void setPrixVenteReference(BigDecimal prixVenteReference) {
        this.prixVenteReference = prixVenteReference;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public BigDecimal getStockMinimum() {
        return stockMinimum;
    }

    public void setStockMinimum(BigDecimal stockMinimum) {
        this.stockMinimum = stockMinimum;
    }

    public BigDecimal getStockMaximum() {
        return stockMaximum;
    }

    public void setStockMaximum(BigDecimal stockMaximum) {
        this.stockMaximum = stockMaximum;
    }

    public BigDecimal getStockSecurite() {
        return stockSecurite;
    }

    public void setStockSecurite(BigDecimal stockSecurite) {
        this.stockSecurite = stockSecurite;
    }

    public Boolean getEstStockable() {
        return estStockable;
    }

    public void setEstStockable(Boolean estStockable) {
        this.estStockable = estStockable;
    }

    public Boolean getEstPerissable() {
        return estPerissable;
    }

    public void setEstPerissable(Boolean estPerissable) {
        this.estPerissable = estPerissable;
    }

    public Boolean getGestionParLot() {
        return gestionParLot;
    }

    public void setGestionParLot(Boolean gestionParLot) {
        this.gestionParLot = gestionParLot;
    }

    public Boolean getGestionParSerie() {
        return gestionParSerie;
    }

    public void setGestionParSerie(Boolean gestionParSerie) {
        this.gestionParSerie = gestionParSerie;
    }

    public Long getCompteStockId() {
        return compteStockId;
    }

    public void setCompteStockId(Long compteStockId) {
        this.compteStockId = compteStockId;
    }

    public Long getCompteChargeId() {
        return compteChargeId;
    }

    public void setCompteChargeId(Long compteChargeId) {
        this.compteChargeId = compteChargeId;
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

    public String getCodeAnalytique() {
        return codeAnalytique;
    }

    public void setCodeAnalytique(String codeAnalytique) {
        this.codeAnalytique = codeAnalytique;
    }
}
