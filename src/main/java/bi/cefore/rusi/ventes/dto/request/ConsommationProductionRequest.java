// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.dto.request;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour consommations production.
 */
public class ConsommationProductionRequest {

    private Long entiteId;

    @NotNull(message = "Ordre production est obligatoire")
    private Long ordreProductionId;

    @NotNull(message = "Article est obligatoire")
    private Long articleId;

    private Long mouvementStockId;

    private LocalDateTime dateConsommation;

    private BigDecimal quantitePrevue;

    @NotNull(message = "Quantite consommee est obligatoire")
    private BigDecimal quantiteConsommee;

    private Long uniteMesureId;

    private BigDecimal coutUnitaire;

    @NotNull(message = "Cout total est obligatoire")
    private BigDecimal coutTotal;

    private Long deviseId;

    private Long consommePar;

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
