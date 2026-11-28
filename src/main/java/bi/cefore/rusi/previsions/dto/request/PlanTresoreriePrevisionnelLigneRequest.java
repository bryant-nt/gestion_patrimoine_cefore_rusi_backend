// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour plans trésorerie prévisionnels lignes.
 */
public class PlanTresoreriePrevisionnelLigneRequest {

    @NotNull(message = "Plan trésorerie est obligatoire")
    private Long planTresorerieId;

    @NotNull(message = "Rubrique trésorerie est obligatoire")
    private Long rubriqueTresorerieId;

    @NotNull(message = "Date prevue est obligatoire")
    private LocalDate datePrevue;

    @NotBlank(message = "Type mouvement est obligatoire")
    @Size(max = 20)
    private String typeMouvement;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 200)
    private String libelle;

    @NotNull(message = "Montant prevu est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantPrevu;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantRealise;

    private BigDecimal ecart;

    @Size(max = 100)
    private String referenceOperation;

    private String observation;

    private Integer ordreAffichage;

    public Long getPlanTresorerieId() {
        return planTresorerieId;
    }

    public void setPlanTresorerieId(Long planTresorerieId) {
        this.planTresorerieId = planTresorerieId;
    }

    public Long getRubriqueTresorerieId() {
        return rubriqueTresorerieId;
    }

    public void setRubriqueTresorerieId(Long rubriqueTresorerieId) {
        this.rubriqueTresorerieId = rubriqueTresorerieId;
    }

    public LocalDate getDatePrevue() {
        return datePrevue;
    }

    public void setDatePrevue(LocalDate datePrevue) {
        this.datePrevue = datePrevue;
    }

    public String getTypeMouvement() {
        return typeMouvement;
    }

    public void setTypeMouvement(String typeMouvement) {
        this.typeMouvement = typeMouvement;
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

    public BigDecimal getMontantRealise() {
        return montantRealise;
    }

    public void setMontantRealise(BigDecimal montantRealise) {
        this.montantRealise = montantRealise;
    }

    public BigDecimal getEcart() {
        return ecart;
    }

    public void setEcart(BigDecimal ecart) {
        this.ecart = ecart;
    }

    public String getReferenceOperation() {
        return referenceOperation;
    }

    public void setReferenceOperation(String referenceOperation) {
        this.referenceOperation = referenceOperation;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }

    public Integer getOrdreAffichage() {
        return ordreAffichage;
    }

    public void setOrdreAffichage(Integer ordreAffichage) {
        this.ordreAffichage = ordreAffichage;
    }
}
