// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour dépenses éligibles.
 */
public class DepenseEligibleRequest {

    private Long entiteId;

    @NotNull(message = "Convention financement est obligatoire")
    private Long conventionFinancementId;

    private Long projetId;

    private Long activiteProjetId;

    private Long pieceComptableLigneId;

    private Long ligneBudgetaireId;

    private Long factureFournisseurId;

    @Size(max = 100)
    private String referenceDepense;

    @NotNull(message = "Date depense est obligatoire")
    private LocalDate dateDepense;

    @NotBlank(message = "Description est obligatoire")
    private String description;

    @Size(max = 100)
    private String categorieDepense;

    @NotNull(message = "Montant total est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantTotal;

    @NotNull(message = "Montant eligible est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantEligible;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantNonEligible;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantDeclare;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantRembourse;

    @NotNull(message = "Devise est obligatoire")
    private Long deviseId;

    private String motifEligibilite;

    @Size(max = 30)
    private String statut;

    private Long verifiePar;

    private LocalDateTime dateVerification;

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
}
