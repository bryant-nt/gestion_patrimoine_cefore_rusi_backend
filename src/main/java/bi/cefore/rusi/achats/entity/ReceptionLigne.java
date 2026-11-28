// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Réceptions lignes — table `receptions_lignes`.
 */
@Entity
@Table(name = "receptions_lignes")
public class ReceptionLigne extends BaseEntity {

    @Column(name = "reception_id", nullable = false)
    private Long receptionId;

    @Column(name = "commande_achat_ligne_id", nullable = false)
    private Long commandeAchatLigneId;

    @Column(name = "quantite_attendue", nullable = false)
    private BigDecimal quantiteAttendue;

    @Column(name = "quantite_recue", nullable = false)
    private BigDecimal quantiteRecue = BigDecimal.ZERO;

    @Column(name = "quantite_acceptee", nullable = false)
    private BigDecimal quantiteAcceptee = BigDecimal.ZERO;

    @Column(name = "quantite_rejetee", nullable = false)
    private BigDecimal quantiteRejetee = BigDecimal.ZERO;

    @Column(name = "motif_rejet")
    private String motifRejet;

    @Column(name = "etat_conformite", nullable = false)
    private String etatConformite;

    @Column(name = "observation")
    private String observation;

    public Long getReceptionId() {
        return receptionId;
    }

    public void setReceptionId(Long receptionId) {
        this.receptionId = receptionId;
    }

    public Long getCommandeAchatLigneId() {
        return commandeAchatLigneId;
    }

    public void setCommandeAchatLigneId(Long commandeAchatLigneId) {
        this.commandeAchatLigneId = commandeAchatLigneId;
    }

    public BigDecimal getQuantiteAttendue() {
        return quantiteAttendue;
    }

    public void setQuantiteAttendue(BigDecimal quantiteAttendue) {
        this.quantiteAttendue = quantiteAttendue;
    }

    public BigDecimal getQuantiteRecue() {
        return quantiteRecue;
    }

    public void setQuantiteRecue(BigDecimal quantiteRecue) {
        this.quantiteRecue = quantiteRecue;
    }

    public BigDecimal getQuantiteAcceptee() {
        return quantiteAcceptee;
    }

    public void setQuantiteAcceptee(BigDecimal quantiteAcceptee) {
        this.quantiteAcceptee = quantiteAcceptee;
    }

    public BigDecimal getQuantiteRejetee() {
        return quantiteRejetee;
    }

    public void setQuantiteRejetee(BigDecimal quantiteRejetee) {
        this.quantiteRejetee = quantiteRejetee;
    }

    public String getMotifRejet() {
        return motifRejet;
    }

    public void setMotifRejet(String motifRejet) {
        this.motifRejet = motifRejet;
    }

    public String getEtatConformite() {
        return etatConformite;
    }

    public void setEtatConformite(String etatConformite) {
        this.etatConformite = etatConformite;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }
}
