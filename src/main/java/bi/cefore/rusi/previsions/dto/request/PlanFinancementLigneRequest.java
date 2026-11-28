// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour plans financement lignes.
 */
public class PlanFinancementLigneRequest {

    @NotNull(message = "Plan financement est obligatoire")
    private Long planFinancementId;

    @NotNull(message = "Source financement est obligatoire")
    private Long sourceFinancementId;

    private Long besoinFinancementId;

    private Long conventionFinancementId;

    @Size(max = 200)
    private String libelle;

    @NotNull(message = "Montant prevu est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantPrevu;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantConfirme;

    @NotNull(message = "Devise est obligatoire")
    private Long deviseId;

    private LocalDate dateDebutPrevue;

    private LocalDate dateFinPrevue;

    @Size(max = 30)
    private String statut;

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
