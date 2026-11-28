// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Ordres paiement — table `ordres_paiement`.
 */
@Entity
@Table(name = "ordres_paiement")
public class OrdrePaiement extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "exercice_budgetaire_id", nullable = false)
    private Long exerciceBudgetaireId;

    @Column(name = "liquidation_id")
    private Long liquidationId;

    @Column(name = "ordonnancement_id")
    private Long ordonnancementId;

    @Column(name = "tiers_beneficiaire_id")
    private Long tiersBeneficiaireId;

    @Column(name = "compte_bancaire_id")
    private Long compteBancaireId;

    @Column(name = "caisse_id")
    private Long caisseId;

    @Column(name = "mode_paiement_id")
    private Long modePaiementId;

    @Column(name = "numero_ordre", nullable = false)
    private String numeroOrdre;

    @Column(name = "date_ordre", nullable = false)
    private LocalDate dateOrdre;

    @Column(name = "objet", nullable = false)
    private String objet;

    @Column(name = "montant", nullable = false)
    private BigDecimal montant;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "reference_paiement")
    private String referencePaiement;

    @Column(name = "date_echeance")
    private LocalDate dateEcheance;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    @Column(name = "prepare_par")
    private Long preparePar;

    @Column(name = "autorise_par")
    private Long autorisePar;

    @Column(name = "date_autorisation")
    private LocalDateTime dateAutorisation;

    @Column(name = "rejete_par")
    private Long rejetePar;

    @Column(name = "motif_rejet")
    private String motifRejet;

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

    public Long getLiquidationId() {
        return liquidationId;
    }

    public void setLiquidationId(Long liquidationId) {
        this.liquidationId = liquidationId;
    }

    public Long getOrdonnancementId() {
        return ordonnancementId;
    }

    public void setOrdonnancementId(Long ordonnancementId) {
        this.ordonnancementId = ordonnancementId;
    }

    public Long getTiersBeneficiaireId() {
        return tiersBeneficiaireId;
    }

    public void setTiersBeneficiaireId(Long tiersBeneficiaireId) {
        this.tiersBeneficiaireId = tiersBeneficiaireId;
    }

    public Long getCompteBancaireId() {
        return compteBancaireId;
    }

    public void setCompteBancaireId(Long compteBancaireId) {
        this.compteBancaireId = compteBancaireId;
    }

    public Long getCaisseId() {
        return caisseId;
    }

    public void setCaisseId(Long caisseId) {
        this.caisseId = caisseId;
    }

    public Long getModePaiementId() {
        return modePaiementId;
    }

    public void setModePaiementId(Long modePaiementId) {
        this.modePaiementId = modePaiementId;
    }

    public String getNumeroOrdre() {
        return numeroOrdre;
    }

    public void setNumeroOrdre(String numeroOrdre) {
        this.numeroOrdre = numeroOrdre;
    }

    public LocalDate getDateOrdre() {
        return dateOrdre;
    }

    public void setDateOrdre(LocalDate dateOrdre) {
        this.dateOrdre = dateOrdre;
    }

    public String getObjet() {
        return objet;
    }

    public void setObjet(String objet) {
        this.objet = objet;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public void setMontant(BigDecimal montant) {
        this.montant = montant;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public String getReferencePaiement() {
        return referencePaiement;
    }

    public void setReferencePaiement(String referencePaiement) {
        this.referencePaiement = referencePaiement;
    }

    public LocalDate getDateEcheance() {
        return dateEcheance;
    }

    public void setDateEcheance(LocalDate dateEcheance) {
        this.dateEcheance = dateEcheance;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getPreparePar() {
        return preparePar;
    }

    public void setPreparePar(Long preparePar) {
        this.preparePar = preparePar;
    }

    public Long getAutorisePar() {
        return autorisePar;
    }

    public void setAutorisePar(Long autorisePar) {
        this.autorisePar = autorisePar;
    }

    public LocalDateTime getDateAutorisation() {
        return dateAutorisation;
    }

    public void setDateAutorisation(LocalDateTime dateAutorisation) {
        this.dateAutorisation = dateAutorisation;
    }

    public Long getRejetePar() {
        return rejetePar;
    }

    public void setRejetePar(Long rejetePar) {
        this.rejetePar = rejetePar;
    }

    public String getMotifRejet() {
        return motifRejet;
    }

    public void setMotifRejet(String motifRejet) {
        this.motifRejet = motifRejet;
    }
}
