// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Historique valorisation — table `historique_valorisation`.
 */
@Entity
@Table(name = "historique_valorisation")
public class HistoriqueValorisation extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "exercice_comptable_id", nullable = false)
    private Long exerciceComptableId;

    @Column(name = "article_id", nullable = false)
    private Long articleId;

    @Column(name = "entrepot_id", nullable = false)
    private Long entrepotId;

    @Column(name = "methode_valorisation_id", nullable = false)
    private Long methodeValorisationId;

    @Column(name = "date_valorisation", nullable = false)
    private LocalDateTime dateValorisation;

    @Column(name = "quantite_stock", nullable = false)
    private BigDecimal quantiteStock;

    @Column(name = "cout_unitaire", nullable = false)
    private BigDecimal coutUnitaire;

    @Column(name = "valeur_totale", nullable = false)
    private BigDecimal valeurTotale;

    @Column(name = "devise_id", nullable = false)
    private Long deviseId;

    @Column(name = "reference_operation")
    private String referenceOperation;

    @Column(name = "calcule_par", nullable = false)
    private Long calculePar;

    @Column(name = "observation")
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
