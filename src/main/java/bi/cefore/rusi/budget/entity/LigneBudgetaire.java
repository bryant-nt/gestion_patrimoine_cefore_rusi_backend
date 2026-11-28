// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Lignes budgétaires — table `lignes_budgetaires`.
 */
@Entity
@Table(name = "lignes_budgetaires")
public class LigneBudgetaire extends BaseEntity {

    @Column(name = "budget_id")
    private Long budgetId;

    @Column(name = "activite_ptba_id")
    private Long activitePtbaId;

    @Column(name = "programme_budgetaire_id")
    private Long programmeBudgetaireId;

    @Column(name = "classification_economique_id")
    private Long classificationEconomiqueId;

    @Column(name = "compte_comptable_id")
    private Long compteComptableId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "quantite_prevue", nullable = false)
    private BigDecimal quantitePrevue = BigDecimal.ZERO;

    @Column(name = "cout_unitaire", nullable = false)
    private BigDecimal coutUnitaire = BigDecimal.ZERO;

    @Column(name = "montant_initial", nullable = false)
    private BigDecimal montantInitial = BigDecimal.ZERO;

    @Column(name = "montant_revise", nullable = false)
    private BigDecimal montantRevise = BigDecimal.ZERO;

    @Column(name = "montant_engage", nullable = false)
    private BigDecimal montantEngage = BigDecimal.ZERO;

    @Column(name = "montant_liquide", nullable = false)
    private BigDecimal montantLiquide = BigDecimal.ZERO;

    @Column(name = "montant_ordonnance", nullable = false)
    private BigDecimal montantOrdonnance = BigDecimal.ZERO;

    @Column(name = "montant_paye", nullable = false)
    private BigDecimal montantPaye = BigDecimal.ZERO;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "statut", nullable = false)
    private String statut = "ACTIF";

    public Long getBudgetId() {
        return budgetId;
    }

    public void setBudgetId(Long budgetId) {
        this.budgetId = budgetId;
    }

    public Long getActivitePtbaId() {
        return activitePtbaId;
    }

    public void setActivitePtbaId(Long activitePtbaId) {
        this.activitePtbaId = activitePtbaId;
    }

    public Long getProgrammeBudgetaireId() {
        return programmeBudgetaireId;
    }

    public void setProgrammeBudgetaireId(Long programmeBudgetaireId) {
        this.programmeBudgetaireId = programmeBudgetaireId;
    }

    public Long getClassificationEconomiqueId() {
        return classificationEconomiqueId;
    }

    public void setClassificationEconomiqueId(Long classificationEconomiqueId) {
        this.classificationEconomiqueId = classificationEconomiqueId;
    }

    public Long getCompteComptableId() {
        return compteComptableId;
    }

    public void setCompteComptableId(Long compteComptableId) {
        this.compteComptableId = compteComptableId;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public BigDecimal getQuantitePrevue() {
        return quantitePrevue;
    }

    public void setQuantitePrevue(BigDecimal quantitePrevue) {
        this.quantitePrevue = quantitePrevue;
    }

    public BigDecimal getCoutUnitaire() {
        return coutUnitaire;
    }

    public void setCoutUnitaire(BigDecimal coutUnitaire) {
        this.coutUnitaire = coutUnitaire;
    }

    public BigDecimal getMontantInitial() {
        return montantInitial;
    }

    public void setMontantInitial(BigDecimal montantInitial) {
        this.montantInitial = montantInitial;
    }

    public BigDecimal getMontantRevise() {
        return montantRevise;
    }

    public void setMontantRevise(BigDecimal montantRevise) {
        this.montantRevise = montantRevise;
    }

    public BigDecimal getMontantEngage() {
        return montantEngage;
    }

    public void setMontantEngage(BigDecimal montantEngage) {
        this.montantEngage = montantEngage;
    }

    public BigDecimal getMontantLiquide() {
        return montantLiquide;
    }

    public void setMontantLiquide(BigDecimal montantLiquide) {
        this.montantLiquide = montantLiquide;
    }

    public BigDecimal getMontantOrdonnance() {
        return montantOrdonnance;
    }

    public void setMontantOrdonnance(BigDecimal montantOrdonnance) {
        this.montantOrdonnance = montantOrdonnance;
    }

    public BigDecimal getMontantPaye() {
        return montantPaye;
    }

    public void setMontantPaye(BigDecimal montantPaye) {
        this.montantPaye = montantPaye;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
