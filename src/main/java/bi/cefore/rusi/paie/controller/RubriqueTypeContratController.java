// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.dto.request.RubriqueTypeContratRequest;
import bi.cefore.rusi.paie.dto.response.RubriqueTypeContratResponse;
import bi.cefore.rusi.paie.service.RubriqueTypeContratService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de rubriques types contrats : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/paie/rubriques-types-contrats")
@Tag(name = "Paie — Rubriques types contrats")
public class RubriqueTypeContratController extends AbstractCrudController<RubriqueTypeContratRequest, RubriqueTypeContratResponse> {

    public RubriqueTypeContratController(RubriqueTypeContratService service) {
        super(service, "RUBRIQUES_TYPES_CONTRATS");
    }
}
