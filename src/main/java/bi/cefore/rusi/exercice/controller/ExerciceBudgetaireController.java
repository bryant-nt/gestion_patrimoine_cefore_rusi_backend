// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.controller;

import bi.cefore.rusi.exercice.dto.request.ExerciceBudgetaireRequest;
import bi.cefore.rusi.exercice.dto.response.ExerciceBudgetaireResponse;
import bi.cefore.rusi.exercice.service.ExerciceBudgetaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de exercices budgétaires : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/exercice/exercices-budgetaires")
@Tag(name = "Exercices & périodes — Exercices budgétaires")
public class ExerciceBudgetaireController extends AbstractCrudController<ExerciceBudgetaireRequest, ExerciceBudgetaireResponse> {

    public ExerciceBudgetaireController(ExerciceBudgetaireService service) {
        super(service, "EXERCICES_BUDGETAIRES");
    }
}
