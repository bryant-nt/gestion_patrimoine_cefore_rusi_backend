// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.controller;

import bi.cefore.rusi.stocks.dto.request.MouvementStockRequest;
import bi.cefore.rusi.stocks.dto.response.MouvementStockResponse;
import bi.cefore.rusi.stocks.service.MouvementStockService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de mouvements stock : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/stocks/mouvements-stock")
@Tag(name = "Stocks — Mouvements stock")
public class MouvementStockController extends AbstractCrudController<MouvementStockRequest, MouvementStockResponse> {

    public MouvementStockController(MouvementStockService service) {
        super(service, "MOUVEMENTS_STOCK");
    }
}
