// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.controller;

import bi.cefore.rusi.ventes.dto.request.CoutProductionRequest;
import bi.cefore.rusi.ventes.dto.response.CoutProductionResponse;
import bi.cefore.rusi.ventes.service.CoutProductionService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de coûts production : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/ventes/couts-production")
@Tag(name = "Ventes & recettes — Coûts production")
public class CoutProductionController extends AbstractCrudController<CoutProductionRequest, CoutProductionResponse> {

    public CoutProductionController(CoutProductionService service) {
        super(service, "COUTS_PRODUCTION");
    }
}
