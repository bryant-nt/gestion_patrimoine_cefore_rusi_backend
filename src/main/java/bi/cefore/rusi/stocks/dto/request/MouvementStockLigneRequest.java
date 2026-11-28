// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour mouvements stock lignes.
 */
public class MouvementStockLigneRequest {

    @NotNull(message = "Mouvement stock est obligatoire")
    private Long mouvementStockId;

    @NotNull(message = "Article est obligatoire")
    private Long articleId;

    private Long emplacementSourceId;

    private Long emplacementDestinationId;

    private Long lotStockId;

    @NotNull(message = "Quantite est obligatoire")
    private BigDecimal quantite;

    @NotNull(message = "Unite mesure est obligatoire")
    private Long uniteMesureId;

    private BigDecimal coutUnitaire;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantTotal;

    private Long deviseId;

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
