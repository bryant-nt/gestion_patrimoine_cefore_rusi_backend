// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.controller;

import bi.cefore.rusi.referentiel.dto.request.TiersRequest;
import bi.cefore.rusi.referentiel.dto.response.TiersResponse;
import bi.cefore.rusi.referentiel.service.TiersService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de tiers : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/referentiel/tiers")
@Tag(name = "Référentiels — Tiers")
public class TiersController extends AbstractCrudController<TiersRequest, TiersResponse> {

    public TiersController(TiersService service) {
        super(service, "TIERS");
    }
}
