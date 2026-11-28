// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.controller;

import bi.cefore.rusi.ventes.dto.request.ActiviteProductionRequest;
import bi.cefore.rusi.ventes.dto.response.ActiviteProductionResponse;
import bi.cefore.rusi.ventes.service.ActiviteProductionService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de activités production : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/ventes/activites-production")
@Tag(name = "Ventes & recettes — Activités production")
public class ActiviteProductionController extends AbstractCrudController<ActiviteProductionRequest, ActiviteProductionResponse> {

    public ActiviteProductionController(ActiviteProductionService service) {
        super(service, "ACTIVITES_PRODUCTION");
    }
}
