// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Prévisions budgétaires — table `previsions_budgetaires`.
 */
@Entity
@Table(name = "previsions_budgetaires")
public class PrevisionBudgetaire extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "exercice_budgetaire_id")
    private Long exerciceBudgetaireId;

    @Column(name = "ligne_budgetaire_id")
    private Long ligneBudgetaireId;

    @Column(name = "projet_id")
    private Long projetId;

    @Column(name = "date_prevision", nullable = false)
    private LocalDate datePrevision;

    @Column(name = "periode")
    private String periode;

    @Column(name = "montant_prevu", nullable = false)
    private BigDecimal montantPrevu;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "version_prevision", nullable = false)
    private Integer versionPrevision = Integer.valueOf(1);

    @Column(name = "hypothese")
    private String hypothese;

    @Column(name = "statut", nullable = false)
    private String statut = "ACTIF";

    @Column(name = "cree_par")
    private Long creePar;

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

    public Long getLigneBudgetaireId() {
        return ligneBudgetaireId;
    }

    public void setLigneBudgetaireId(Long ligneBudgetaireId) {
        this.ligneBudgetaireId = ligneBudgetaireId;
    }

    public Long getProjetId() {
        return projetId;
    }

    public void setProjetId(Long projetId) {
        this.projetId = projetId;
    }

    public LocalDate getDatePrevision() {
        return datePrevision;
    }

    public void setDatePrevision(LocalDate datePrevision) {
        this.datePrevision = datePrevision;
    }

    public String getPeriode() {
        return periode;
    }

    public void setPeriode(String periode) {
        this.periode = periode;
    }

    public BigDecimal getMontantPrevu() {
        return montantPrevu;
    }

    public void setMontantPrevu(BigDecimal montantPrevu) {
        this.montantPrevu = montantPrevu;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public Integer getVersionPrevision() {
        return versionPrevision;
    }

    public void setVersionPrevision(Integer versionPrevision) {
        this.versionPrevision = versionPrevision;
    }

    public String getHypothese() {
        return hypothese;
    }

    public void setHypothese(String hypothese) {
        this.hypothese = hypothese;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getCreePar() {
        return creePar;
    }

    public void setCreePar(Long creePar) {
        this.creePar = creePar;
    }
}
