// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour réceptions lignes.
 */
public class ReceptionLigneResponse {

    private Long id;
    private Long receptionId;
    private Long commandeAchatLigneId;
    private BigDecimal quantiteAttendue;
    private BigDecimal quantiteRecue;
    private BigDecimal quantiteAcceptee;
    private BigDecimal quantiteRejetee;
    private String motifRejet;
    private String etatConformite;
    private String observation;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long createdBy;
    private Long updatedBy;
    private Long version;
    private LocalDateTime deletedAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public Long getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }
}
