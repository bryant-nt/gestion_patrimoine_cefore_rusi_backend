// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Catégories immobilisations — table `categories_immobilisations`.
 */
@Entity
@Table(name = "categories_immobilisations")
public class CategorieImmobilisation extends BaseEntity {

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "duree_amortissement_mois")
    private Integer dureeAmortissementMois;

    @Column(name = "methode_amortissement")
    private String methodeAmortissement;

    @Column(name = "compte_immobilisation_id")
    private Long compteImmobilisationId;

    @Column(name = "compte_amortissement_id")
    private Long compteAmortissementId;

    @Column(name = "compte_charge_id")
    private Long compteChargeId;

    @Column(name = "statut")
    private String statut = "ACTIF";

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

    public Integer getDureeAmortissementMois() {
        return dureeAmortissementMois;
    }

    public void setDureeAmortissementMois(Integer dureeAmortissementMois) {
        this.dureeAmortissementMois = dureeAmortissementMois;
    }

    public String getMethodeAmortissement() {
        return methodeAmortissement;
    }

    public void setMethodeAmortissement(String methodeAmortissement) {
        this.methodeAmortissement = methodeAmortissement;
    }

    public Long getCompteImmobilisationId() {
        return compteImmobilisationId;
    }

    public void setCompteImmobilisationId(Long compteImmobilisationId) {
        this.compteImmobilisationId = compteImmobilisationId;
    }

    public Long getCompteAmortissementId() {
        return compteAmortissementId;
    }

    public void setCompteAmortissementId(Long compteAmortissementId) {
        this.compteAmortissementId = compteAmortissementId;
    }

    public Long getCompteChargeId() {
        return compteChargeId;
    }

    public void setCompteChargeId(Long compteChargeId) {
        this.compteChargeId = compteChargeId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
