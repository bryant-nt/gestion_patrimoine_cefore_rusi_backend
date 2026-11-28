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
 * Avances — table `avances`.
 */
@Entity
@Table(name = "avances")
public class Avance extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "exercice_budgetaire_id", nullable = false)
    private Long exerciceBudgetaireId;

    @Column(name = "beneficiaire_id")
    private Long beneficiaireId;

    @Column(name = "employe_id")
    private Long employeId;

    @Column(name = "ligne_budgetaire_id")
    private Long ligneBudgetaireId;

    @Column(name = "numero_avance", nullable = false)
    private String numeroAvance;

    @Column(name = "date_avance", nullable = false)
    private LocalDate dateAvance;

    @Column(name = "date_echeance_justification")
    private LocalDate dateEcheanceJustification;

    @Column(name = "objet", nullable = false)
    private String objet;

    @Column(name = "montant_accorde", nullable = false)
    private BigDecimal montantAccorde;

    @Column(name = "montant_justifie", nullable = false)
    private BigDecimal montantJustifie = BigDecimal.ZERO;

    @Column(name = "montant_rembourse", nullable = false)
    private BigDecimal montantRembourse = BigDecimal.ZERO;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "mode_paiement_id")
    private Long modePaiementId;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    @Column(name = "accorde_par")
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
