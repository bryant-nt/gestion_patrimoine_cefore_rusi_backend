// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.workflow.dto.request.WorkflowInstanceRequest;
import bi.cefore.rusi.workflow.dto.response.WorkflowInstanceResponse;
import bi.cefore.rusi.workflow.entity.WorkflowInstance;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour workflow instances.
 */
@Component
public class WorkflowInstanceMapper implements EntityMapper<WorkflowInstance, WorkflowInstanceRequest, WorkflowInstanceResponse> {

    @Override
    public WorkflowInstance toEntity(WorkflowInstanceRequest req) {
        WorkflowInstance e = new WorkflowInstance();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getWorkflowId() != null) {
            e.setWorkflowId(req.getWorkflowId());
        }
        if (req.getDocumentId() != null) {
            e.setDocumentId(req.getDocumentId());
        }
        if (req.getModuleSource() != null) {
            e.setModuleSource(req.getModuleSource());
        }
        if (req.getTableSource() != null) {
            e.setTableSource(req.getTableSource());
        }
        if (req.getEnregistrementId() != null) {
            e.setEnregistrementId(req.getEnregistrementId());
        }
        if (req.getReferenceInstance() != null) {
            e.setReferenceInstance(req.getReferenceInstance());
        }
        if (req.getEtapeCouranteId() != null) {
            e.setEtapeCouranteId(req.getEtapeCouranteId());
        }
        if (req.getDateDemarrage() != null) {
            e.setDateDemarrage(req.getDateDemarrage());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getDemarrePar() != null) {
            e.setDemarrePar(req.getDemarrePar());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getCommentaire() != null) {
            e.setCommentaire(req.getCommentaire());
        }
        return e;
    }

    @Override
    public void updateEntity(WorkflowInstance e, WorkflowInstanceRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getWorkflowId() != null) {
            e.setWorkflowId(req.getWorkflowId());
        }
        e.setDocumentId(req.getDocumentId());
        e.setModuleSource(req.getModuleSource());
        e.setTableSource(req.getTableSource());
        e.setEnregistrementId(req.getEnregistrementId());
        if (req.getReferenceInstance() != null) {
            e.setReferenceInstance(req.getReferenceInstance());
        }
        e.setEtapeCouranteId(req.getEtapeCouranteId());
        if (req.getDateDemarrage() != null) {
            e.setDateDemarrage(req.getDateDemarrage());
        }
        e.setDateFin(req.getDateFin());
        if (req.getDemarrePar() != null) {
            e.setDemarrePar(req.getDemarrePar());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setCommentaire(req.getCommentaire());
    }

    @Override
    public WorkflowInstanceResponse toResponse(WorkflowInstance e) {
        WorkflowInstanceResponse r = new WorkflowInstanceResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setWorkflowId(e.getWorkflowId());
        r.setDocumentId(e.getDocumentId());
        r.setModuleSource(e.getModuleSource());
        r.setTableSource(e.getTableSource());
        r.setEnregistrementId(e.getEnregistrementId());
        r.setReferenceInstance(e.getReferenceInstance());
        r.setEtapeCouranteId(e.getEtapeCouranteId());
        r.setDateDemarrage(e.getDateDemarrage());
        r.setDateFin(e.getDateFin());
        r.setDemarrePar(e.getDemarrePar());
        r.setStatut(e.getStatut());
        r.setCommentaire(e.getCommentaire());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(WorkflowInstance e) {
        return new OptionResponse(e.getId(), null, e.getModuleSource());
    }

    @Override
    public void applyDefaults(WorkflowInstance e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateDemarrage() == null) {
            e.setDateDemarrage(LocalDateTime.now());
        }
        if (e.getDemarrePar() == null) {
            e.setDemarrePar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(WorkflowInstance e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(WorkflowInstance e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "EN_COURS";
    }

    @Override
    public Long entiteOf(WorkflowInstance e) {
        return e.getEntiteId();
    }
}
