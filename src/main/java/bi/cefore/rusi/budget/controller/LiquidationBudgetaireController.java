// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.controller;

import bi.cefore.rusi.budget.dto.request.LiquidationBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.LiquidationBudgetaireResponse;
import bi.cefore.rusi.budget.service.LiquidationBudgetaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de liquidations budgétaires : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/budget/liquidations-budgetaires")
@Tag(name = "Budget & PTBA — Liquidations budgétaires")
public class LiquidationBudgetaireController extends AbstractCrudController<LiquidationBudgetaireRequest, LiquidationBudgetaireResponse> {

    public LiquidationBudgetaireController(LiquidationBudgetaireService service) {
        super(service, "LIQUIDATIONS_BUDGETAIRES");
    }
}
