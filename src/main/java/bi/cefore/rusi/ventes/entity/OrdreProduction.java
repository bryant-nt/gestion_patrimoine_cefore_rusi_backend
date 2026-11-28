// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Ordres production — table `ordres_production`.
 */
@Entity
@Table(name = "ordres_production")
public class OrdreProduction extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "exercice_budgetaire_id", nullable = false)
    private Long exerciceBudgetaireId;

    @Column(name = "activite_production_id", nullable = false)
    private Long activiteProductionId;

    @Column(name = "article_vendu_id")
    private Long articleVenduId;

    @Column(name = "numero_ordre", nullable = false)
    private String numeroOrdre;

    @Column(name = "date_ordre", nullable = false)
    private LocalDate dateOrdre;

    @Column(name = "date_debut_prevue")
    private LocalDate dateDebutPrevue;

    @Column(name = "date_fin_prevue")
    private LocalDate dateFinPrevue;

    @Column(name = "date_debut_reelle")
    private LocalDate dateDebutReelle;

    @Column(name = "date_fin_reelle")
    private LocalDate dateFinReelle;

    @Column(name = "quantite_prevue", nullable = false)
    private BigDecimal quantitePrevue;

    @Column(name = "quantite_produite", nullable = false)
    private BigDecimal quantiteProduite = BigDecimal.ZERO;

    @Column(name = "unite_mesure_id")
    private Long uniteMesureId;

    @Column(name = "cout_previsionnel", nullable = false)
    private BigDecimal coutPrevisionnel = BigDecimal.ZERO;

    @Column(name = "cout_reel", nullable = false)
    private BigDecimal coutReel = BigDecimal.ZERO;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "responsable_id")
    private Long responsableId;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    @Column(name = "observation")
    private String observation;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getExerciceBudgetaireId() {
        return exerciceBudgetaireId;
    }

    public void setExerciceBudgetaireId(Long exerciceBudgetaireId) {
        this.exerciceBudgetaireId = exerciceBudgetaireId;
    }

    public Long getActiviteProductionId() {
        return activiteProductionId;
    }

    public void setActiviteProductionId(Long activiteProductionId) {
        this.activiteProductionId = activiteProductionId;
    }

    public Long getArticleVenduId() {
        return articleVenduId;
    }

    public void setArticleVenduId(Long articleVenduId) {
        this.articleVenduId = articleVenduId;
    }

    public String getNumeroOrdre() {
        return numeroOrdre;
    }

    public void setNumeroOrdre(String numeroOrdre) {
        this.numeroOrdre = numeroOrdre;
    }

    public LocalDate getDateOrdre() {
        return dateOrdre;
    }

    public void setDateOrdre(LocalDate dateOrdre) {
        this.dateOrdre = dateOrdre;
    }

    public LocalDate getDateDebutPrevue() {
        return dateDebutPrevue;
    }

    public void setDateDebutPrevue(LocalDate dateDebutPrevue) {
        this.dateDebutPrevue = dateDebutPrevue;
    }

    public LocalDate getDateFinPrevue() {
        return dateFinPrevue;
    }

    public void setDateFinPrevue(LocalDate dateFinPrevue) {
        this.dateFinPrevue = dateFinPrevue;
    }

    public LocalDate getDateDebutReelle() {
        return dateDebutReelle;
    }

    public void setDateDebutReelle(LocalDate dateDebutReelle) {
        this.dateDebutReelle = dateDebutReelle;
    }

    public LocalDate getDateFinReelle() {
        return dateFinReelle;
    }

    public void setDateFinReelle(LocalDate dateFinReelle) {
        this.dateFinReelle = dateFinReelle;
    }

    public BigDecimal getQuantitePrevue() {
        return quantitePrevue;
    }

    public void setQuantitePrevue(BigDecimal quantitePrevue) {
        this.quantitePrevue = quantitePrevue;
    }

    public BigDecimal getQuantiteProduite() {
        return quantiteProduite;
    }

    public void setQuantiteProduite(BigDecimal quantiteProduite) {
        this.quantiteProduite = quantiteProduite;
    }

    public Long getUniteMesureId() {
        return uniteMesureId;
    }

    public void setUniteMesureId(Long uniteMesureId) {
        this.uniteMesureId = uniteMesureId;
    }

    public BigDecimal getCoutPrevisionnel() {
        return coutPrevisionnel;
    }

    public void setCoutPrevisionnel(BigDecimal coutPrevisionnel) {
        this.coutPrevisionnel = coutPrevisionnel;
    }

    public BigDecimal getCoutReel() {
        return coutReel;
    }

    public void setCoutReel(BigDecimal coutReel) {
        this.coutReel = coutReel;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public Long getResponsableId() {
        return responsableId;
    }

    public void setResponsableId(Long responsableId) {
        this.responsableId = responsableId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}
