package bi.cefore.rusi.exercice.controller;

import bi.cefore.rusi.exercice.dto.request.PeriodeBudgetaireRequest;
import bi.cefore.rusi.exercice.dto.response.PeriodeBudgetaireResponse;
import bi.cefore.rusi.exercice.service.ClotureTrimestreService;
import bi.cefore.rusi.exercice.service.PeriodeBudgetaireService;
import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import bi.cefore.rusi.shared.dto.MotifRequest;
import bi.cefore.rusi.shared.response.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de périodes budgétaires (trimestres) : CRUD complet, plus clôture et réouverture.
 */
@RestController
@RequestMapping("/api/v1/exercice/periodes-budgetaires")
@Tag(name = "Exercices & périodes — Périodes budgétaires")
public class PeriodeBudgetaireController extends AbstractCrudController<PeriodeBudgetaireRequest, PeriodeBudgetaireResponse> {

    private final ClotureTrimestreService clotures;
    private final PermissionChecker perm;

    public PeriodeBudgetaireController(PeriodeBudgetaireService service, ClotureTrimestreService clotures, PermissionChecker perm) {
        super(service, "PERIODES_BUDGETAIRES");
        this.clotures = clotures;
        this.perm = perm;
    }

    @PostMapping("/{id}/cloturer")
    public ApiResponse<Void> cloturer(@PathVariable Long id, @RequestBody(required = false) MotifRequest req) {
        perm.exiger("PERIODES_BUDGETAIRES", "CLOTURER");
        clotures.cloturerManuellement(id, req == null ? null : req.motif());
        return ApiResponse.ok(null, "Trimestre clôturé");
    }

    @PostMapping("/{id}/rouvrir")
    public ApiResponse<Void> rouvrir(@PathVariable Long id, @RequestBody(required = false) MotifRequest req) {
        perm.exiger("PERIODES_BUDGETAIRES", "ROUVRIR");
        clotures.rouvrir(id, req == null ? null : req.motif());
        return ApiResponse.ok(null, "Trimestre rouvert");
    }
}
