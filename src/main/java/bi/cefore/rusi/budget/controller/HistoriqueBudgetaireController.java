// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.controller;

import bi.cefore.rusi.budget.dto.request.HistoriqueBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.HistoriqueBudgetaireResponse;
import bi.cefore.rusi.budget.service.HistoriqueBudgetaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de historique budgétaire : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/budget/historique-budgetaire")
@Tag(name = "Budget & PTBA — Historique budgétaire")
public class HistoriqueBudgetaireController extends AbstractCrudController<HistoriqueBudgetaireRequest, HistoriqueBudgetaireResponse> {

    public HistoriqueBudgetaireController(HistoriqueBudgetaireService service) {
        super(service, "HISTORIQUE_BUDGETAIRE");
    }
}
