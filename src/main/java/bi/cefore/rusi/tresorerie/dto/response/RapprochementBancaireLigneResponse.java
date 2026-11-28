// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour rapprochements bancaires lignes.
 */
public class RapprochementBancaireLigneResponse {

    private Long id;
    private Long rapprochementBancaireId;
    private Long operationBancaireId;
    private Long releveBancaireLigneId;
    private BigDecimal montantRapproche;
    private String typeCorrespondance;
    private BigDecimal ecart;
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

    public Long getRapprochementBancaireId() {
        return rapprochementBancaireId;
    }

    public void setRapprochementBancaireId(Long rapprochementBancaireId) {
        this.rapprochementBancaireId = rapprochementBancaireId;
    }

    public Long getOperationBancaireId() {
        return operationBancaireId;
    }

    public void setOperationBancaireId(Long operationBancaireId) {
        this.operationBancaireId = operationBancaireId;
    }

    public Long getReleveBancaireLigneId() {
        return releveBancaireLigneId;
    }

    public void setReleveBancaireLigneId(Long releveBancaireLigneId) {
        this.releveBancaireLigneId = releveBancaireLigneId;
    }

    public BigDecimal getMontantRapproche() {
        return montantRapproche;
    }

    public void setMontantRapproche(BigDecimal montantRapproche) {
        this.montantRapproche = montantRapproche;
    }

    public String getTypeCorrespondance() {
        return typeCorrespondance;
    }

    public void setTypeCorrespondance(String typeCorrespondance) {
        this.typeCorrespondance = typeCorrespondance;
    }

    public BigDecimal getEcart() {
        return ecart;
    }

    public void setEcart(BigDecimal ecart) {
        this.ecart = ecart;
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
