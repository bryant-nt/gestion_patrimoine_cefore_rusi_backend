// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.controller;

import bi.cefore.rusi.previsions.dto.request.ProjetPrevisionCoutRequest;
import bi.cefore.rusi.previsions.dto.response.ProjetPrevisionCoutResponse;
import bi.cefore.rusi.previsions.service.ProjetPrevisionCoutService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de projets prévisions coûts : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/previsions/projets-previsions-couts")
@Tag(name = "Prévisions d'investissement — Projets prévisions coûts")
public class ProjetPrevisionCoutController extends AbstractCrudController<ProjetPrevisionCoutRequest, ProjetPrevisionCoutResponse> {

    public ProjetPrevisionCoutController(ProjetPrevisionCoutService service) {
        super(service, "PROJETS_PREVISIONS_COUTS");
    }
}
