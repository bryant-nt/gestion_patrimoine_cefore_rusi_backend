// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.dto.request.CotisationPaieRequest;
import bi.cefore.rusi.paie.dto.response.CotisationPaieResponse;
import bi.cefore.rusi.paie.service.CotisationPaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de cotisations paie : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/paie/cotisations-paie")
@Tag(name = "Paie — Cotisations paie")
public class CotisationPaieController extends AbstractCrudController<CotisationPaieRequest, CotisationPaieResponse> {

    public CotisationPaieController(CotisationPaieService service) {
        super(service, "COTISATIONS_PAIE");
    }
}
