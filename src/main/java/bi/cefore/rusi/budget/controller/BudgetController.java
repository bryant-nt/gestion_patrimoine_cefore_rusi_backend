// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.controller;

import bi.cefore.rusi.budget.dto.request.BudgetRequest;
import bi.cefore.rusi.budget.dto.response.BudgetResponse;
import bi.cefore.rusi.budget.service.BudgetService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de budgets : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/budget/budgets")
@Tag(name = "Budget & PTBA — Budgets")
public class BudgetController extends AbstractCrudController<BudgetRequest, BudgetResponse> {

    public BudgetController(BudgetService service) {
        super(service, "BUDGETS");
    }
}
