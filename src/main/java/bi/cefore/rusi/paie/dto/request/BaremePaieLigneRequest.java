// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour barèmes paie lignes.
 */
public class BaremePaieLigneRequest {

    @NotNull(message = "Bareme est obligatoire")
    private Long baremeId;

    @NotNull(message = "Numero tranche est obligatoire")
    private Integer numeroTranche;

    @NotNull(message = "Borne inferieure est obligatoire")
    private BigDecimal borneInferieure;

    private BigDecimal borneSuperieure;

    private BigDecimal taux;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantFixe;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantDeduction;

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
