// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.controller;

import bi.cefore.rusi.referentiel.dto.request.TiersContactRequest;
import bi.cefore.rusi.referentiel.dto.response.TiersContactResponse;
import bi.cefore.rusi.referentiel.service.TiersContactService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de tiers contacts : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/referentiel/tiers-contacts")
@Tag(name = "Référentiels — Tiers contacts")
public class TiersContactController extends AbstractCrudController<TiersContactRequest, TiersContactResponse> {

    public TiersContactController(TiersContactService service) {
        super(service, "TIERS_CONTACTS");
    }
}
