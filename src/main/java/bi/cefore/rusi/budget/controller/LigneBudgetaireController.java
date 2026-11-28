// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.controller;

import bi.cefore.rusi.budget.dto.request.LigneBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.LigneBudgetaireResponse;
import bi.cefore.rusi.budget.service.LigneBudgetaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de lignes budgétaires : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/budget/lignes-budgetaires")
@Tag(name = "Budget & PTBA — Lignes budgétaires")
public class LigneBudgetaireController extends AbstractCrudController<LigneBudgetaireRequest, LigneBudgetaireResponse> {

    public LigneBudgetaireController(LigneBudgetaireService service) {
        super(service, "LIGNES_BUDGETAIRES");
    }
}
