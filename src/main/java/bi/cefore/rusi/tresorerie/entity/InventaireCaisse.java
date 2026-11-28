// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Inventaires caisses — table `inventaires_caisses`.
 */
@Entity
@Table(name = "inventaires_caisses")
public class InventaireCaisse extends BaseEntity {

    @Column(name = "entite_id")
    private Long entiteId;

    @Column(name = "caisse_id")
    private Long caisseId;

    @Column(name = "fermeture_caisse_id")
    private Long fermetureCaisseId;

    @Column(name = "date_inventaire", nullable = false)
    private LocalDateTime dateInventaire;

    @Column(name = "solde_theorique", nullable = false)
    private BigDecimal soldeTheorique;

    @Column(name = "solde_physique", nullable = false)
    private BigDecimal soldePhysique;

    @Column(name = "ecart", nullable = false)
    private BigDecimal ecart;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "inventorie_par")
    private Long inventoriePar;

    @Column(name = "controle_par")
    private Long controlePar;

    @Column(name = "observations")
    private String observations;

    @Column(name = "statut", nullable = false)
    private String statut = "ACTIF";

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getCaisseId() {
        return caisseId;
    }

    public void setCaisseId(Long caisseId) {
        this.caisseId = caisseId;
    }

    public Long getFermetureCaisseId() {
        return fermetureCaisseId;
    }

    public void setFermetureCaisseId(Long fermetureCaisseId) {
        this.fermetureCaisseId = fermetureCaisseId;
    }

    public LocalDateTime getDateInventaire() {
        return dateInventaire;
    }

    public void setDateInventaire(LocalDateTime dateInventaire) {
        this.dateInventaire = dateInventaire;
    }

    public BigDecimal getSoldeTheorique() {
        return soldeTheorique;
    }

    public void setSoldeTheorique(BigDecimal soldeTheorique) {
        this.soldeTheorique = soldeTheorique;
    }

    public BigDecimal getSoldePhysique() {
        return soldePhysique;
    }

    public void setSoldePhysique(BigDecimal soldePhysique) {
        this.soldePhysique = soldePhysique;
    }

    public BigDecimal getEcart() {
        return ecart;
    }

    public void setEcart(BigDecimal ecart) {
        this.ecart = ecart;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public Long getInventoriePar() {
        return inventoriePar;
    }

    public void setInventoriePar(Long inventoriePar) {
        this.inventoriePar = inventoriePar;
    }

    public Long getControlePar() {
        return controlePar;
    }

    public void setControlePar(Long controlePar) {
        this.controlePar = controlePar;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
