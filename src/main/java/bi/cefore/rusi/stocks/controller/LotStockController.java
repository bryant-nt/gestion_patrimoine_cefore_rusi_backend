// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.controller;

import bi.cefore.rusi.stocks.dto.request.LotStockRequest;
import bi.cefore.rusi.stocks.dto.response.LotStockResponse;
import bi.cefore.rusi.stocks.service.LotStockService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de lots stock : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/stocks/lots-stock")
@Tag(name = "Stocks — Lots stock")
public class LotStockController extends AbstractCrudController<LotStockRequest, LotStockResponse> {

    public LotStockController(LotStockService service) {
        super(service, "LOTS_STOCK");
    }
}
