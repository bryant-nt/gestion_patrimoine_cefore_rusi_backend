// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Dépenses éligibles — table `depenses_eligibles`.
 */
@Entity
@Table(name = "depenses_eligibles")
public class DepenseEligible extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "convention_financement_id", nullable = false)
    private Long conventionFinancementId;

    @Column(name = "projet_id")
    private Long projetId;

    @Column(name = "activite_projet_id")
    private Long activiteProjetId;

    @Column(name = "piece_comptable_ligne_id")
    private Long pieceComptableLigneId;

    @Column(name = "ligne_budgetaire_id")
    private Long ligneBudgetaireId;

    @Column(name = "facture_fournisseur_id")
    private Long factureFournisseurId;

    @Column(name = "reference_depense")
    private String referenceDepense;

    @Column(name = "date_depense", nullable = false)
    private LocalDate dateDepense;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "categorie_depense")
    private String categorieDepense;

    @Column(name = "montant_total", nullable = false)
    private BigDecimal montantTotal;

    @Column(name = "montant_eligible", nullable = false)
    private BigDecimal montantEligible;

    @Column(name = "montant_non_eligible", nullable = false)
    private BigDecimal montantNonEligible = BigDecimal.ZERO;

    @Column(name = "montant_declare", nullable = false)
    private BigDecimal montantDeclare = BigDecimal.ZERO;

    @Column(name = "montant_rembourse", nullable = false)
    private BigDecimal montantRembourse = BigDecimal.ZERO;

    @Column(name = "devise_id", nullable = false)
    private Long deviseId;

    @Column(name = "motif_eligibilite")
    private String motifEligibilite;

    @Column(name = "statut")
    private String statut = "A_VERIFIER";

    @Column(name = "verifie_par")
    private Long verifiePar;

    @Column(name = "date_verification")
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
