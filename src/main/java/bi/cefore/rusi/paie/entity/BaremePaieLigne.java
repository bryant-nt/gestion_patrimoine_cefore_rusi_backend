// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Barèmes paie lignes — table `baremes_paie_lignes`.
 */
@Entity
@Table(name = "baremes_paie_lignes")
public class BaremePaieLigne extends BaseEntity {

    @Column(name = "bareme_id", nullable = false)
    private Long baremeId;

    @Column(name = "numero_tranche", nullable = false)
    private Integer numeroTranche;

    @Column(name = "borne_inferieure", nullable = false)
    private BigDecimal borneInferieure;

    @Column(name = "borne_superieure")
    private BigDecimal borneSuperieure;

    @Column(name = "taux")
    private BigDecimal taux;

    @Column(name = "montant_fixe")
    private BigDecimal montantFixe;

    @Column(name = "montant_deduction")
    private BigDecimal montantDeduction;

    @Column(name = "formule")
    private String formule;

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
}
