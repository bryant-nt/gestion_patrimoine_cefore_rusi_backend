// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.controller;

import bi.cefore.rusi.referentiel.dto.request.TiersClientRequest;
import bi.cefore.rusi.referentiel.dto.response.TiersClientResponse;
import bi.cefore.rusi.referentiel.service.TiersClientService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de tiers clients : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/referentiel/tiers-clients")
@Tag(name = "Référentiels — Tiers clients")
public class TiersClientController extends AbstractCrudController<TiersClientRequest, TiersClientResponse> {

    public TiersClientController(TiersClientService service) {
        super(service, "TIERS_CLIENTS");
    }
}
