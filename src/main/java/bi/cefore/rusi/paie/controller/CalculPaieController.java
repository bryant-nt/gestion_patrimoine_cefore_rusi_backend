// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.dto.request.CalculPaieRequest;
import bi.cefore.rusi.paie.dto.response.CalculPaieResponse;
import bi.cefore.rusi.paie.service.CalculPaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de calculs paie : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/paie/calculs-paie")
@Tag(name = "Paie — Calculs paie")
public class CalculPaieController extends AbstractCrudController<CalculPaieRequest, CalculPaieResponse> {

    public CalculPaieController(CalculPaieService service) {
        super(service, "CALCULS_PAIE");
    }
}
