// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour fermetures caisses.
 */
public class FermetureCaisseResponse {

    private Long id;
    private Long ouvertureCaisseId;
    private Long caisseId;
    private LocalDateTime dateFermeture;
    private BigDecimal soldeTheorique;
    private BigDecimal soldePhysique;
    private BigDecimal ecart;
    private BigDecimal totalEntrees;
    private BigDecimal totalSorties;
    private Long fermePar;
    private Long controlePar;
    private String motifEcart;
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

    public Long getOuvertureCaisseId() {
        return ouvertureCaisseId;
    }

    public void setOuvertureCaisseId(Long ouvertureCaisseId) {
        this.ouvertureCaisseId = ouvertureCaisseId;
    }

    public Long getCaisseId() {
        return caisseId;
    }

    public void setCaisseId(Long caisseId) {
        this.caisseId = caisseId;
    }

    public LocalDateTime getDateFermeture() {
        return dateFermeture;
    }

    public void setDateFermeture(LocalDateTime dateFermeture) {
        this.dateFermeture = dateFermeture;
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

    public BigDecimal getTotalEntrees() {
        return totalEntrees;
    }

    public void setTotalEntrees(BigDecimal totalEntrees) {
        this.totalEntrees = totalEntrees;
    }

    public BigDecimal getTotalSorties() {
        return totalSorties;
    }

    public void setTotalSorties(BigDecimal totalSorties) {
        this.totalSorties = totalSorties;
    }

    public Long getFermePar() {
        return fermePar;
    }

    public void setFermePar(Long fermePar) {
        this.fermePar = fermePar;
    }

    public Long getControlePar() {
        return controlePar;
    }

    public void setControlePar(Long controlePar) {
        this.controlePar = controlePar;
    }

    public String getMotifEcart() {
        return motifEcart;
    }

    public void setMotifEcart(String motifEcart) {
        this.motifEcart = motifEcart;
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
