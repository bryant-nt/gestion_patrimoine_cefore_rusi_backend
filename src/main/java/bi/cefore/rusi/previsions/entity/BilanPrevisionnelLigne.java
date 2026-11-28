// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Bilans prévisionnels lignes — table `bilans_previsionnels_lignes`.
 */
@Entity
@Table(name = "bilans_previsionnels_lignes")
public class BilanPrevisionnelLigne extends BaseEntity {

    @Column(name = "bilan_previsionnel_id", nullable = false)
    private Long bilanPrevisionnelId;

    @Column(name = "rubrique_bilan_id", nullable = false)
    private Long rubriqueBilanId;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "type_poste", nullable = false)
    private String typePoste;

    @Column(name = "montant_previsionnel", nullable = false)
    private BigDecimal montantPrevisionnel;

    @Column(name = "montant_realise", nullable = false)
    private BigDecimal montantRealise = BigDecimal.ZERO;

    @Column(name = "ecart", nullable = false)
    private BigDecimal ecart = BigDecimal.ZERO;

    @Column(name = "observation")
    private String observation;

    @Column(name = "ordre_affichage", nullable = false)
    private Integer ordreAffichage = Integer.valueOf(0);

    public Long getBilanPrevisionnelId() {
        return bilanPrevisionnelId;
    }

    public void setBilanPrevisionnelId(Long bilanPrevisionnelId) {
        this.bilanPrevisionnelId = bilanPrevisionnelId;
    }

    public Long getRubriqueBilanId() {
        return rubriqueBilanId;
    }

    public void setRubriqueBilanId(Long rubriqueBilanId) {
        this.rubriqueBilanId = rubriqueBilanId;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getTypePoste() {
        return typePoste;
    }

    public void setTypePoste(String typePoste) {
        this.typePoste = typePoste;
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
