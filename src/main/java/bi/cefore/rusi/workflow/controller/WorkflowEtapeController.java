// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.controller;

import bi.cefore.rusi.workflow.dto.request.WorkflowEtapeRequest;
import bi.cefore.rusi.workflow.dto.response.WorkflowEtapeResponse;
import bi.cefore.rusi.workflow.service.WorkflowEtapeService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de workflow étapes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/workflow/workflow-etapes")
@Tag(name = "Workflows — Workflow étapes")
public class WorkflowEtapeController extends AbstractCrudController<WorkflowEtapeRequest, WorkflowEtapeResponse> {

    public WorkflowEtapeController(WorkflowEtapeService service) {
        super(service, "WORKFLOW_ETAPES");
    }
}
