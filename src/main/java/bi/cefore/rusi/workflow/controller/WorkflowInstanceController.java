// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.controller;

import bi.cefore.rusi.workflow.dto.request.WorkflowInstanceRequest;
import bi.cefore.rusi.workflow.dto.response.WorkflowInstanceResponse;
import bi.cefore.rusi.workflow.service.WorkflowInstanceService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de workflow instances : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/workflow/workflow-instances")
@Tag(name = "Workflows — Workflow instances")
public class WorkflowInstanceController extends AbstractCrudController<WorkflowInstanceRequest, WorkflowInstanceResponse> {

    public WorkflowInstanceController(WorkflowInstanceService service) {
        super(service, "WORKFLOW_INSTANCES");
    }
}
