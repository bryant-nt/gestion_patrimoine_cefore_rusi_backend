// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.workflow.dto.request.WorkflowEtapeRequest;
import bi.cefore.rusi.workflow.dto.response.WorkflowEtapeResponse;
import bi.cefore.rusi.workflow.entity.WorkflowEtape;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour workflow étapes.
 */
@Component
public class WorkflowEtapeMapper implements EntityMapper<WorkflowEtape, WorkflowEtapeRequest, WorkflowEtapeResponse> {

    @Override
    public WorkflowEtape toEntity(WorkflowEtapeRequest req) {
        WorkflowEtape e = new WorkflowEtape();
        if (req.getWorkflowId() != null) {
            e.setWorkflowId(req.getWorkflowId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getOrdre() != null) {
            e.setOrdre(req.getOrdre());
        }
        if (req.getTypeEtape() != null) {
            e.setTypeEtape(req.getTypeEtape());
        }
        if (req.getModeTraitement() != null) {
            e.setModeTraitement(req.getModeTraitement());
        }
        if (req.getDelaiHeures() != null) {
            e.setDelaiHeures(req.getDelaiHeures());
        }
        if (req.getEstObligatoire() != null) {
            e.setEstObligatoire(req.getEstObligatoire());
        }
        if (req.getAutoriseRejet() != null) {
            e.setAutoriseRejet(req.getAutoriseRejet());
        }
        if (req.getAutoriseRetour() != null) {
            e.setAutoriseRetour(req.getAutoriseRetour());
        }
        if (req.getEstActive() != null) {
            e.setEstActive(req.getEstActive());
        }
        return e;
    }

    @Override
    public void updateEntity(WorkflowEtape e, WorkflowEtapeRequest req) {
        if (req.getWorkflowId() != null) {
            e.setWorkflowId(req.getWorkflowId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        if (req.getOrdre() != null) {
            e.setOrdre(req.getOrdre());
        }
        if (req.getTypeEtape() != null) {
            e.setTypeEtape(req.getTypeEtape());
        }
        if (req.getModeTraitement() != null) {
            e.setModeTraitement(req.getModeTraitement());
        }
        e.setDelaiHeures(req.getDelaiHeures());
        if (req.getEstObligatoire() != null) {
            e.setEstObligatoire(req.getEstObligatoire());
        }
        if (req.getAutoriseRejet() != null) {
            e.setAutoriseRejet(req.getAutoriseRejet());
        }
        if (req.getAutoriseRetour() != null) {
            e.setAutoriseRetour(req.getAutoriseRetour());
        }
        if (req.getEstActive() != null) {
            e.setEstActive(req.getEstActive());
        }
    }

    @Override
    public WorkflowEtapeResponse toResponse(WorkflowEtape e) {
        WorkflowEtapeResponse r = new WorkflowEtapeResponse();
        r.setId(e.getId());
        r.setWorkflowId(e.getWorkflowId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setOrdre(e.getOrdre());
        r.setTypeEtape(e.getTypeEtape());
        r.setModeTraitement(e.getModeTraitement());
        r.setDelaiHeures(e.getDelaiHeures());
        r.setEstObligatoire(e.getEstObligatoire());
        r.setAutoriseRejet(e.getAutoriseRejet());
        r.setAutoriseRetour(e.getAutoriseRetour());
        r.setEstActive(e.getEstActive());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(WorkflowEtape e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(WorkflowEtape e, AutoFillContext ctx) {

    }
}
