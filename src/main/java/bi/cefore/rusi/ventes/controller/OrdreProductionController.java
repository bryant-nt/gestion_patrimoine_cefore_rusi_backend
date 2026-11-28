// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.controller;

import bi.cefore.rusi.ventes.dto.request.OrdreProductionRequest;
import bi.cefore.rusi.ventes.dto.response.OrdreProductionResponse;
import bi.cefore.rusi.ventes.service.OrdreProductionService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de ordres production : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/ventes/ordres-production")
@Tag(name = "Ventes & recettes — Ordres production")
public class OrdreProductionController extends AbstractCrudController<OrdreProductionRequest, OrdreProductionResponse> {

    public OrdreProductionController(OrdreProductionService service) {
        super(service, "ORDRES_PRODUCTION");
    }
}
