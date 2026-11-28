// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.controller;

import bi.cefore.rusi.exercice.dto.request.PeriodeBudgetaireRequest;
import bi.cefore.rusi.exercice.dto.response.PeriodeBudgetaireResponse;
import bi.cefore.rusi.exercice.service.PeriodeBudgetaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de périodes budgétaires : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/exercice/periodes-budgetaires")
@Tag(name = "Exercices & périodes — Périodes budgétaires")
public class PeriodeBudgetaireController extends AbstractCrudController<PeriodeBudgetaireRequest, PeriodeBudgetaireResponse> {

    public PeriodeBudgetaireController(PeriodeBudgetaireService service) {
        super(service, "PERIODES_BUDGETAIRES");
    }
}
