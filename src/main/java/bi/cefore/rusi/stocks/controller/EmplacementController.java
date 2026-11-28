// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.controller;

import bi.cefore.rusi.stocks.dto.request.EmplacementRequest;
import bi.cefore.rusi.stocks.dto.response.EmplacementResponse;
import bi.cefore.rusi.stocks.service.EmplacementService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de emplacements : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/stocks/emplacements")
@Tag(name = "Stocks — Emplacements")
public class EmplacementController extends AbstractCrudController<EmplacementRequest, EmplacementResponse> {

    public EmplacementController(EmplacementService service) {
        super(service, "EMPLACEMENTS");
    }
}
