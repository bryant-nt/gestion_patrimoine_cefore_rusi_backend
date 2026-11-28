// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour cotisations paie.
 */
public class CotisationPaieRequest {

    private Long entiteId;

    @NotNull(message = "Bulletin paie est obligatoire")
    private Long bulletinPaieId;

    @NotNull(message = "Taux cotisation est obligatoire")
    private Long tauxCotisationId;

    private Long organismeId;

    @NotNull(message = "Base cotisation est obligatoire")
    private BigDecimal baseCotisation;

    private BigDecimal tauxSalarial;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantSalarial;

    private BigDecimal tauxPatronal;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantPatronal;

    private Long deviseId;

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

    public Long getTauxCotisationId() {
        return tauxCotisationId;
    }

    public void setTauxCotisationId(Long tauxCotisationId) {
        this.tauxCotisationId = tauxCotisationId;
    }

    public Long getOrganismeId() {
        return organismeId;
    }

    public void setOrganismeId(Long organismeId) {
        this.organismeId = organismeId;
    }

    public BigDecimal getBaseCotisation() {
        return baseCotisation;
    }

    public void setBaseCotisation(BigDecimal baseCotisation) {
        this.baseCotisation = baseCotisation;
    }

    public BigDecimal getTauxSalarial() {
        return tauxSalarial;
    }

    public void setTauxSalarial(BigDecimal tauxSalarial) {
        this.tauxSalarial = tauxSalarial;
    }

    public BigDecimal getMontantSalarial() {
        return montantSalarial;
    }

    public void setMontantSalarial(BigDecimal montantSalarial) {
        this.montantSalarial = montantSalarial;
    }

    public BigDecimal getTauxPatronal() {
        return tauxPatronal;
    }

    public void setTauxPatronal(BigDecimal tauxPatronal) {
        this.tauxPatronal = tauxPatronal;
    }

    public BigDecimal getMontantPatronal() {
        return montantPatronal;
    }

    public void setMontantPatronal(BigDecimal montantPatronal) {
        this.montantPatronal = montantPatronal;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }
}
