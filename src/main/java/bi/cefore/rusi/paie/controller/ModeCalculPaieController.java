// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.dto.request.ModeCalculPaieRequest;
import bi.cefore.rusi.paie.dto.response.ModeCalculPaieResponse;
import bi.cefore.rusi.paie.service.ModeCalculPaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de modes calcul paie : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/paie/modes-calcul-paie")
@Tag(name = "Paie — Modes calcul paie")
public class ModeCalculPaieController extends AbstractCrudController<ModeCalculPaieRequest, ModeCalculPaieResponse> {

    public ModeCalculPaieController(ModeCalculPaieService service) {
        super(service, "MODES_CALCUL_PAIE");
    }
}
