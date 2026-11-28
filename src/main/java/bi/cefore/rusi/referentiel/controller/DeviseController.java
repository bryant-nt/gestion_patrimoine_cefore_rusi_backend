// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.controller;

import bi.cefore.rusi.referentiel.dto.request.DeviseRequest;
import bi.cefore.rusi.referentiel.dto.response.DeviseResponse;
import bi.cefore.rusi.referentiel.service.DeviseService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de devises : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/referentiel/devises")
@Tag(name = "Référentiels — Devises")
public class DeviseController extends AbstractCrudController<DeviseRequest, DeviseResponse> {

    public DeviseController(DeviseService service) {
        super(service, "DEVISES");
    }
}
