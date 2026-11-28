// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.controller;

import bi.cefore.rusi.workflow.dto.request.WorkflowAffectationRequest;
import bi.cefore.rusi.workflow.dto.response.WorkflowAffectationResponse;
import bi.cefore.rusi.workflow.service.WorkflowAffectationService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de workflow affectations : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/workflow/workflow-affectations")
@Tag(name = "Workflows — Workflow affectations")
public class WorkflowAffectationController extends AbstractCrudController<WorkflowAffectationRequest, WorkflowAffectationResponse> {

    public WorkflowAffectationController(WorkflowAffectationService service) {
        super(service, "WORKFLOW_AFFECTATIONS");
    }
}
