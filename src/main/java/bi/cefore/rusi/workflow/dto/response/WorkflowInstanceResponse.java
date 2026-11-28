// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.dto.response;

import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour workflow instances.
 */
public class WorkflowInstanceResponse {

    private Long id;
    private Long entiteId;
    private Long workflowId;
    private Long documentId;
    private String moduleSource;
    private String tableSource;
    private Long enregistrementId;
    private String referenceInstance;
    private Long etapeCouranteId;
    private LocalDateTime dateDemarrage;
    private LocalDateTime dateFin;
    private Long demarrePar;
    private String statut;
    private String commentaire;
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

    public Long getWorkflowId() {
        return workflowId;
    }

    public void setWorkflowId(Long workflowId) {
        this.workflowId = workflowId;
    }

    public Long getDocumentId() {
        return documentId;
    }

    public void setDocumentId(Long documentId) {
        this.documentId = documentId;
    }

    public String getModuleSource() {
        return moduleSource;
    }

    public void setModuleSource(String moduleSource) {
        this.moduleSource = moduleSource;
    }

    public String getTableSource() {
        return tableSource;
    }

    public void setTableSource(String tableSource) {
        this.tableSource = tableSource;
    }

    public Long getEnregistrementId() {
        return enregistrementId;
    }

    public void setEnregistrementId(Long enregistrementId) {
        this.enregistrementId = enregistrementId;
    }

    public String getReferenceInstance() {
        return referenceInstance;
    }

    public void setReferenceInstance(String referenceInstance) {
        this.referenceInstance = referenceInstance;
    }

    public Long getEtapeCouranteId() {
        return etapeCouranteId;
    }

    public void setEtapeCouranteId(Long etapeCouranteId) {
        this.etapeCouranteId = etapeCouranteId;
    }

    public LocalDateTime getDateDemarrage() {
        return dateDemarrage;
    }

    public void setDateDemarrage(LocalDateTime dateDemarrage) {
        this.dateDemarrage = dateDemarrage;
    }

    public LocalDateTime getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDateTime dateFin) {
        this.dateFin = dateFin;
    }

    public Long getDemarrePar() {
        return demarrePar;
    }

    public void setDemarrePar(Long demarrePar) {
        this.demarrePar = demarrePar;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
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
