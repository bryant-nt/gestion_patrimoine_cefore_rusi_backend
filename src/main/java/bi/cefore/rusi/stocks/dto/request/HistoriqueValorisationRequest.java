// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour historique valorisation.
 */
public class HistoriqueValorisationRequest {

    private Long entiteId;

    private Long exerciceComptableId;

    @NotNull(message = "Article est obligatoire")
    private Long articleId;

    @NotNull(message = "Entrepot est obligatoire")
    private Long entrepotId;

    @NotNull(message = "Methode valorisation est obligatoire")
    private Long methodeValorisationId;

    private LocalDateTime dateValorisation;

    @NotNull(message = "Quantite stock est obligatoire")
    private BigDecimal quantiteStock;

    @NotNull(message = "Cout unitaire est obligatoire")
    private BigDecimal coutUnitaire;

    @NotNull(message = "Valeur totale est obligatoire")
    private BigDecimal valeurTotale;

    @NotNull(message = "Devise est obligatoire")
    private Long deviseId;

    @Size(max = 100)
    private String referenceOperation;

    private Long calculePar;

    private String observation;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getExerciceComptableId() {
        return exerciceComptableId;
    }

    public void setExerciceComptableId(Long exerciceComptableId) {
        this.exerciceComptableId = exerciceComptableId;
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

    public Long getMethodeValorisationId() {
        return methodeValorisationId;
    }

    public void setMethodeValorisationId(Long methodeValorisationId) {
        this.methodeValorisationId = methodeValorisationId;
    }

    public LocalDateTime getDateValorisation() {
        return dateValorisation;
    }

    public void setDateValorisation(LocalDateTime dateValorisation) {
        this.dateValorisation = dateValorisation;
    }

    public BigDecimal getQuantiteStock() {
        return quantiteStock;
    }

    public void setQuantiteStock(BigDecimal quantiteStock) {
        this.quantiteStock = quantiteStock;
    }

    public BigDecimal getCoutUnitaire() {
        return coutUnitaire;
    }

    public void setCoutUnitaire(BigDecimal coutUnitaire) {
        this.coutUnitaire = coutUnitaire;
    }

    public BigDecimal getValeurTotale() {
        return valeurTotale;
    }

    public void setValeurTotale(BigDecimal valeurTotale) {
        this.valeurTotale = valeurTotale;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public String getReferenceOperation() {
        return referenceOperation;
    }

    public void setReferenceOperation(String referenceOperation) {
        this.referenceOperation = referenceOperation;
    }

    public Long getCalculePar() {
        return calculePar;
    }

    public void setCalculePar(Long calculePar) {
        this.calculePar = calculePar;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}
