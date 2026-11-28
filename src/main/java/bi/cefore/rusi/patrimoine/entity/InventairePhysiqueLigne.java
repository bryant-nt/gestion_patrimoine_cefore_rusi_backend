// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Inventaires physiques lignes — table `inventaires_physiques_lignes`.
 */
@Entity
@Table(name = "inventaires_physiques_lignes")
public class InventairePhysiqueLigne extends BaseEntity {

    @Column(name = "inventaire_physique_id", nullable = false)
    private Long inventairePhysiqueId;

    @Column(name = "immobilisation_id", nullable = false)
    private Long immobilisationId;

    @Column(name = "service_id")
    private Long serviceId;

    @Column(name = "utilisateur_id")
    private Long utilisateurId;

    @Column(name = "lieu_theorique")
    private String lieuTheorique;

    @Column(name = "lieu_constate")
    private String lieuConstate;

    @Column(name = "etat_theorique")
    private String etatTheorique;

    @Column(name = "etat_constate")
    private String etatConstate;

    @Column(name = "bien_present", nullable = false)
    private Boolean bienPresent = Boolean.TRUE;

    @Column(name = "numero_serie_constate")
    private String numeroSerieConstate;

    @Column(name = "ecart_constate")
    private String ecartConstate;

    @Column(name = "controle_par", nullable = false)
    private Long controlePar;

    @Column(name = "date_controle", nullable = false)
    private LocalDateTime dateControle;

    @Column(name = "observation")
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
