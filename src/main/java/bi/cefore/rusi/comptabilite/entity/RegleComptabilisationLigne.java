// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Règles comptabilisation lignes — table `regles_comptabilisation_lignes`.
 */
@Entity
@Table(name = "regles_comptabilisation_lignes")
public class RegleComptabilisationLigne extends BaseEntity {

    @Column(name = "regle_comptabilisation_id", nullable = false)
    private Long regleComptabilisationId;

    @Column(name = "compte_comptable_id")
    private Long compteComptableId;

    @Column(name = "sens", nullable = false)
    private String sens;

    @Column(name = "source_montant", nullable = false)
    private String sourceMontant = "MONTANT";

    @Column(name = "libelle")
    private String libelle;

    @Column(name = "utilise_compte_tiers", nullable = false)
    private Boolean utiliseCompteTiers = Boolean.FALSE;

    @Column(name = "ordre_ligne", nullable = false)
    private Integer ordreLigne = Integer.valueOf(1);

    public Long getRegleComptabilisationId() {
        return regleComptabilisationId;
    }

    public void setRegleComptabilisationId(Long regleComptabilisationId) {
        this.regleComptabilisationId = regleComptabilisationId;
    }

    public Long getCompteComptableId() {
        return compteComptableId;
    }

    public void setCompteComptableId(Long compteComptableId) {
        this.compteComptableId = compteComptableId;
    }

    public String getSens() {
        return sens;
    }

    public void setSens(String sens) {
        this.sens = sens;
    }

    public String getSourceMontant() {
        return sourceMontant;
    }

    public void setSourceMontant(String sourceMontant) {
        this.sourceMontant = sourceMontant;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Boolean getUtiliseCompteTiers() {
        return utiliseCompteTiers;
    }

    public void setUtiliseCompteTiers(Boolean utiliseCompteTiers) {
        this.utiliseCompteTiers = utiliseCompteTiers;
    }

    public Integer getOrdreLigne() {
        return ordreLigne;
    }

    public void setOrdreLigne(Integer ordreLigne) {
        this.ordreLigne = ordreLigne;
    }
}
