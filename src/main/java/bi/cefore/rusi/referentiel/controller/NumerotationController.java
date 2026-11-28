// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.controller;

import bi.cefore.rusi.referentiel.dto.request.NumerotationRequest;
import bi.cefore.rusi.referentiel.dto.response.NumerotationResponse;
import bi.cefore.rusi.referentiel.service.NumerotationService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de numérotations : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/referentiel/numerotations")
@Tag(name = "Référentiels — Numérotations")
public class NumerotationController extends AbstractCrudController<NumerotationRequest, NumerotationResponse> {

    public NumerotationController(NumerotationService service) {
        super(service, "NUMEROTATIONS");
    }
}
