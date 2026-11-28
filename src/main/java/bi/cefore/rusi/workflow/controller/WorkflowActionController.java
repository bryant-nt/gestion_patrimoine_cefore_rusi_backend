// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.controller;

import bi.cefore.rusi.workflow.dto.request.WorkflowActionRequest;
import bi.cefore.rusi.workflow.dto.response.WorkflowActionResponse;
import bi.cefore.rusi.workflow.service.WorkflowActionService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de workflow actions : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/workflow/workflow-actions")
@Tag(name = "Workflows — Workflow actions")
public class WorkflowActionController extends AbstractCrudController<WorkflowActionRequest, WorkflowActionResponse> {

    public WorkflowActionController(WorkflowActionService service) {
        super(service, "WORKFLOW_ACTIONS");
    }
}
