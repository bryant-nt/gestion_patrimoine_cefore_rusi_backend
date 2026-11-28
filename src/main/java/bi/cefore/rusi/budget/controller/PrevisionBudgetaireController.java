// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.controller;

import bi.cefore.rusi.budget.dto.request.PrevisionBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.PrevisionBudgetaireResponse;
import bi.cefore.rusi.budget.service.PrevisionBudgetaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de prévisions budgétaires : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/budget/previsions-budgetaires")
@Tag(name = "Budget & PTBA — Prévisions budgétaires")
public class PrevisionBudgetaireController extends AbstractCrudController<PrevisionBudgetaireRequest, PrevisionBudgetaireResponse> {

    public PrevisionBudgetaireController(PrevisionBudgetaireService service) {
        super(service, "PREVISIONS_BUDGETAIRES");
    }
}
