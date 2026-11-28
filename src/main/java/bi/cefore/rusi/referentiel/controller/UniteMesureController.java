// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.controller;

import bi.cefore.rusi.referentiel.dto.request.UniteMesureRequest;
import bi.cefore.rusi.referentiel.dto.response.UniteMesureResponse;
import bi.cefore.rusi.referentiel.service.UniteMesureService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de unités mesure : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/referentiel/unites-mesure")
@Tag(name = "Référentiels — Unités mesure")
public class UniteMesureController extends AbstractCrudController<UniteMesureRequest, UniteMesureResponse> {

    public UniteMesureController(UniteMesureService service) {
        super(service, "UNITES_MESURE");
    }
}
