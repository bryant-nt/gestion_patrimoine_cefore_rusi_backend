// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour lignes budgétaires.
 */
public class LigneBudgetaireResponse {

    private Long id;
    private Long budgetId;
    private Long activitePtbaId;
    private Long programmeBudgetaireId;
    private Long classificationEconomiqueId;
    private Long compteComptableId;
    private String code;
    private String libelle;
    private BigDecimal quantitePrevue;
    private BigDecimal coutUnitaire;
    private BigDecimal montantInitial;
    private BigDecimal montantRevise;
    private BigDecimal montantEngage;
    private BigDecimal montantLiquide;
    private BigDecimal montantOrdonnance;
    private BigDecimal montantPaye;
    private Long deviseId;
    private String statut;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long createdBy;
    private Long updatedBy;
    private Long version;
    private LocalDateTime deletedAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public Long getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }
}
