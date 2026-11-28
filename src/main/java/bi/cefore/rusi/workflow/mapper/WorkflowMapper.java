// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.workflow.dto.request.WorkflowRequest;
import bi.cefore.rusi.workflow.dto.response.WorkflowResponse;
import bi.cefore.rusi.workflow.entity.Workflow;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour workflows.
 */
@Component
public class WorkflowMapper implements EntityMapper<Workflow, WorkflowRequest, WorkflowResponse> {

    @Override
    public Workflow toEntity(WorkflowRequest req) {
        Workflow e = new Workflow();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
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
        if (req.getModuleConcerne() != null) {
            e.setModuleConcerne(req.getModuleConcerne());
        }
        if (req.getTypeObjet() != null) {
            e.setTypeObjet(req.getTypeObjet());
        }
        if (req.getEstAutomatique() != null) {
            e.setEstAutomatique(req.getEstAutomatique());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        if (req.getCreePar() != null) {
            e.setCreePar(req.getCreePar());
        }
        if (req.getNumeroVersion() != null) {
            e.setNumeroVersion(req.getNumeroVersion());
        }
        return e;
    }

    @Override
    public void updateEntity(Workflow e, WorkflowRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        if (req.getModuleConcerne() != null) {
            e.setModuleConcerne(req.getModuleConcerne());
        }
        if (req.getTypeObjet() != null) {
            e.setTypeObjet(req.getTypeObjet());
        }
        if (req.getEstAutomatique() != null) {
            e.setEstAutomatique(req.getEstAutomatique());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        e.setCreePar(req.getCreePar());
        if (req.getNumeroVersion() != null) {
            e.setNumeroVersion(req.getNumeroVersion());
        }
    }

    @Override
    public WorkflowResponse toResponse(Workflow e) {
        WorkflowResponse r = new WorkflowResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setModuleConcerne(e.getModuleConcerne());
        r.setTypeObjet(e.getTypeObjet());
        r.setEstAutomatique(e.getEstAutomatique());
        r.setEstActif(e.getEstActif());
        r.setCreePar(e.getCreePar());
        r.setNumeroVersion(e.getNumeroVersion());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(Workflow e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(Workflow e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getCreePar() == null) {
            e.setCreePar(ctx.utilisateurId());
        }
    }

    @Override
    public Long entiteOf(Workflow e) {
        return e.getEntiteId();
    }
}
