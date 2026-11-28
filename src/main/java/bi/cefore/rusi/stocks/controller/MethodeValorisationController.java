// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.controller;

import bi.cefore.rusi.stocks.dto.request.MethodeValorisationRequest;
import bi.cefore.rusi.stocks.dto.response.MethodeValorisationResponse;
import bi.cefore.rusi.stocks.service.MethodeValorisationService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de méthodes valorisation : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/stocks/methodes-valorisation")
@Tag(name = "Stocks — Méthodes valorisation")
public class MethodeValorisationController extends AbstractCrudController<MethodeValorisationRequest, MethodeValorisationResponse> {

    public MethodeValorisationController(MethodeValorisationService service) {
        super(service, "METHODES_VALORISATION");
    }
}
