// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.dto.response;

import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour journaux comptables.
 */
public class JournalComptableResponse {

    private Long id;
    private Long entiteId;
    private String code;
    private String libelle;
    private String typeJournal;
    private Long compteContrepartieId;
    private Long numerotationId;
    private Boolean estAutomatique;
    private Boolean estActif;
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

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getTypeJournal() {
        return typeJournal;
    }

    public void setTypeJournal(String typeJournal) {
        this.typeJournal = typeJournal;
    }

    public Long getCompteContrepartieId() {
        return compteContrepartieId;
    }

    public void setCompteContrepartieId(Long compteContrepartieId) {
        this.compteContrepartieId = compteContrepartieId;
    }

    public Long getNumerotationId() {
        return numerotationId;
    }

    public void setNumerotationId(Long numerotationId) {
        this.numerotationId = numerotationId;
    }

    public Boolean getEstAutomatique() {
        return estAutomatique;
    }

    public void setEstAutomatique(Boolean estAutomatique) {
        this.estAutomatique = estAutomatique;
    }

    public Boolean getEstActif() {
        return estActif;
    }

    public void setEstActif(Boolean estActif) {
        this.estActif = estActif;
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
