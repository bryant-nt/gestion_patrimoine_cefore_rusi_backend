// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Bulletins paie lignes — table `bulletins_paie_lignes`.
 */
@Entity
@Table(name = "bulletins_paie_lignes")
public class BulletinPaieLigne extends BaseEntity {

    @Column(name = "bulletin_paie_id", nullable = false)
    private Long bulletinPaieId;

    @Column(name = "rubrique_id", nullable = false)
    private Long rubriqueId;

    @Column(name = "code_rubrique", nullable = false)
    private String codeRubrique;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "nature", nullable = false)
    private String nature;

    @Column(name = "base_calcul", nullable = false)
    private BigDecimal baseCalcul = BigDecimal.ZERO;

    @Column(name = "taux")
    private BigDecimal taux;

    @Column(name = "quantite", nullable = false)
    private BigDecimal quantite = new BigDecimal("1");

    @Column(name = "montant", nullable = false)
    private BigDecimal montant;

    @Column(name = "ordre_affichage", nullable = false)
    private Integer ordreAffichage = Integer.valueOf(0);

    public Long getBulletinPaieId() {
        return bulletinPaieId;
    }

    public void setBulletinPaieId(Long bulletinPaieId) {
        this.bulletinPaieId = bulletinPaieId;
    }

    public Long getRubriqueId() {
        return rubriqueId;
    }

    public void setRubriqueId(Long rubriqueId) {
        this.rubriqueId = rubriqueId;
    }

    public String getCodeRubrique() {
        return codeRubrique;
    }

    public void setCodeRubrique(String codeRubrique) {
        this.codeRubrique = codeRubrique;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getNature() {
        return nature;
    }

    public void setNature(String nature) {
        this.nature = nature;
    }

    public BigDecimal getBaseCalcul() {
        return baseCalcul;
    }

    public void setBaseCalcul(BigDecimal baseCalcul) {
        this.baseCalcul = baseCalcul;
    }

    public BigDecimal getTaux() {
        return taux;
    }

    public void setTaux(BigDecimal taux) {
        this.taux = taux;
    }

    public BigDecimal getQuantite() {
        return quantite;
    }

    public void setQuantite(BigDecimal quantite) {
        this.quantite = quantite;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public void setMontant(BigDecimal montant) {
        this.montant = montant;
    }

    public Integer getOrdreAffichage() {
        return ordreAffichage;
    }

    public void setOrdreAffichage(Integer ordreAffichage) {
        this.ordreAffichage = ordreAffichage;
    }
}
