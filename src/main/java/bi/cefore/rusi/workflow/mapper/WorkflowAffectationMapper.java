// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.workflow.dto.request.WorkflowAffectationRequest;
import bi.cefore.rusi.workflow.dto.response.WorkflowAffectationResponse;
import bi.cefore.rusi.workflow.entity.WorkflowAffectation;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour workflow affectations.
 */
@Component
public class WorkflowAffectationMapper implements EntityMapper<WorkflowAffectation, WorkflowAffectationRequest, WorkflowAffectationResponse> {

    @Override
    public WorkflowAffectation toEntity(WorkflowAffectationRequest req) {
        WorkflowAffectation e = new WorkflowAffectation();
        if (req.getWorkflowEtapeId() != null) {
            e.setWorkflowEtapeId(req.getWorkflowEtapeId());
        }
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getServiceId() != null) {
            e.setServiceId(req.getServiceId());
        }
        if (req.getRoleId() != null) {
            e.setRoleId(req.getRoleId());
        }
        if (req.getTypeAffectation() != null) {
            e.setTypeAffectation(req.getTypeAffectation());
        }
        if (req.getEstResponsable() != null) {
            e.setEstResponsable(req.getEstResponsable());
        }
        if (req.getEstObligatoire() != null) {
            e.setEstObligatoire(req.getEstObligatoire());
        }
        if (req.getPeutDeleguer() != null) {
            e.setPeutDeleguer(req.getPeutDeleguer());
        }
        if (req.getDelaiHeures() != null) {
            e.setDelaiHeures(req.getDelaiHeures());
        }
        return e;
    }

    @Override
    public void updateEntity(WorkflowAffectation e, WorkflowAffectationRequest req) {
        if (req.getWorkflowEtapeId() != null) {
            e.setWorkflowEtapeId(req.getWorkflowEtapeId());
        }
        e.setUtilisateurId(req.getUtilisateurId());
        e.setServiceId(req.getServiceId());
        e.setRoleId(req.getRoleId());
        if (req.getTypeAffectation() != null) {
            e.setTypeAffectation(req.getTypeAffectation());
        }
        if (req.getEstResponsable() != null) {
            e.setEstResponsable(req.getEstResponsable());
        }
        if (req.getEstObligatoire() != null) {
            e.setEstObligatoire(req.getEstObligatoire());
        }
        if (req.getPeutDeleguer() != null) {
            e.setPeutDeleguer(req.getPeutDeleguer());
        }
        e.setDelaiHeures(req.getDelaiHeures());
    }

    @Override
    public WorkflowAffectationResponse toResponse(WorkflowAffectation e) {
        WorkflowAffectationResponse r = new WorkflowAffectationResponse();
        r.setId(e.getId());
        r.setWorkflowEtapeId(e.getWorkflowEtapeId());
        r.setUtilisateurId(e.getUtilisateurId());
        r.setServiceId(e.getServiceId());
        r.setRoleId(e.getRoleId());
        r.setTypeAffectation(e.getTypeAffectation());
        r.setEstResponsable(e.getEstResponsable());
        r.setEstObligatoire(e.getEstObligatoire());
        r.setPeutDeleguer(e.getPeutDeleguer());
        r.setDelaiHeures(e.getDelaiHeures());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(WorkflowAffectation e) {
        return new OptionResponse(e.getId(), null, e.getTypeAffectation());
    }

    @Override
    public void applyDefaults(WorkflowAffectation e, AutoFillContext ctx) {

    }
}
