// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Plans financement lignes — table `plans_financement_lignes`.
 */
@Entity
@Table(name = "plans_financement_lignes")
public class PlanFinancementLigne extends BaseEntity {

    @Column(name = "plan_financement_id", nullable = false)
    private Long planFinancementId;

    @Column(name = "source_financement_id", nullable = false)
    private Long sourceFinancementId;

    @Column(name = "besoin_financement_id")
    private Long besoinFinancementId;

    @Column(name = "convention_financement_id")
    private Long conventionFinancementId;

    @Column(name = "libelle")
    private String libelle;

    @Column(name = "montant_prevu", nullable = false)
    private BigDecimal montantPrevu;

    @Column(name = "montant_confirme", nullable = false)
    private BigDecimal montantConfirme = BigDecimal.ZERO;

    @Column(name = "devise_id", nullable = false)
    private Long deviseId;

    @Column(name = "date_debut_prevue")
    private LocalDate dateDebutPrevue;

    @Column(name = "date_fin_prevue")
    private LocalDate dateFinPrevue;

    @Column(name = "statut")
    private String statut = "PREVU";

    @Column(name = "observation")
    private String observation;

    public Long getPlanFinancementId() {
        return planFinancementId;
    }

    public void setPlanFinancementId(Long planFinancementId) {
        this.planFinancementId = planFinancementId;
    }

    public Long getSourceFinancementId() {
        return sourceFinancementId;
    }

    public void setSourceFinancementId(Long sourceFinancementId) {
        this.sourceFinancementId = sourceFinancementId;
    }

    public Long getBesoinFinancementId() {
        return besoinFinancementId;
    }

    public void setBesoinFinancementId(Long besoinFinancementId) {
        this.besoinFinancementId = besoinFinancementId;
    }

    public Long getConventionFinancementId() {
        return conventionFinancementId;
    }

    public void setConventionFinancementId(Long conventionFinancementId) {
        this.conventionFinancementId = conventionFinancementId;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public BigDecimal getMontantPrevu() {
        return montantPrevu;
    }

    public void setMontantPrevu(BigDecimal montantPrevu) {
        this.montantPrevu = montantPrevu;
    }

    public BigDecimal getMontantConfirme() {
        return montantConfirme;
    }

    public void setMontantConfirme(BigDecimal montantConfirme) {
        this.montantConfirme = montantConfirme;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public LocalDate getDateDebutPrevue() {
        return dateDebutPrevue;
    }

    public void setDateDebutPrevue(LocalDate dateDebutPrevue) {
        this.dateDebutPrevue = dateDebutPrevue;
    }

    public LocalDate getDateFinPrevue() {
        return dateFinPrevue;
    }

    public void setDateFinPrevue(LocalDate dateFinPrevue) {
        this.dateFinPrevue = dateFinPrevue;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}
