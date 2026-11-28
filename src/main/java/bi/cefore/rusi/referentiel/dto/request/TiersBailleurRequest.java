// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour tiers bailleurs.
 */
public class TiersBailleurRequest {

    @NotNull(message = "Tiers est obligatoire")
    private Long tiersId;

    @Size(max = 30)
    private String codeBailleur;

    @Size(max = 100)
    private String typeBailleur;

    @Size(max = 100)
    private String paysOrigine;

    @Size(max = 150)
    private String personneContact;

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
