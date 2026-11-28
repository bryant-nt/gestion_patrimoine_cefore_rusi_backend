// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.controller;

import bi.cefore.rusi.stocks.dto.request.InventaireStockLigneRequest;
import bi.cefore.rusi.stocks.dto.response.InventaireStockLigneResponse;
import bi.cefore.rusi.stocks.service.InventaireStockLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de inventaires stock lignes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/stocks/inventaires-stock-lignes")
@Tag(name = "Stocks — Inventaires stock lignes")
public class InventaireStockLigneController extends AbstractCrudController<InventaireStockLigneRequest, InventaireStockLigneResponse> {

    public InventaireStockLigneController(InventaireStockLigneService service) {
        super(service, "INVENTAIRES_STOCK_LIGNES");
    }
}
