// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour articles.
 */
public class ArticleRequest {

    private Long entiteId;

    private Long categorieArticleId;

    @NotBlank(message = "Code est obligatoire")
    @Size(max = 50)
    private String code;

    private String codeAnalytique;

    @NotBlank(message = "Designation est obligatoire")
    @Size(max = 255)
    private String designation;

    private String description;

    @Size(max = 100)
    private String referenceFabricant;

    @Size(max = 100)
    private String codeBarres;

    @NotNull(message = "Unite mesure est obligatoire")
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
