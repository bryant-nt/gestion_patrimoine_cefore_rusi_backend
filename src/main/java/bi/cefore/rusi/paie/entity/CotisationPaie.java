// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Cotisations paie — table `cotisations_paie`.
 */
@Entity
@Table(name = "cotisations_paie")
public class CotisationPaie extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "bulletin_paie_id", nullable = false)
    private Long bulletinPaieId;

    @Column(name = "taux_cotisation_id", nullable = false)
    private Long tauxCotisationId;

    @Column(name = "organisme_id")
    private Long organismeId;

    @Column(name = "base_cotisation", nullable = false)
    private BigDecimal baseCotisation;

    @Column(name = "taux_salarial", nullable = false)
    private BigDecimal tauxSalarial = BigDecimal.ZERO;

    @Column(name = "montant_salarial", nullable = false)
    private BigDecimal montantSalarial = BigDecimal.ZERO;

    @Column(name = "taux_patronal", nullable = false)
    private BigDecimal tauxPatronal = BigDecimal.ZERO;

    @Column(name = "montant_patronal", nullable = false)
    private BigDecimal montantPatronal = BigDecimal.ZERO;

    @Column(name = "devise_id")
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
