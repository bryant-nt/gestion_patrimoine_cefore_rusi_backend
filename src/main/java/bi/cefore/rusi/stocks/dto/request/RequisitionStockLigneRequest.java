// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.dto.request;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour réquisitions stock lignes.
 */
public class RequisitionStockLigneRequest {

    @NotNull(message = "Requisition stock est obligatoire")
    private Long requisitionStockId;

    @NotNull(message = "Article est obligatoire")
    private Long articleId;

    @NotNull(message = "Quantite demandee est obligatoire")
    private BigDecimal quantiteDemandee;

    private BigDecimal quantiteDisponible;

    private BigDecimal quantiteAccordee;

    private BigDecimal quantiteServie;

    @NotNull(message = "Unite mesure est obligatoire")
    private Long uniteMesureId;

    private String observation;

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
}
