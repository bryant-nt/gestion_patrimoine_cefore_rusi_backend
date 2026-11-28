// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.controller;

import bi.cefore.rusi.budget.dto.request.OrdonnancementBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.OrdonnancementBudgetaireResponse;
import bi.cefore.rusi.budget.service.OrdonnancementBudgetaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de ordonnancements budgétaires : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/budget/ordonnancements-budgetaires")
@Tag(name = "Budget & PTBA — Ordonnancements budgétaires")
public class OrdonnancementBudgetaireController extends AbstractCrudController<OrdonnancementBudgetaireRequest, OrdonnancementBudgetaireResponse> {

    public OrdonnancementBudgetaireController(OrdonnancementBudgetaireService service) {
        super(service, "ORDONNANCEMENTS_BUDGETAIRES");
    }
}
