// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour inventaires caisses.
 */
public class InventaireCaisseResponse {

    private Long id;
    private Long entiteId;
    private Long caisseId;
    private Long fermetureCaisseId;
    private LocalDateTime dateInventaire;
    private BigDecimal soldeTheorique;
    private BigDecimal soldePhysique;
    private BigDecimal ecart;
    private Long deviseId;
    private Long inventoriePar;
    private Long controlePar;
    private String observations;
    private String statut;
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
