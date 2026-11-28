// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour dépenses éligibles.
 */
public class DepenseEligibleResponse {

    private Long id;
    private Long entiteId;
    private Long conventionFinancementId;
    private Long projetId;
    private Long activiteProjetId;
    private Long pieceComptableLigneId;
    private Long ligneBudgetaireId;
    private Long factureFournisseurId;
    private String referenceDepense;
    private LocalDate dateDepense;
    private String description;
    private String categorieDepense;
    private BigDecimal montantTotal;
    private BigDecimal montantEligible;
    private BigDecimal montantNonEligible;
    private BigDecimal montantDeclare;
    private BigDecimal montantRembourse;
    private Long deviseId;
    private String motifEligibilite;
    private String statut;
    private Long verifiePar;
    private LocalDateTime dateVerification;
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

    public Long getConventionFinancementId() {
        return conventionFinancementId;
    }

    public void setConventionFinancementId(Long conventionFinancementId) {
        this.conventionFinancementId = conventionFinancementId;
    }

    public Long getProjetId() {
        return projetId;
    }

    public void setProjetId(Long projetId) {
        this.projetId = projetId;
    }

    public Long getActiviteProjetId() {
        return activiteProjetId;
    }

    public void setActiviteProjetId(Long activiteProjetId) {
        this.activiteProjetId = activiteProjetId;
    }

    public Long getPieceComptableLigneId() {
        return pieceComptableLigneId;
    }

    public void setPieceComptableLigneId(Long pieceComptableLigneId) {
        this.pieceComptableLigneId = pieceComptableLigneId;
    }

    public Long getLigneBudgetaireId() {
        return ligneBudgetaireId;
    }

    public void setLigneBudgetaireId(Long ligneBudgetaireId) {
        this.ligneBudgetaireId = ligneBudgetaireId;
    }

    public Long getFactureFournisseurId() {
        return factureFournisseurId;
    }

    public void setFactureFournisseurId(Long factureFournisseurId) {
        this.factureFournisseurId = factureFournisseurId;
    }

    public String getReferenceDepense() {
        return referenceDepense;
    }

    public void setReferenceDepense(String referenceDepense) {
        this.referenceDepense = referenceDepense;
    }

    public LocalDate getDateDepense() {
        return dateDepense;
    }

    public void setDateDepense(LocalDate dateDepense) {
        this.dateDepense = dateDepense;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategorieDepense() {
        return categorieDepense;
    }

    public void setCategorieDepense(String categorieDepense) {
        this.categorieDepense = categorieDepense;
    }

    public BigDecimal getMontantTotal() {
        return montantTotal;
    }

    public void setMontantTotal(BigDecimal montantTotal) {
        this.montantTotal = montantTotal;
    }

    public BigDecimal getMontantEligible() {
        return montantEligible;
    }

    public void setMontantEligible(BigDecimal montantEligible) {
        this.montantEligible = montantEligible;
    }

    public BigDecimal getMontantNonEligible() {
        return montantNonEligible;
    }

    public void setMontantNonEligible(BigDecimal montantNonEligible) {
        this.montantNonEligible = montantNonEligible;
    }

    public BigDecimal getMontantDeclare() {
        return montantDeclare;
    }

    public void setMontantDeclare(BigDecimal montantDeclare) {
        this.montantDeclare = montantDeclare;
    }

    public BigDecimal getMontantRembourse() {
        return montantRembourse;
    }

    public void setMontantRembourse(BigDecimal montantRembourse) {
        this.montantRembourse = montantRembourse;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public String getMotifEligibilite() {
        return motifEligibilite;
    }

    public void setMotifEligibilite(String motifEligibilite) {
        this.motifEligibilite = motifEligibilite;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getVerifiePar() {
        return verifiePar;
    }

    public void setVerifiePar(Long verifiePar) {
        this.verifiePar = verifiePar;
    }

    public LocalDateTime getDateVerification() {
        return dateVerification;
    }

    public void setDateVerification(LocalDateTime dateVerification) {
        this.dateVerification = dateVerification;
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
