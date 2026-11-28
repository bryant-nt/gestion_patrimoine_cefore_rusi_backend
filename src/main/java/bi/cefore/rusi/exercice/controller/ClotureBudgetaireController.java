// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.controller;

import bi.cefore.rusi.exercice.dto.request.ClotureBudgetaireRequest;
import bi.cefore.rusi.exercice.dto.response.ClotureBudgetaireResponse;
import bi.cefore.rusi.exercice.service.ClotureBudgetaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de clôtures budgétaires : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/exercice/clotures-budgetaires")
@Tag(name = "Exercices & périodes — Clôtures budgétaires")
public class ClotureBudgetaireController extends AbstractCrudController<ClotureBudgetaireRequest, ClotureBudgetaireResponse> {

    public ClotureBudgetaireController(ClotureBudgetaireService service) {
        super(service, "CLOTURES_BUDGETAIRES");
    }
}
