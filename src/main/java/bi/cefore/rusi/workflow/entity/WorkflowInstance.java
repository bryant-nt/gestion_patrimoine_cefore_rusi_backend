// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Workflow instances — table `workflow_instances`.
 */
@Entity
@Table(name = "workflow_instances")
public class WorkflowInstance extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "workflow_id", nullable = false)
    private Long workflowId;

    @Column(name = "document_id")
    private Long documentId;

    @Column(name = "module_source")
    private String moduleSource;

    @Column(name = "table_source")
    private String tableSource;

    @Column(name = "enregistrement_id")
    private Long enregistrementId;

    @Column(name = "reference_instance", nullable = false)
    private String referenceInstance;

    @Column(name = "etape_courante_id")
    private Long etapeCouranteId;

    @Column(name = "date_demarrage", nullable = false)
    private LocalDateTime dateDemarrage;

    @Column(name = "date_fin")
    private LocalDateTime dateFin;

    @Column(name = "demarre_par", nullable = false)
    private Long demarrePar;

    @Column(name = "statut")
    private String statut = "EN_COURS";

    @Column(name = "commentaire")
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
