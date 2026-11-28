// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.dto.request.RubriquePaieRequest;
import bi.cefore.rusi.paie.dto.response.RubriquePaieResponse;
import bi.cefore.rusi.paie.service.RubriquePaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de rubriques paie : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/paie/rubriques-paie")
@Tag(name = "Paie — Rubriques paie")
public class RubriquePaieController extends AbstractCrudController<RubriquePaieRequest, RubriquePaieResponse> {

    public RubriquePaieController(RubriquePaieService service) {
        super(service, "RUBRIQUES_PAIE");
    }
}
