// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour prévisions budgétaires.
 */
public class PrevisionBudgetaireRequest {

    private Long entiteId;

    private Long exerciceBudgetaireId;

    private Long ligneBudgetaireId;

    private Long projetId;

    @NotNull(message = "Date prévision est obligatoire")
    private LocalDate datePrevision;

    @Size(max = 30)
    private String periode;

    @NotNull(message = "Montant prevu est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantPrevu;

    private Long deviseId;

    private Integer versionPrevision;

    private String hypothese;

    @Size(max = 30)
    private String statut;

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
