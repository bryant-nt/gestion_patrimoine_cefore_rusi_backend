// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.controller;

import bi.cefore.rusi.stocks.dto.request.InventaireStockRequest;
import bi.cefore.rusi.stocks.dto.response.InventaireStockResponse;
import bi.cefore.rusi.stocks.service.InventaireStockService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de inventaires stock : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/stocks/inventaires-stock")
@Tag(name = "Stocks — Inventaires stock")
public class InventaireStockController extends AbstractCrudController<InventaireStockRequest, InventaireStockResponse> {

    public InventaireStockController(InventaireStockService service) {
        super(service, "INVENTAIRES_STOCK");
    }
}
