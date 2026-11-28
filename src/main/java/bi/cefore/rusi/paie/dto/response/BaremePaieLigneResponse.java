// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour barèmes paie lignes.
 */
public class BaremePaieLigneResponse {

    private Long id;
    private Long baremeId;
    private Integer numeroTranche;
    private BigDecimal borneInferieure;
    private BigDecimal borneSuperieure;
    private BigDecimal taux;
    private BigDecimal montantFixe;
    private BigDecimal montantDeduction;
    private String formule;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long createdBy;
    private Long updatedBy;
    private Long version;
    private LocalDateTime deletedAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getBaremeId() {
        return baremeId;
    }

    public void setBaremeId(Long baremeId) {
        this.baremeId = baremeId;
    }

    public Integer getNumeroTranche() {
        return numeroTranche;
    }

    public void setNumeroTranche(Integer numeroTranche) {
        this.numeroTranche = numeroTranche;
    }

    public BigDecimal getBorneInferieure() {
        return borneInferieure;
    }

    public void setBorneInferieure(BigDecimal borneInferieure) {
        this.borneInferieure = borneInferieure;
    }

    public BigDecimal getBorneSuperieure() {
        return borneSuperieure;
    }

    public void setBorneSuperieure(BigDecimal borneSuperieure) {
        this.borneSuperieure = borneSuperieure;
    }

    public BigDecimal getTaux() {
        return taux;
    }

    public void setTaux(BigDecimal taux) {
        this.taux = taux;
    }

    public BigDecimal getMontantFixe() {
        return montantFixe;
    }

    public void setMontantFixe(BigDecimal montantFixe) {
        this.montantFixe = montantFixe;
    }

    public BigDecimal getMontantDeduction() {
        return montantDeduction;
    }

    public void setMontantDeduction(BigDecimal montantDeduction) {
        this.montantDeduction = montantDeduction;
    }

    public String getFormule() {
        return formule;
    }

    public void setFormule(String formule) {
        this.formule = formule;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public Long getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }
}
