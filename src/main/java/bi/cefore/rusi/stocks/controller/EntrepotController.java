// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.controller;

import bi.cefore.rusi.stocks.dto.request.EntrepotRequest;
import bi.cefore.rusi.stocks.dto.response.EntrepotResponse;
import bi.cefore.rusi.stocks.service.EntrepotService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de entrepôts : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/stocks/entrepots")
@Tag(name = "Stocks — Entrepôts")
public class EntrepotController extends AbstractCrudController<EntrepotRequest, EntrepotResponse> {

    public EntrepotController(EntrepotService service) {
        super(service, "ENTREPOTS");
    }
}
