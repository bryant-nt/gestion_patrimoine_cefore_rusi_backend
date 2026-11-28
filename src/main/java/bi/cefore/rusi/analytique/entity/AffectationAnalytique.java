// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.analytique.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Affectations analytiques — table `affectations_analytiques`.
 */
@Entity
@Table(name = "affectations_analytiques")
public class AffectationAnalytique extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "axe_analytique_id")
    private Long axeAnalytiqueId;

    @Column(name = "centre_cout_id")
    private Long centreCoutId;

    @Column(name = "projet_id")
    private Long projetId;

    @Column(name = "activite_projet_id")
    private Long activiteProjetId;

    @Column(name = "piece_comptable_ligne_id")
    private Long pieceComptableLigneId;

    @Column(name = "ligne_budgetaire_id")
    private Long ligneBudgetaireId;

    @Column(name = "type_operation", nullable = false)
    private String typeOperation;

    @Column(name = "reference_operation")
    private String referenceOperation;

    @Column(name = "montant_affecte", nullable = false)
    private BigDecimal montantAffecte;

    @Column(name = "pourcentage_affectation")
    private BigDecimal pourcentageAffectation;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "date_affectation", nullable = false)
    private LocalDate dateAffectation;

    @Column(name = "commentaire")
    private String commentaire;

    @Column(name = "affecte_par")
    private Long affectePar;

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
}
