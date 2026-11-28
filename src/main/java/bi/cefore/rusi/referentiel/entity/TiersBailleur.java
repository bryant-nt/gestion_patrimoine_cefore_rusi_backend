// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Tiers bailleurs — table `tiers_bailleurs`.
 */
@Entity
@Table(name = "tiers_bailleurs")
public class TiersBailleur extends BaseEntity {

    @Column(name = "tiers_id", nullable = false)
    private Long tiersId;

    @Column(name = "code_bailleur")
    private String codeBailleur;

    @Column(name = "type_bailleur")
    private String typeBailleur;

    @Column(name = "pays_origine")
    private String paysOrigine;

    @Column(name = "personne_contact")
    private String personneContact;

    @Column(name = "conditions_financement")
    private String conditionsFinancement;

    public Long getTiersId() {
        return tiersId;
    }

    public void setTiersId(Long tiersId) {
        this.tiersId = tiersId;
    }

    public String getCodeBailleur() {
        return codeBailleur;
    }

    public void setCodeBailleur(String codeBailleur) {
        this.codeBailleur = codeBailleur;
    }

    public String getTypeBailleur() {
        return typeBailleur;
    }

    public void setTypeBailleur(String typeBailleur) {
        this.typeBailleur = typeBailleur;
    }

    public String getPaysOrigine() {
        return paysOrigine;
    }

    public void setPaysOrigine(String paysOrigine) {
        this.paysOrigine = paysOrigine;
    }

    public String getPersonneContact() {
        return personneContact;
    }

    public void setPersonneContact(String personneContact) {
        this.personneContact = personneContact;
    }

    public String getConditionsFinancement() {
        return conditionsFinancement;
    }

    public void setConditionsFinancement(String conditionsFinancement) {
        this.conditionsFinancement = conditionsFinancement;
    }
}
