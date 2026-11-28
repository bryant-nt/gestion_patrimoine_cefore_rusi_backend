// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.analytique.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour affectations analytiques.
 */
public class AffectationAnalytiqueResponse {

    private Long id;
    private Long entiteId;
    private Long axeAnalytiqueId;
    private Long centreCoutId;
    private Long projetId;
    private Long activiteProjetId;
    private Long pieceComptableLigneId;
    private Long ligneBudgetaireId;
    private String typeOperation;
    private String referenceOperation;
    private BigDecimal montantAffecte;
    private BigDecimal pourcentageAffectation;
    private Long deviseId;
    private LocalDate dateAffectation;
    private String commentaire;
    private Long affectePar;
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

    public Long getAxeAnalytiqueId() {
        return axeAnalytiqueId;
    }

    public void setAxeAnalytiqueId(Long axeAnalytiqueId) {
        this.axeAnalytiqueId = axeAnalytiqueId;
    }

    public Long getCentreCoutId() {
        return centreCoutId;
    }

    public void setCentreCoutId(Long centreCoutId) {
        this.centreCoutId = centreCoutId;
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

    public String getTypeOperation() {
        return typeOperation;
    }

    public void setTypeOperation(String typeOperation) {
        this.typeOperation = typeOperation;
    }

    public String getReferenceOperation() {
        return referenceOperation;
    }

    public void setReferenceOperation(String referenceOperation) {
        this.referenceOperation = referenceOperation;
    }

    public BigDecimal getMontantAffecte() {
        return montantAffecte;
    }

    public void setMontantAffecte(BigDecimal montantAffecte) {
        this.montantAffecte = montantAffecte;
    }

    public BigDecimal getPourcentageAffectation() {
        return pourcentageAffectation;
    }

    public void setPourcentageAffectation(BigDecimal pourcentageAffectation) {
        this.pourcentageAffectation = pourcentageAffectation;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public LocalDate getDateAffectation() {
        return dateAffectation;
    }

    public void setDateAffectation(LocalDate dateAffectation) {
        this.dateAffectation = dateAffectation;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public Long getAffectePar() {
        return affectePar;
    }

    public void setAffectePar(Long affectePar) {
        this.affectePar = affectePar;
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
