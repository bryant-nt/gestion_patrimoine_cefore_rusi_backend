// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour historique clôtures.
 */
public class HistoriqueClotureRequest {

    private Long clotureBudgetaireId;

    private Long clotureComptableId;

    private Long utilisateurId;

    @NotBlank(message = "Action est obligatoire")
    @Size(max = 50)
    private String action;

    @Size(max = 30)
    private String ancienStatut;

    @Size(max = 30)
    private String nouveauStatut;

    private String motif;

    private LocalDateTime dateAction;

    @Size(max = 45)
    private String adresseIp;

    public Long getClotureBudgetaireId() {
        return clotureBudgetaireId;
    }

    public void setClotureBudgetaireId(Long clotureBudgetaireId) {
        this.clotureBudgetaireId = clotureBudgetaireId;
    }

    public Long getClotureComptableId() {
        return clotureComptableId;
    }

    public void setClotureComptableId(Long clotureComptableId) {
        this.clotureComptableId = clotureComptableId;
    }

    public Long getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(Long utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getAncienStatut() {
        return ancienStatut;
    }

    public void setAncienStatut(String ancienStatut) {
        this.ancienStatut = ancienStatut;
    }

    public String getNouveauStatut() {
        return nouveauStatut;
    }

    public void setNouveauStatut(String nouveauStatut) {
        this.nouveauStatut = nouveauStatut;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public LocalDateTime getDateAction() {
        return dateAction;
    }

    public void setDateAction(LocalDateTime dateAction) {
        this.dateAction = dateAction;
    }

    public String getAdresseIp() {
        return adresseIp;
    }

    public void setAdresseIp(String adresseIp) {
        this.adresseIp = adresseIp;
    }
}
