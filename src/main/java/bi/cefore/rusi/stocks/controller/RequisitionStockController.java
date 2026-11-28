// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.controller;

import bi.cefore.rusi.stocks.dto.request.RequisitionStockRequest;
import bi.cefore.rusi.stocks.dto.response.RequisitionStockResponse;
import bi.cefore.rusi.stocks.service.RequisitionStockService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de réquisitions stock : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/stocks/requisitions-stock")
@Tag(name = "Stocks — Réquisitions stock")
public class RequisitionStockController extends AbstractCrudController<RequisitionStockRequest, RequisitionStockResponse> {

    public RequisitionStockController(RequisitionStockService service) {
        super(service, "REQUISITIONS_STOCK");
    }
}
