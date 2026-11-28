// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.controller;

import bi.cefore.rusi.referentiel.dto.request.LieuxGeographiqueRequest;
import bi.cefore.rusi.referentiel.dto.response.LieuxGeographiqueResponse;
import bi.cefore.rusi.referentiel.service.LieuxGeographiqueService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de lieux géographiques : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/referentiel/lieux-geographiques")
@Tag(name = "Référentiels — Lieux géographiques")
public class LieuxGeographiqueController extends AbstractCrudController<LieuxGeographiqueRequest, LieuxGeographiqueResponse> {

    public LieuxGeographiqueController(LieuxGeographiqueService service) {
        super(service, "LIEUX_GEOGRAPHIQUES");
    }
}
