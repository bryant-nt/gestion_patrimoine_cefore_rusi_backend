// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.controller;

import bi.cefore.rusi.stocks.dto.request.RequisitionStockLigneRequest;
import bi.cefore.rusi.stocks.dto.response.RequisitionStockLigneResponse;
import bi.cefore.rusi.stocks.service.RequisitionStockLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de réquisitions stock lignes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/stocks/requisitions-stock-lignes")
@Tag(name = "Stocks — Réquisitions stock lignes")
public class RequisitionStockLigneController extends AbstractCrudController<RequisitionStockLigneRequest, RequisitionStockLigneResponse> {

    public RequisitionStockLigneController(RequisitionStockLigneService service) {
        super(service, "REQUISITIONS_STOCK_LIGNES");
    }
}
