// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.workflow.dto.request.WorkflowActionRequest;
import bi.cefore.rusi.workflow.dto.response.WorkflowActionResponse;
import bi.cefore.rusi.workflow.entity.WorkflowAction;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour workflow actions.
 */
@Component
public class WorkflowActionMapper implements EntityMapper<WorkflowAction, WorkflowActionRequest, WorkflowActionResponse> {

    @Override
    public WorkflowAction toEntity(WorkflowActionRequest req) {
        WorkflowAction e = new WorkflowAction();
        if (req.getWorkflowInstanceId() != null) {
            e.setWorkflowInstanceId(req.getWorkflowInstanceId());
        }
        if (req.getWorkflowEtapeId() != null) {
            e.setWorkflowEtapeId(req.getWorkflowEtapeId());
        }
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getTypeAction() != null) {
            e.setTypeAction(req.getTypeAction());
        }
        if (req.getDecision() != null) {
            e.setDecision(req.getDecision());
        }
        if (req.getCommentaire() != null) {
            e.setCommentaire(req.getCommentaire());
        }
        if (req.getDateAction() != null) {
            e.setDateAction(req.getDateAction());
        }
        if (req.getDateDebutTraitement() != null) {
            e.setDateDebutTraitement(req.getDateDebutTraitement());
        }
        if (req.getDateFinTraitement() != null) {
            e.setDateFinTraitement(req.getDateFinTraitement());
        }
        if (req.getAdresseIp() != null) {
            e.setAdresseIp(req.getAdresseIp());
        }
        return e;
    }

    @Override
    public void updateEntity(WorkflowAction e, WorkflowActionRequest req) {
        if (req.getWorkflowInstanceId() != null) {
            e.setWorkflowInstanceId(req.getWorkflowInstanceId());
        }
        if (req.getWorkflowEtapeId() != null) {
            e.setWorkflowEtapeId(req.getWorkflowEtapeId());
        }
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getTypeAction() != null) {
            e.setTypeAction(req.getTypeAction());
        }
        e.setDecision(req.getDecision());
        e.setCommentaire(req.getCommentaire());
        if (req.getDateAction() != null) {
            e.setDateAction(req.getDateAction());
        }
        e.setDateDebutTraitement(req.getDateDebutTraitement());
        e.setDateFinTraitement(req.getDateFinTraitement());
        e.setAdresseIp(req.getAdresseIp());
    }

    @Override
    public WorkflowActionResponse toResponse(WorkflowAction e) {
        WorkflowActionResponse r = new WorkflowActionResponse();
        r.setId(e.getId());
        r.setWorkflowInstanceId(e.getWorkflowInstanceId());
        r.setWorkflowEtapeId(e.getWorkflowEtapeId());
        r.setUtilisateurId(e.getUtilisateurId());
        r.setTypeAction(e.getTypeAction());
        r.setDecision(e.getDecision());
        r.setCommentaire(e.getCommentaire());
        r.setDateAction(e.getDateAction());
        r.setDateDebutTraitement(e.getDateDebutTraitement());
        r.setDateFinTraitement(e.getDateFinTraitement());
        r.setAdresseIp(e.getAdresseIp());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(WorkflowAction e) {
        return new OptionResponse(e.getId(), null, e.getTypeAction());
    }

    @Override
    public void applyDefaults(WorkflowAction e, AutoFillContext ctx) {
        if (e.getDateAction() == null) {
            e.setDateAction(LocalDateTime.now());
        }
    }
}
