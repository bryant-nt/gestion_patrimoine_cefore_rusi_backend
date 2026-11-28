// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.analytique.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour affectations analytiques.
 */
public class AffectationAnalytiqueRequest {

    private Long entiteId;

    private Long axeAnalytiqueId;

    private Long centreCoutId;

    private Long projetId;

    private Long activiteProjetId;

    private Long pieceComptableLigneId;

    private Long ligneBudgetaireId;

    @NotBlank(message = "Type opération est obligatoire")
    @Size(max = 50)
    private String typeOperation;

    @Size(max = 100)
    private String referenceOperation;

    @NotNull(message = "Montant affecte est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantAffecte;

    private BigDecimal pourcentageAffectation;

    private Long deviseId;

    @NotNull(message = "Date affectation est obligatoire")
    private LocalDate dateAffectation;

    private String commentaire;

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
