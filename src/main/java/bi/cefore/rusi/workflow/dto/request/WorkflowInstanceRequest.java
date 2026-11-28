// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour workflow instances.
 */
public class WorkflowInstanceRequest {

    private Long entiteId;

    @NotNull(message = "Workflow est obligatoire")
    private Long workflowId;

    private Long documentId;

    @Size(max = 80)
    private String moduleSource;

    @Size(max = 100)
    private String tableSource;

    private Long enregistrementId;

    @NotBlank(message = "Reference instance est obligatoire")
    @Size(max = 100)
    private String referenceInstance;

    private Long etapeCouranteId;

    private LocalDateTime dateDemarrage;

    private LocalDateTime dateFin;

    private Long demarrePar;

    @Size(max = 30)
    private String statut;

    private String commentaire;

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
}
