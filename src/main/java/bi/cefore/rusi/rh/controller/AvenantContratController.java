// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.controller;

import bi.cefore.rusi.rh.dto.request.AvenantContratRequest;
import bi.cefore.rusi.rh.dto.response.AvenantContratResponse;
import bi.cefore.rusi.rh.service.AvenantContratService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de avenants contrats : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/rh/avenants-contrats")
@Tag(name = "Ressources humaines — Avenants contrats")
public class AvenantContratController extends AbstractCrudController<AvenantContratRequest, AvenantContratResponse> {

    public AvenantContratController(AvenantContratService service) {
        super(service, "AVENANTS_CONTRATS");
    }
}
