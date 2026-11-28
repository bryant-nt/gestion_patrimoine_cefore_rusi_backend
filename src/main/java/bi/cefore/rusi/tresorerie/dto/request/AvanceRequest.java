// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour avances.
 */
public class AvanceRequest {

    private Long entiteId;

    private Long exerciceBudgetaireId;

    private Long beneficiaireId;

    private Long employeId;

    private Long ligneBudgetaireId;

    @Size(max = 50)
    private String numeroAvance;

    @NotNull(message = "Date avance est obligatoire")
    private LocalDate dateAvance;

    private LocalDate dateEcheanceJustification;

    @NotBlank(message = "Objet est obligatoire")
    @Size(max = 255)
    private String objet;

    @NotNull(message = "Montant accorde est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantAccorde;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantJustifie;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantRembourse;

    private Long deviseId;

    private Long modePaiementId;

    @Size(max = 30)
    private String statut;

    private Long accordePar;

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

    public Long getBeneficiaireId() {
        return beneficiaireId;
    }

    public void setBeneficiaireId(Long beneficiaireId) {
        this.beneficiaireId = beneficiaireId;
    }

    public Long getEmployeId() {
        return employeId;
    }

    public void setEmployeId(Long employeId) {
        this.employeId = employeId;
    }

    public Long getLigneBudgetaireId() {
        return ligneBudgetaireId;
    }

    public void setLigneBudgetaireId(Long ligneBudgetaireId) {
        this.ligneBudgetaireId = ligneBudgetaireId;
    }

    public String getNumeroAvance() {
        return numeroAvance;
    }

    public void setNumeroAvance(String numeroAvance) {
        this.numeroAvance = numeroAvance;
    }

    public LocalDate getDateAvance() {
        return dateAvance;
    }

    public void setDateAvance(LocalDate dateAvance) {
        this.dateAvance = dateAvance;
    }

    public LocalDate getDateEcheanceJustification() {
        return dateEcheanceJustification;
    }

    public void setDateEcheanceJustification(LocalDate dateEcheanceJustification) {
        this.dateEcheanceJustification = dateEcheanceJustification;
    }

    public String getObjet() {
        return objet;
    }

    public void setObjet(String objet) {
        this.objet = objet;
    }

    public BigDecimal getMontantAccorde() {
        return montantAccorde;
    }

    public void setMontantAccorde(BigDecimal montantAccorde) {
        this.montantAccorde = montantAccorde;
    }

    public BigDecimal getMontantJustifie() {
        return montantJustifie;
    }

    public void setMontantJustifie(BigDecimal montantJustifie) {
        this.montantJustifie = montantJustifie;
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

    public Long getModePaiementId() {
        return modePaiementId;
    }

    public void setModePaiementId(Long modePaiementId) {
        this.modePaiementId = modePaiementId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getAccordePar() {
        return accordePar;
    }

    public void setAccordePar(Long accordePar) {
        this.accordePar = accordePar;
    }
}
