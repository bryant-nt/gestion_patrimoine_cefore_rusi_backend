// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.controller;

import bi.cefore.rusi.stocks.dto.request.SeuilStockRequest;
import bi.cefore.rusi.stocks.dto.response.SeuilStockResponse;
import bi.cefore.rusi.stocks.service.SeuilStockService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de seuils stock : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/stocks/seuils-stock")
@Tag(name = "Stocks — Seuils stock")
public class SeuilStockController extends AbstractCrudController<SeuilStockRequest, SeuilStockResponse> {

    public SeuilStockController(SeuilStockService service) {
        super(service, "SEUILS_STOCK");
    }
}
