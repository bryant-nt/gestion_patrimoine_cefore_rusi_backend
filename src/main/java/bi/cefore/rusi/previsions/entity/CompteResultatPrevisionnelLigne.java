// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Comptes résultat prévisionnels lignes — table `comptes_resultat_previsionnels_lignes`.
 */
@Entity
@Table(name = "comptes_resultat_previsionnels_lignes")
public class CompteResultatPrevisionnelLigne extends BaseEntity {

    @Column(name = "compte_resultat_previsionnel_id", nullable = false)
    private Long compteResultatPrevisionnelId;

    @Column(name = "rubrique_resultat_id", nullable = false)
    private Long rubriqueResultatId;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "type_ligne", nullable = false)
    private String typeLigne;

    @Column(name = "montant_previsionnel", nullable = false)
    private BigDecimal montantPrevisionnel;

    @Column(name = "montant_realise", nullable = false)
    private BigDecimal montantRealise = BigDecimal.ZERO;

    @Column(name = "ecart", nullable = false)
    private BigDecimal ecart = BigDecimal.ZERO;

    @Column(name = "periode")
    private String periode;

    @Column(name = "observation")
    private String observation;

    @Column(name = "ordre_affichage", nullable = false)
    private Integer ordreAffichage = Integer.valueOf(0);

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
