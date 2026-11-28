// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Auxiliaires comptables — table `auxiliaires_comptables`.
 */
@Entity
@Table(name = "auxiliaires_comptables")
public class AuxiliaireComptable extends BaseEntity {

    @Column(name = "entite_id")
    private Long entiteId;

    @Column(name = "compte_collectif_id", nullable = false)
    private Long compteCollectifId;

    @Column(name = "tiers_id", nullable = false)
    private Long tiersId;

    @Column(name = "code_auxiliaire", nullable = false)
    private String codeAuxiliaire;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "date_echeance_jours", nullable = false)
    private Integer dateEcheanceJours = Integer.valueOf(0);

    @Column(name = "statut", nullable = false)
    private String statut = "ACTIF";

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getCompteCollectifId() {
        return compteCollectifId;
    }

    public void setCompteCollectifId(Long compteCollectifId) {
        this.compteCollectifId = compteCollectifId;
    }

    public Long getTiersId() {
        return tiersId;
    }

    public void setTiersId(Long tiersId) {
        this.tiersId = tiersId;
    }

    public String getCodeAuxiliaire() {
        return codeAuxiliaire;
    }

    public void setCodeAuxiliaire(String codeAuxiliaire) {
        this.codeAuxiliaire = codeAuxiliaire;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Integer getDateEcheanceJours() {
        return dateEcheanceJours;
    }

    public void setDateEcheanceJours(Integer dateEcheanceJours) {
        this.dateEcheanceJours = dateEcheanceJours;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
