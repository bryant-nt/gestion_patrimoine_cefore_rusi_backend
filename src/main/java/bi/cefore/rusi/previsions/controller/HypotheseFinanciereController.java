// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.controller;

import bi.cefore.rusi.previsions.dto.request.HypotheseFinanciereRequest;
import bi.cefore.rusi.previsions.dto.response.HypotheseFinanciereResponse;
import bi.cefore.rusi.previsions.service.HypotheseFinanciereService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de hypothèses financières : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/previsions/hypotheses-financieres")
@Tag(name = "Prévisions d'investissement — Hypothèses financières")
public class HypotheseFinanciereController extends AbstractCrudController<HypotheseFinanciereRequest, HypotheseFinanciereResponse> {

    public HypotheseFinanciereController(HypotheseFinanciereService service) {
        super(service, "HYPOTHESES_FINANCIERES");
    }
}
