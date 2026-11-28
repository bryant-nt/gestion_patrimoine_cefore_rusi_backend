// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.dto.response;

import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour historique affectations personnel.
 */
public class HistoriqueAffectationPersonnelResponse {

    private Long id;
    private Long entiteId;
    private Long affectationId;
    private Long ancienServiceId;
    private Long nouveauServiceId;
    private Long ancienPosteId;
    private Long nouveauPosteId;
    private LocalDateTime dateChangement;
    private String motif;
    private Long modifiePar;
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

    public Long getAffectationId() {
        return affectationId;
    }

    public void setAffectationId(Long affectationId) {
        this.affectationId = affectationId;
    }

    public Long getAncienServiceId() {
        return ancienServiceId;
    }

    public void setAncienServiceId(Long ancienServiceId) {
        this.ancienServiceId = ancienServiceId;
    }

    public Long getNouveauServiceId() {
        return nouveauServiceId;
    }

    public void setNouveauServiceId(Long nouveauServiceId) {
        this.nouveauServiceId = nouveauServiceId;
    }

    public Long getAncienPosteId() {
        return ancienPosteId;
    }

    public void setAncienPosteId(Long ancienPosteId) {
        this.ancienPosteId = ancienPosteId;
    }

    public Long getNouveauPosteId() {
        return nouveauPosteId;
    }

    public void setNouveauPosteId(Long nouveauPosteId) {
        this.nouveauPosteId = nouveauPosteId;
    }

    public LocalDateTime getDateChangement() {
        return dateChangement;
    }

    public void setDateChangement(LocalDateTime dateChangement) {
        this.dateChangement = dateChangement;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public Long getModifiePar() {
        return modifiePar;
    }

    public void setModifiePar(Long modifiePar) {
        this.modifiePar = modifiePar;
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
