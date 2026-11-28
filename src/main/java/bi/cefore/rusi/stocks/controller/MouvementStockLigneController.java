// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.controller;

import bi.cefore.rusi.stocks.dto.request.MouvementStockLigneRequest;
import bi.cefore.rusi.stocks.dto.response.MouvementStockLigneResponse;
import bi.cefore.rusi.stocks.service.MouvementStockLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de mouvements stock lignes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/stocks/mouvements-stock-lignes")
@Tag(name = "Stocks — Mouvements stock lignes")
public class MouvementStockLigneController extends AbstractCrudController<MouvementStockLigneRequest, MouvementStockLigneResponse> {

    public MouvementStockLigneController(MouvementStockLigneService service) {
        super(service, "MOUVEMENTS_STOCK_LIGNES");
    }
}
