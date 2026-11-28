// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.controller;

import bi.cefore.rusi.budget.dto.request.EngagementBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.EngagementBudgetaireResponse;
import bi.cefore.rusi.budget.service.EngagementBudgetaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de engagements budgétaires : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/budget/engagements-budgetaires")
@Tag(name = "Budget & PTBA — Engagements budgétaires")
public class EngagementBudgetaireController extends AbstractCrudController<EngagementBudgetaireRequest, EngagementBudgetaireResponse> {

    public EngagementBudgetaireController(EngagementBudgetaireService service) {
        super(service, "ENGAGEMENTS_BUDGETAIRES");
    }
}
