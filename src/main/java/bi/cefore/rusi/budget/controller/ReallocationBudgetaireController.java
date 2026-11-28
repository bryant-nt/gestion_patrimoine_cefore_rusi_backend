// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.controller;

import bi.cefore.rusi.budget.dto.request.ReallocationBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.ReallocationBudgetaireResponse;
import bi.cefore.rusi.budget.service.ReallocationBudgetaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de réallocations budgétaires : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/budget/reallocations-budgetaires")
@Tag(name = "Budget & PTBA — Réallocations budgétaires")
public class ReallocationBudgetaireController extends AbstractCrudController<ReallocationBudgetaireRequest, ReallocationBudgetaireResponse> {

    public ReallocationBudgetaireController(ReallocationBudgetaireService service) {
        super(service, "REALLOCATIONS_BUDGETAIRES");
    }
}
