// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Workflow actions — table `workflow_actions`.
 */
@Entity
@Table(name = "workflow_actions")
public class WorkflowAction extends BaseEntity {

    @Column(name = "workflow_instance_id", nullable = false)
    private Long workflowInstanceId;

    @Column(name = "workflow_etape_id", nullable = false)
    private Long workflowEtapeId;

    @Column(name = "utilisateur_id", nullable = false)
    private Long utilisateurId;

    @Column(name = "type_action", nullable = false)
    private String typeAction;

    @Column(name = "decision")
    private String decision;

    @Column(name = "commentaire")
    private String commentaire;

    @Column(name = "date_action", nullable = false)
    private LocalDateTime dateAction;

    @Column(name = "date_debut_traitement")
    private LocalDateTime dateDebutTraitement;

    @Column(name = "date_fin_traitement")
    private LocalDateTime dateFinTraitement;

    @Column(name = "adresse_ip")
    private String adresseIp;

    public Long getWorkflowInstanceId() {
        return workflowInstanceId;
    }

    public void setWorkflowInstanceId(Long workflowInstanceId) {
        this.workflowInstanceId = workflowInstanceId;
    }

    public Long getWorkflowEtapeId() {
        return workflowEtapeId;
    }

    public void setWorkflowEtapeId(Long workflowEtapeId) {
        this.workflowEtapeId = workflowEtapeId;
    }

    public Long getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(Long utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public String getTypeAction() {
        return typeAction;
    }

    public void setTypeAction(String typeAction) {
        this.typeAction = typeAction;
    }

    public String getDecision() {
        return decision;
    }

    public void setDecision(String decision) {
        this.decision = decision;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public LocalDateTime getDateAction() {
        return dateAction;
    }

    public void setDateAction(LocalDateTime dateAction) {
        this.dateAction = dateAction;
    }

    public LocalDateTime getDateDebutTraitement() {
        return dateDebutTraitement;
    }

    public void setDateDebutTraitement(LocalDateTime dateDebutTraitement) {
        this.dateDebutTraitement = dateDebutTraitement;
    }

    public LocalDateTime getDateFinTraitement() {
        return dateFinTraitement;
    }

    public void setDateFinTraitement(LocalDateTime dateFinTraitement) {
        this.dateFinTraitement = dateFinTraitement;
    }

    public String getAdresseIp() {
        return adresseIp;
    }

    public void setAdresseIp(String adresseIp) {
        this.adresseIp = adresseIp;
    }
}
