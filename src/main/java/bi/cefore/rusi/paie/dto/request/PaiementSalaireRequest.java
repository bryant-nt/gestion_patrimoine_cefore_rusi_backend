// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour paiements salaires.
 */
public class PaiementSalaireRequest {

    private Long entiteId;

    @NotNull(message = "Bulletin paie est obligatoire")
    private Long bulletinPaieId;

    @NotNull(message = "Employé est obligatoire")
    private Long employeId;

    @Size(max = 50)
    private String numeroPaiement;

    @NotNull(message = "Date paiement est obligatoire")
    private LocalDate datePaiement;

    @NotNull(message = "Montant à payer est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantAPayer;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantPaye;

    private Long deviseId;

    private Long modePaiementId;

    private Long compteBancaireId;

    @Size(max = 150)
    private String referenceTransaction;

    private Long paiementTresorerieId;

    @Pattern(regexp = "EN_ATTENTE|EN_COURS|PARTIEL|PAYE|REJETE|ANNULE", message = "Valeurs autorisées : EN_ATTENTE, EN_COURS, PARTIEL, PAYE, REJETE, ANNULE")
    private String statut;

    private Long executePar;

    private Long confirmePar;

    private LocalDateTime dateConfirmation;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getBulletinPaieId() {
        return bulletinPaieId;
    }

    public void setBulletinPaieId(Long bulletinPaieId) {
        this.bulletinPaieId = bulletinPaieId;
    }

    public Long getEmployeId() {
        return employeId;
    }

    public void setEmployeId(Long employeId) {
        this.employeId = employeId;
    }

    public String getNumeroPaiement() {
        return numeroPaiement;
    }

    public void setNumeroPaiement(String numeroPaiement) {
        this.numeroPaiement = numeroPaiement;
    }

    public LocalDate getDatePaiement() {
        return datePaiement;
    }

    public void setDatePaiement(LocalDate datePaiement) {
        this.datePaiement = datePaiement;
    }

    public BigDecimal getMontantAPayer() {
        return montantAPayer;
    }

    public void setMontantAPayer(BigDecimal montantAPayer) {
        this.montantAPayer = montantAPayer;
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

    public Long getModePaiementId() {
        return modePaiementId;
    }

    public void setModePaiementId(Long modePaiementId) {
        this.modePaiementId = modePaiementId;
    }

    public Long getCompteBancaireId() {
        return compteBancaireId;
    }

    public void setCompteBancaireId(Long compteBancaireId) {
        this.compteBancaireId = compteBancaireId;
    }

    public String getReferenceTransaction() {
        return referenceTransaction;
    }

    public void setReferenceTransaction(String referenceTransaction) {
        this.referenceTransaction = referenceTransaction;
    }

    public Long getPaiementTresorerieId() {
        return paiementTresorerieId;
    }

    public void setPaiementTresorerieId(Long paiementTresorerieId) {
        this.paiementTresorerieId = paiementTresorerieId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getExecutePar() {
        return executePar;
    }

    public void setExecutePar(Long executePar) {
        this.executePar = executePar;
    }

    public Long getConfirmePar() {
        return confirmePar;
    }

    public void setConfirmePar(Long confirmePar) {
        this.confirmePar = confirmePar;
    }

    public LocalDateTime getDateConfirmation() {
        return dateConfirmation;
    }

    public void setDateConfirmation(LocalDateTime dateConfirmation) {
        this.dateConfirmation = dateConfirmation;
    }
}
