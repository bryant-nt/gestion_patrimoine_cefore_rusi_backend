// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.controller;

import bi.cefore.rusi.previsions.dto.request.PlanTresoreriePrevisionnelRequest;
import bi.cefore.rusi.previsions.dto.response.PlanTresoreriePrevisionnelResponse;
import bi.cefore.rusi.previsions.service.PlanTresoreriePrevisionnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de plans trésorerie prévisionnels : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/previsions/plans-tresorerie-previsionnels")
@Tag(name = "Prévisions d'investissement — Plans trésorerie prévisionnels")
public class PlanTresoreriePrevisionnelController extends AbstractCrudController<PlanTresoreriePrevisionnelRequest, PlanTresoreriePrevisionnelResponse> {

    public PlanTresoreriePrevisionnelController(PlanTresoreriePrevisionnelService service) {
        super(service, "PLANS_TRESORERIE_PREVISIONNELS");
    }
}
