// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Comptes comptables — table `comptes_comptables`.
 */
@Entity
@Table(name = "comptes_comptables")
public class CompteComptable extends BaseEntity {

    @Column(name = "plan_comptable_id")
    private Long planComptableId;

    @Column(name = "compte_parent_id")
    private Long compteParentId;

    @Column(name = "numero_compte", nullable = false)
    private String numeroCompte;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "classe", nullable = false)
    private String classe;

    @Column(name = "type_compte", nullable = false)
    private String typeCompte;

    @Column(name = "nature_solde")
    private String natureSolde;

    @Column(name = "accepte_ecriture", nullable = false)
    private Boolean accepteEcriture = Boolean.TRUE;

    @Column(name = "exige_tiers", nullable = false)
    private Boolean exigeTiers = Boolean.FALSE;

    @Column(name = "exige_analytique", nullable = false)
    private Boolean exigeAnalytique = Boolean.FALSE;

    @Column(name = "est_collectif", nullable = false)
    private Boolean estCollectif = Boolean.FALSE;

    @Column(name = "est_actif", nullable = false)
    private Boolean estActif = Boolean.TRUE;

    public Long getPlanComptableId() {
        return planComptableId;
    }

    public void setPlanComptableId(Long planComptableId) {
        this.planComptableId = planComptableId;
    }

    public Long getCompteParentId() {
        return compteParentId;
    }

    public void setCompteParentId(Long compteParentId) {
        this.compteParentId = compteParentId;
    }

    public String getNumeroCompte() {
        return numeroCompte;
    }

    public void setNumeroCompte(String numeroCompte) {
        this.numeroCompte = numeroCompte;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getClasse() {
        return classe;
    }

    public void setClasse(String classe) {
        this.classe = classe;
    }

    public String getTypeCompte() {
        return typeCompte;
    }

    public void setTypeCompte(String typeCompte) {
        this.typeCompte = typeCompte;
    }

    public String getNatureSolde() {
        return natureSolde;
    }

    public void setNatureSolde(String natureSolde) {
        this.natureSolde = natureSolde;
    }

    public Boolean getAccepteEcriture() {
        return accepteEcriture;
    }

    public void setAccepteEcriture(Boolean accepteEcriture) {
        this.accepteEcriture = accepteEcriture;
    }

    public Boolean getExigeTiers() {
        return exigeTiers;
    }

    public void setExigeTiers(Boolean exigeTiers) {
        this.exigeTiers = exigeTiers;
    }

    public Boolean getExigeAnalytique() {
        return exigeAnalytique;
    }

    public void setExigeAnalytique(Boolean exigeAnalytique) {
        this.exigeAnalytique = exigeAnalytique;
    }

    public Boolean getEstCollectif() {
        return estCollectif;
    }

    public void setEstCollectif(Boolean estCollectif) {
        this.estCollectif = estCollectif;
    }

    public Boolean getEstActif() {
        return estActif;
    }

    public void setEstActif(Boolean estActif) {
        this.estActif = estActif;
    }
}
