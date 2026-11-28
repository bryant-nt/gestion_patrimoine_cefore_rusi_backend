// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour réceptions lignes.
 */
public class ReceptionLigneRequest {

    @NotNull(message = "Réception est obligatoire")
    private Long receptionId;

    @NotNull(message = "Commande achat ligne est obligatoire")
    private Long commandeAchatLigneId;

    @NotNull(message = "Quantite attendue est obligatoire")
    private BigDecimal quantiteAttendue;

    private BigDecimal quantiteRecue;

    private BigDecimal quantiteAcceptee;

    private BigDecimal quantiteRejetee;

    private String motifRejet;

    @NotBlank(message = "Etat conformite est obligatoire")
    @Size(max = 30)
    private String etatConformite;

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
