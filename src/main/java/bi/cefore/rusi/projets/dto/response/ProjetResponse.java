// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour projets.
 */
public class ProjetResponse {

    private Long id;
    private Long entiteId;
    private Long exerciceBudgetaireId;
    private String code;
    private String libelle;
    private String description;
    private String objectifGeneral;
    private String objectifSpecifique;
    private String typeProjet;
    private LocalDate dateDebut;
    private LocalDate dateFinPrevue;
    private LocalDate dateFinReelle;
    private BigDecimal budgetInitial;
    private BigDecimal budgetRevise;
    private Long deviseId;
    private Long bailleurPrincipalId;
    private Long responsableId;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getObjectifGeneral() {
        return objectifGeneral;
    }

    public void setObjectifGeneral(String objectifGeneral) {
        this.objectifGeneral = objectifGeneral;
    }

    public String getObjectifSpecifique() {
        return objectifSpecifique;
    }

    public void setObjectifSpecifique(String objectifSpecifique) {
        this.objectifSpecifique = objectifSpecifique;
    }

    public String getTypeProjet() {
        return typeProjet;
    }

    public void setTypeProjet(String typeProjet) {
        this.typeProjet = typeProjet;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFinPrevue() {
        return dateFinPrevue;
    }

    public void setDateFinPrevue(LocalDate dateFinPrevue) {
        this.dateFinPrevue = dateFinPrevue;
    }

    public LocalDate getDateFinReelle() {
        return dateFinReelle;
    }

    public void setDateFinReelle(LocalDate dateFinReelle) {
        this.dateFinReelle = dateFinReelle;
    }

    public BigDecimal getBudgetInitial() {
        return budgetInitial;
    }

    public void setBudgetInitial(BigDecimal budgetInitial) {
        this.budgetInitial = budgetInitial;
    }

    public BigDecimal getBudgetRevise() {
        return budgetRevise;
    }

    public void setBudgetRevise(BigDecimal budgetRevise) {
        this.budgetRevise = budgetRevise;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public Long getBailleurPrincipalId() {
        return bailleurPrincipalId;
    }

    public void setBailleurPrincipalId(Long bailleurPrincipalId) {
        this.bailleurPrincipalId = bailleurPrincipalId;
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
