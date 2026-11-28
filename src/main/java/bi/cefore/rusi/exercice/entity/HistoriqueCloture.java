// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Historique clôtures — table `historique_clotures`.
 */
@Entity
@Table(name = "historique_clotures")
public class HistoriqueCloture extends BaseEntity {

    @Column(name = "cloture_budgetaire_id")
    private Long clotureBudgetaireId;

    @Column(name = "cloture_comptable_id")
    private Long clotureComptableId;

    @Column(name = "utilisateur_id")
    private Long utilisateurId;

    @Column(name = "action", nullable = false)
    private String action;

    @Column(name = "ancien_statut")
    private String ancienStatut;

    @Column(name = "nouveau_statut")
    private String nouveauStatut;

    @Column(name = "motif")
    private String motif;

    @Column(name = "date_action", nullable = false)
    private LocalDateTime dateAction;

    @Column(name = "adresse_ip")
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
