// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.controller;

import bi.cefore.rusi.stocks.dto.request.HistoriqueValorisationRequest;
import bi.cefore.rusi.stocks.dto.response.HistoriqueValorisationResponse;
import bi.cefore.rusi.stocks.service.HistoriqueValorisationService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de historique valorisation : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/stocks/historique-valorisation")
@Tag(name = "Stocks — Historique valorisation")
public class HistoriqueValorisationController extends AbstractCrudController<HistoriqueValorisationRequest, HistoriqueValorisationResponse> {

    public HistoriqueValorisationController(HistoriqueValorisationService service) {
        super(service, "HISTORIQUE_VALORISATION");
    }
}
