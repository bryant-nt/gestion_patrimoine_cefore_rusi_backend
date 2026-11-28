// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour ordres paiement.
 */
public class OrdrePaiementResponse {

    private Long id;
    private Long entiteId;
    private Long exerciceBudgetaireId;
    private Long liquidationId;
    private Long ordonnancementId;
    private Long tiersBeneficiaireId;
    private Long compteBancaireId;
    private Long caisseId;
    private Long modePaiementId;
    private String numeroOrdre;
    private LocalDate dateOrdre;
    private String objet;
    private BigDecimal montant;
    private Long deviseId;
    private String referencePaiement;
    private LocalDate dateEcheance;
    private String statut;
    private Long preparePar;
    private Long autorisePar;
    private LocalDateTime dateAutorisation;
    private Long rejetePar;
    private String motifRejet;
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
