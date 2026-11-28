// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Demandes achat lignes — table `demandes_achat_lignes`.
 */
@Entity
@Table(name = "demandes_achat_lignes")
public class DemandeAchatLigne extends BaseEntity {

    @Column(name = "demande_achat_id", nullable = false)
    private Long demandeAchatId;

    @Column(name = "article_id")
    private Long articleId;

    @Column(name = "designation", nullable = false)
    private String designation;

    @Column(name = "description")
    private String description;

    @Column(name = "quantite", nullable = false)
    private BigDecimal quantite;

    @Column(name = "unite_mesure_id")
    private Long uniteMesureId;

    @Column(name = "prix_unitaire_estime", nullable = false)
    private BigDecimal prixUnitaireEstime = BigDecimal.ZERO;

    @Column(name = "montant_estime", nullable = false)
    private BigDecimal montantEstime = BigDecimal.ZERO;

    @Column(name = "budget_id")
    private Long budgetId;

    @Column(name = "ligne_budgetaire_id")
    private Long ligneBudgetaireId;

    @Column(name = "projet_id")
    private Long projetId;

    @Column(name = "observation")
    private String observation;

    @Column(name = "ordre_ligne", nullable = false)
    private Integer ordreLigne = Integer.valueOf(1);

    public Long getDemandeAchatId() {
        return demandeAchatId;
    }

    public void setDemandeAchatId(Long demandeAchatId) {
        this.demandeAchatId = demandeAchatId;
    }

    public Long getArticleId() {
        return articleId;
    }

    public void setArticleId(Long articleId) {
        this.articleId = articleId;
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

    public BigDecimal getPrixUnitaireEstime() {
        return prixUnitaireEstime;
    }

    public void setPrixUnitaireEstime(BigDecimal prixUnitaireEstime) {
        this.prixUnitaireEstime = prixUnitaireEstime;
    }

    public BigDecimal getMontantEstime() {
        return montantEstime;
    }

    public void setMontantEstime(BigDecimal montantEstime) {
        this.montantEstime = montantEstime;
    }

    public Long getBudgetId() {
        return budgetId;
    }

    public void setBudgetId(Long budgetId) {
        this.budgetId = budgetId;
    }

    public Long getLigneBudgetaireId() {
        return ligneBudgetaireId;
    }

    public void setLigneBudgetaireId(Long ligneBudgetaireId) {
        this.ligneBudgetaireId = ligneBudgetaireId;
    }

    public Long getProjetId() {
        return projetId;
    }

    public void setProjetId(Long projetId) {
        this.projetId = projetId;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }

    public Integer getOrdreLigne() {
        return ordreLigne;
    }

    public void setOrdreLigne(Integer ordreLigne) {
        this.ordreLigne = ordreLigne;
    }
}
