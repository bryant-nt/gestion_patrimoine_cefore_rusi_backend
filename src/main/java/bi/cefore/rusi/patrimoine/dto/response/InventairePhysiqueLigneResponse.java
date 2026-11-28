// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.dto.response;

import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour inventaires physiques lignes.
 */
public class InventairePhysiqueLigneResponse {

    private Long id;
    private Long inventairePhysiqueId;
    private Long immobilisationId;
    private Long serviceId;
    private Long utilisateurId;
    private String lieuTheorique;
    private String lieuConstate;
    private String etatTheorique;
    private String etatConstate;
    private Boolean bienPresent;
    private String numeroSerieConstate;
    private String ecartConstate;
    private Long controlePar;
    private LocalDateTime dateControle;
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

    public Long getInventairePhysiqueId() {
        return inventairePhysiqueId;
    }

    public void setInventairePhysiqueId(Long inventairePhysiqueId) {
        this.inventairePhysiqueId = inventairePhysiqueId;
    }

    public Long getImmobilisationId() {
        return immobilisationId;
    }

    public void setImmobilisationId(Long immobilisationId) {
        this.immobilisationId = immobilisationId;
    }

    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
    }

    public Long getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(Long utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public String getLieuTheorique() {
        return lieuTheorique;
    }

    public void setLieuTheorique(String lieuTheorique) {
        this.lieuTheorique = lieuTheorique;
    }

    public String getLieuConstate() {
        return lieuConstate;
    }

    public void setLieuConstate(String lieuConstate) {
        this.lieuConstate = lieuConstate;
    }

    public String getEtatTheorique() {
        return etatTheorique;
    }

    public void setEtatTheorique(String etatTheorique) {
        this.etatTheorique = etatTheorique;
    }

    public String getEtatConstate() {
        return etatConstate;
    }

    public void setEtatConstate(String etatConstate) {
        this.etatConstate = etatConstate;
    }

    public Boolean getBienPresent() {
        return bienPresent;
    }

    public void setBienPresent(Boolean bienPresent) {
        this.bienPresent = bienPresent;
    }

    public String getNumeroSerieConstate() {
        return numeroSerieConstate;
    }

    public void setNumeroSerieConstate(String numeroSerieConstate) {
        this.numeroSerieConstate = numeroSerieConstate;
    }

    public String getEcartConstate() {
        return ecartConstate;
    }

    public void setEcartConstate(String ecartConstate) {
        this.ecartConstate = ecartConstate;
    }

    public Long getControlePar() {
        return controlePar;
    }

    public void setControlePar(Long controlePar) {
        this.controlePar = controlePar;
    }

    public LocalDateTime getDateControle() {
        return dateControle;
    }

    public void setDateControle(LocalDateTime dateControle) {
        this.dateControle = dateControle;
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
