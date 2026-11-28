// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.controller;

import bi.cefore.rusi.referentiel.dto.request.TaxeRequest;
import bi.cefore.rusi.referentiel.dto.response.TaxeResponse;
import bi.cefore.rusi.referentiel.service.TaxeService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de taxes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/referentiel/taxes")
@Tag(name = "Référentiels — Taxes")
public class TaxeController extends AbstractCrudController<TaxeRequest, TaxeResponse> {

    public TaxeController(TaxeService service) {
        super(service, "TAXES");
    }
}
