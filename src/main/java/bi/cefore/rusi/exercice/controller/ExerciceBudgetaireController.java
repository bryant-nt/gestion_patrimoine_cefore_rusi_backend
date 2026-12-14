package bi.cefore.rusi.exercice.controller;

import bi.cefore.rusi.exercice.dto.request.ExerciceBudgetaireRequest;
import bi.cefore.rusi.exercice.dto.response.ExerciceBudgetaireResponse;
import bi.cefore.rusi.exercice.service.ExerciceBudgetaireService;
import bi.cefore.rusi.exercice.service.PeriodeBudgetaireGenerationService;
import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import bi.cefore.rusi.shared.response.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de exercices budgétaires : CRUD complet, plus génération des périodes trimestrielles.
 */
@RestController
@RequestMapping("/api/v1/exercice/exercices-budgetaires")
@Tag(name = "Exercices & périodes — Exercices budgétaires")
public class ExerciceBudgetaireController extends AbstractCrudController<ExerciceBudgetaireRequest, ExerciceBudgetaireResponse> {

    private final PeriodeBudgetaireGenerationService periodes;
    private final PermissionChecker perm;

    public ExerciceBudgetaireController(ExerciceBudgetaireService service, PeriodeBudgetaireGenerationService periodes, PermissionChecker perm) {
        super(service, "EXERCICES_BUDGETAIRES");
        this.periodes = periodes;
        this.perm = perm;
    }

    @PostMapping("/{id}/generer-trimestres")
    public ApiResponse<Integer> genererTrimestres(@PathVariable Long id) {
        perm.exiger("PERIODES_BUDGETAIRES", "CREER");
        int n = periodes.genererTrimestres(id);
        return ApiResponse.ok(n, n + " trimestres générés");
    }
}
