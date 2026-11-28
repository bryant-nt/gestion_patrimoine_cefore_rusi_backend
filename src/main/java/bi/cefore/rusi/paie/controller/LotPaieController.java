// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.dto.request.LotPaieRequest;
import bi.cefore.rusi.paie.dto.response.LotPaieResponse;
import bi.cefore.rusi.paie.service.LotPaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de lots paie : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/paie/lots-paie")
@Tag(name = "Paie — Lots paie")
public class LotPaieController extends AbstractCrudController<LotPaieRequest, LotPaieResponse> {

    public LotPaieController(LotPaieService service) {
        super(service, "LOTS_PAIE");
    }
}
