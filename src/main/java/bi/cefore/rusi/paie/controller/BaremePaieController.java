// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.dto.request.BaremePaieRequest;
import bi.cefore.rusi.paie.dto.response.BaremePaieResponse;
import bi.cefore.rusi.paie.service.BaremePaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de barèmes paie : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/paie/baremes-paie")
@Tag(name = "Paie — Barèmes paie")
public class BaremePaieController extends AbstractCrudController<BaremePaieRequest, BaremePaieResponse> {

    public BaremePaieController(BaremePaieService service) {
        super(service, "BAREMES_PAIE");
    }
}
