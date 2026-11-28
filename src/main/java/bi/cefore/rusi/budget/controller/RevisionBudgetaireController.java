// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.controller;

import bi.cefore.rusi.budget.dto.request.RevisionBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.RevisionBudgetaireResponse;
import bi.cefore.rusi.budget.service.RevisionBudgetaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de révisions budgétaires : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/budget/revisions-budgetaires")
@Tag(name = "Budget & PTBA — Révisions budgétaires")
public class RevisionBudgetaireController extends AbstractCrudController<RevisionBudgetaireRequest, RevisionBudgetaireResponse> {

    public RevisionBudgetaireController(RevisionBudgetaireService service) {
        super(service, "REVISIONS_BUDGETAIRES");
    }
}
