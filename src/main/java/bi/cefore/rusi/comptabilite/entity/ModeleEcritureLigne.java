// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Modèles écritures lignes — table `modeles_ecritures_lignes`.
 */
@Entity
@Table(name = "modeles_ecritures_lignes")
public class ModeleEcritureLigne extends BaseEntity {

    @Column(name = "modele_ecriture_id")
    private Long modeleEcritureId;

    @Column(name = "compte_comptable_id")
    private Long compteComptableId;

    @Column(name = "sens", nullable = false)
    private String sens;

    @Column(name = "formule_montant")
    private String formuleMontant;

    @Column(name = "libelle")
    private String libelle;

    @Column(name = "ordre_ligne", nullable = false)
    private Integer ordreLigne;

    public Long getModeleEcritureId() {
        return modeleEcritureId;
    }

    public void setModeleEcritureId(Long modeleEcritureId) {
        this.modeleEcritureId = modeleEcritureId;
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

    public String getFormuleMontant() {
        return formuleMontant;
    }

    public void setFormuleMontant(String formuleMontant) {
        this.formuleMontant = formuleMontant;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public Integer getOrdreLigne() {
        return ordreLigne;
    }

    public void setOrdreLigne(Integer ordreLigne) {
        this.ordreLigne = ordreLigne;
    }
}
