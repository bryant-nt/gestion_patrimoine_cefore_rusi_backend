// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.controller;

import bi.cefore.rusi.referentiel.dto.request.TauxChangeRequest;
import bi.cefore.rusi.referentiel.dto.response.TauxChangeResponse;
import bi.cefore.rusi.referentiel.service.TauxChangeService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de taux change : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/referentiel/taux-change")
@Tag(name = "Référentiels — Taux change")
public class TauxChangeController extends AbstractCrudController<TauxChangeRequest, TauxChangeResponse> {

    public TauxChangeController(TauxChangeService service) {
        super(service, "TAUX_CHANGE");
    }
}
