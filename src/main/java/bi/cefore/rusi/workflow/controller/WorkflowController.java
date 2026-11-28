// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.controller;

import bi.cefore.rusi.workflow.dto.request.WorkflowRequest;
import bi.cefore.rusi.workflow.dto.response.WorkflowResponse;
import bi.cefore.rusi.workflow.service.WorkflowService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de workflows : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/workflow/workflows")
@Tag(name = "Workflows — Workflows")
public class WorkflowController extends AbstractCrudController<WorkflowRequest, WorkflowResponse> {

    public WorkflowController(WorkflowService service) {
        super(service, "WORKFLOWS");
    }
}
