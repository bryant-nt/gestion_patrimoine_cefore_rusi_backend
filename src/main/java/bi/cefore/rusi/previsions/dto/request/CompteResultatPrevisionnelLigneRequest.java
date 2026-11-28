// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour comptes résultat prévisionnels lignes.
 */
public class CompteResultatPrevisionnelLigneRequest {

    @NotNull(message = "Compte résultat prévisionnel est obligatoire")
    private Long compteResultatPrevisionnelId;

    @NotNull(message = "Rubrique résultat est obligatoire")
    private Long rubriqueResultatId;

    @NotBlank(message = "Libelle est obligatoire")
    @Size(max = 200)
    private String libelle;

    @NotBlank(message = "Type ligne est obligatoire")
    @Size(max = 20)
    private String typeLigne;

    @NotNull(message = "Montant prévisionnel est obligatoire")
    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantPrevisionnel;

    @DecimalMin(value = "0", message = "Le montant doit être positif")
    private BigDecimal montantRealise;

    private BigDecimal ecart;

    @Size(max = 20)
    private String periode;

    private String observation;

    private Integer ordreAffichage;

    public Long getCompteResultatPrevisionnelId() {
        return compteResultatPrevisionnelId;
    }

    public void setCompteResultatPrevisionnelId(Long compteResultatPrevisionnelId) {
        this.compteResultatPrevisionnelId = compteResultatPrevisionnelId;
    }

    public Long getRubriqueResultatId() {
        return rubriqueResultatId;
    }

    public void setRubriqueResultatId(Long rubriqueResultatId) {
        this.rubriqueResultatId = rubriqueResultatId;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getTypeLigne() {
        return typeLigne;
    }

    public void setTypeLigne(String typeLigne) {
        this.typeLigne = typeLigne;
    }

    public BigDecimal getMontantPrevisionnel() {
        return montantPrevisionnel;
    }

    public void setMontantPrevisionnel(BigDecimal montantPrevisionnel) {
        this.montantPrevisionnel = montantPrevisionnel;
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

    public String getPeriode() {
        return periode;
    }

    public void setPeriode(String periode) {
        this.periode = periode;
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
