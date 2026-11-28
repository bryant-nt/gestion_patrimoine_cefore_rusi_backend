// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour inventaires physiques lignes.
 */
public class InventairePhysiqueLigneRequest {

    @NotNull(message = "Inventaire physique est obligatoire")
    private Long inventairePhysiqueId;

    @NotNull(message = "Immobilisation est obligatoire")
    private Long immobilisationId;

    private Long serviceId;

    private Long utilisateurId;

    @Size(max = 255)
    private String lieuTheorique;

    @Size(max = 255)
    private String lieuConstate;

    @Size(max = 50)
    private String etatTheorique;

    @Size(max = 50)
    private String etatConstate;

    private Boolean bienPresent;

    @Size(max = 150)
    private String numeroSerieConstate;

    private String ecartConstate;

    private Long controlePar;

    private LocalDateTime dateControle;

    private String observation;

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
}
