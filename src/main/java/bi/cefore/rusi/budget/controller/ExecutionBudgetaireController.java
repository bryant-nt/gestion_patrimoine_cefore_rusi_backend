// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.controller;

import bi.cefore.rusi.budget.dto.request.ExecutionBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.ExecutionBudgetaireResponse;
import bi.cefore.rusi.budget.service.ExecutionBudgetaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de exécutions budgétaires : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/budget/executions-budgetaires")
@Tag(name = "Budget & PTBA — Exécutions budgétaires")
public class ExecutionBudgetaireController extends AbstractCrudController<ExecutionBudgetaireRequest, ExecutionBudgetaireResponse> {

    public ExecutionBudgetaireController(ExecutionBudgetaireService service) {
        super(service, "EXECUTIONS_BUDGETAIRES");
    }
}
