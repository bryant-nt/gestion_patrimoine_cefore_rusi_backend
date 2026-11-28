// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour workflow actions.
 */
public class WorkflowActionRequest {

    @NotNull(message = "Workflow instance est obligatoire")
    private Long workflowInstanceId;

    @NotNull(message = "Workflow etape est obligatoire")
    private Long workflowEtapeId;

    @NotNull(message = "Utilisateur est obligatoire")
    private Long utilisateurId;

    @NotBlank(message = "Type action est obligatoire")
    @Size(max = 40)
    private String typeAction;

    @Size(max = 30)
    private String decision;

    private String commentaire;

    private LocalDateTime dateAction;

    private LocalDateTime dateDebutTraitement;

    private LocalDateTime dateFinTraitement;

    @Size(max = 45)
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
