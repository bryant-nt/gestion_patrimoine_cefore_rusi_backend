// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.controller;

import bi.cefore.rusi.patrimoine.dto.request.AmortissementRequest;
import bi.cefore.rusi.patrimoine.dto.response.AmortissementResponse;
import bi.cefore.rusi.patrimoine.service.AmortissementService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de amortissements : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/patrimoine/amortissements")
@Tag(name = "Immobilisations — Amortissements")
public class AmortissementController extends AbstractCrudController<AmortissementRequest, AmortissementResponse> {

    public AmortissementController(AmortissementService service) {
        super(service, "AMORTISSEMENTS");
    }
}
