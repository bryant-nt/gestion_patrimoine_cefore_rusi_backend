// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.controller;

import bi.cefore.rusi.budget.dto.request.ProgrammeBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.ProgrammeBudgetaireResponse;
import bi.cefore.rusi.budget.service.ProgrammeBudgetaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de programmes budgétaires : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/budget/programmes-budgetaires")
@Tag(name = "Budget & PTBA — Programmes budgétaires")
public class ProgrammeBudgetaireController extends AbstractCrudController<ProgrammeBudgetaireRequest, ProgrammeBudgetaireResponse> {

    public ProgrammeBudgetaireController(ProgrammeBudgetaireService service) {
        super(service, "PROGRAMMES_BUDGETAIRES");
    }
}
