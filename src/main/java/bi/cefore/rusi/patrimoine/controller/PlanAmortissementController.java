// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.controller;

import bi.cefore.rusi.patrimoine.dto.request.PlanAmortissementRequest;
import bi.cefore.rusi.patrimoine.dto.response.PlanAmortissementResponse;
import bi.cefore.rusi.patrimoine.service.PlanAmortissementService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de plans amortissement : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/patrimoine/plans-amortissement")
@Tag(name = "Immobilisations — Plans amortissement")
public class PlanAmortissementController extends AbstractCrudController<PlanAmortissementRequest, PlanAmortissementResponse> {

    public PlanAmortissementController(PlanAmortissementService service) {
        super(service, "PLANS_AMORTISSEMENT");
    }
}
