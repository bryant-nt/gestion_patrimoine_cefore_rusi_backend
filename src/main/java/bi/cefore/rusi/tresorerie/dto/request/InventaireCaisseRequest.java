// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour inventaires caisses.
 */
public class InventaireCaisseRequest {

    private Long entiteId;

    private Long caisseId;

    private Long fermetureCaisseId;

    private LocalDateTime dateInventaire;

    @NotNull(message = "Solde theorique est obligatoire")
    private BigDecimal soldeTheorique;

    @NotNull(message = "Solde physique est obligatoire")
    private BigDecimal soldePhysique;

    @NotNull(message = "Ecart est obligatoire")
    private BigDecimal ecart;

    private Long deviseId;

    private Long inventoriePar;

    private Long controlePar;

    private String observations;

    @Size(max = 30)
    private String statut;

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
