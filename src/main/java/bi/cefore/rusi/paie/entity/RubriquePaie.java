// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.entity;

import java.math.BigDecimal;
import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Rubriques paie — table `rubriques_paie`.
 */
@Entity
@Table(name = "rubriques_paie")
public class RubriquePaie extends BaseEntity {

    @Column(name = "entite_id")
    private Long entiteId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "categorie_rubrique_id", nullable = false)
    private Long categorieRubriqueId;

    @Column(name = "mode_calcul_id")
    private Long modeCalculId;

    @Column(name = "nature", nullable = false)
    private String nature;

    @Column(name = "formule_calcul")
    private String formuleCalcul;

    @Column(name = "est_imposable", nullable = false)
    private Boolean estImposable = Boolean.FALSE;

    @Column(name = "taux_imposable")
    private BigDecimal tauxImposable;

    @Column(name = "est_cotisable", nullable = false)
    private Boolean estCotisable = Boolean.FALSE;

    @Column(name = "entre_dans_brut", nullable = false)
    private Boolean entreDansBrut = Boolean.FALSE;

    @Column(name = "entre_dans_net", nullable = false)
    private Boolean entreDansNet = Boolean.FALSE;

    @Column(name = "est_recurrente", nullable = false)
    private Boolean estRecurrente = Boolean.FALSE;

    @Column(name = "ordre_affichage", nullable = false)
    private Integer ordreAffichage = Integer.valueOf(0);

    @Column(name = "compte_comptable_id")
    private Long compteComptableId;

    @Column(name = "est_actif", nullable = false)
    private Boolean estActif = Boolean.TRUE;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Long getCategorieRubriqueId() {
        return categorieRubriqueId;
    }

    public void setCategorieRubriqueId(Long categorieRubriqueId) {
        this.categorieRubriqueId = categorieRubriqueId;
    }

    public Long getModeCalculId() {
        return modeCalculId;
    }

    public void setModeCalculId(Long modeCalculId) {
        this.modeCalculId = modeCalculId;
    }

    public String getNature() {
        return nature;
    }

    public void setNature(String nature) {
        this.nature = nature;
    }

    public String getFormuleCalcul() {
        return formuleCalcul;
    }

    public void setFormuleCalcul(String formuleCalcul) {
        this.formuleCalcul = formuleCalcul;
    }

    public Boolean getEstImposable() {
        return estImposable;
    }

    public void setEstImposable(Boolean estImposable) {
        this.estImposable = estImposable;
    }

    public Boolean getEstCotisable() {
        return estCotisable;
    }

    public void setEstCotisable(Boolean estCotisable) {
        this.estCotisable = estCotisable;
    }

    public Boolean getEntreDansBrut() {
        return entreDansBrut;
    }

    public void setEntreDansBrut(Boolean entreDansBrut) {
        this.entreDansBrut = entreDansBrut;
    }

    public Boolean getEntreDansNet() {
        return entreDansNet;
    }

    public void setEntreDansNet(Boolean entreDansNet) {
        this.entreDansNet = entreDansNet;
    }

    public Boolean getEstRecurrente() {
        return estRecurrente;
    }

    public void setEstRecurrente(Boolean estRecurrente) {
        this.estRecurrente = estRecurrente;
    }

    public Integer getOrdreAffichage() {
        return ordreAffichage;
    }

    public void setOrdreAffichage(Integer ordreAffichage) {
        this.ordreAffichage = ordreAffichage;
    }

    public Long getCompteComptableId() {
        return compteComptableId;
    }

    public void setCompteComptableId(Long compteComptableId) {
        this.compteComptableId = compteComptableId;
    }

    public Boolean getEstActif() {
        return estActif;
    }

    public void setEstActif(Boolean estActif) {
        this.estActif = estActif;
    }

    public BigDecimal getTauxImposable() {
        return tauxImposable;
    }

    public void setTauxImposable(BigDecimal tauxImposable) {
        this.tauxImposable = tauxImposable;
    }
}
