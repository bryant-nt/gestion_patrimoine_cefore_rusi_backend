// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.controller;

import bi.cefore.rusi.previsions.dto.request.PlanFinancementRequest;
import bi.cefore.rusi.previsions.dto.response.PlanFinancementResponse;
import bi.cefore.rusi.previsions.service.PlanFinancementService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de plans financement : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/previsions/plans-financement")
@Tag(name = "Prévisions d'investissement — Plans financement")
public class PlanFinancementController extends AbstractCrudController<PlanFinancementRequest, PlanFinancementResponse> {

    public PlanFinancementController(PlanFinancementService service) {
        super(service, "PLANS_FINANCEMENT");
    }
}
