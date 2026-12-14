// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Articles — table `articles`.
 */
@Entity
@Table(name = "articles")
public class Article extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "categorie_article_id")
    private Long categorieArticleId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "code_analytique")
    private String codeAnalytique;

    @Column(name = "designation", nullable = false)
    private String designation;

    @Column(name = "description")
    private String description;

    @Column(name = "reference_fabricant")
    private String referenceFabricant;

    @Column(name = "code_barres")
    private String codeBarres;

    @Column(name = "unite_mesure_id", nullable = false)
    private Long uniteMesureId;

    @Column(name = "prix_achat_reference", nullable = false)
    private BigDecimal prixAchatReference = BigDecimal.ZERO;

    @Column(name = "prix_vente_reference", nullable = false)
    private BigDecimal prixVenteReference = BigDecimal.ZERO;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "stock_minimum", nullable = false)
    private BigDecimal stockMinimum = BigDecimal.ZERO;

    @Column(name = "stock_maximum")
    private BigDecimal stockMaximum;

    @Column(name = "stock_securite", nullable = false)
    private BigDecimal stockSecurite = BigDecimal.ZERO;

    @Column(name = "est_stockable", nullable = false)
    private Boolean estStockable = Boolean.TRUE;

    @Column(name = "est_perissable", nullable = false)
    private Boolean estPerissable = Boolean.FALSE;

    @Column(name = "gestion_par_lot", nullable = false)
    private Boolean gestionParLot = Boolean.FALSE;

    @Column(name = "gestion_par_serie", nullable = false)
    private Boolean gestionParSerie = Boolean.FALSE;

    @Column(name = "compte_stock_id")
    private Long compteStockId;

    @Column(name = "compte_charge_id")
    private Long compteChargeId;

    @Column(name = "est_actif", nullable = false)
    private Boolean estActif = Boolean.TRUE;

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

    public String getCodeAnalytique() {
        return codeAnalytique;
    }

    public void setCodeAnalytique(String codeAnalytique) {
        this.codeAnalytique = codeAnalytique;
    }
}
