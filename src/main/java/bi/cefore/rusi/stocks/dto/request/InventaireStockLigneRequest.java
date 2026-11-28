// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour inventaires stock lignes.
 */
public class InventaireStockLigneRequest {

    @NotNull(message = "Inventaire stock est obligatoire")
    private Long inventaireStockId;

    @NotNull(message = "Article est obligatoire")
    private Long articleId;

    private Long emplacementId;

    private Long lotStockId;

    @NotNull(message = "Quantite theorique est obligatoire")
    private BigDecimal quantiteTheorique;

    @NotNull(message = "Quantite physique est obligatoire")
    private BigDecimal quantitePhysique;

    @NotNull(message = "Ecart quantite est obligatoire")
    private BigDecimal ecartQuantite;

    private BigDecimal coutUnitaire;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantEcart;

    @NotNull(message = "Unite mesure est obligatoire")
    private Long uniteMesureId;

    private Long comptePar;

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
