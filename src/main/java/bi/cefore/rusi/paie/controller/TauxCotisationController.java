// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.dto.request.TauxCotisationRequest;
import bi.cefore.rusi.paie.dto.response.TauxCotisationResponse;
import bi.cefore.rusi.paie.service.TauxCotisationService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de taux cotisations : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/paie/taux-cotisations")
@Tag(name = "Paie — Taux cotisations")
public class TauxCotisationController extends AbstractCrudController<TauxCotisationRequest, TauxCotisationResponse> {

    public TauxCotisationController(TauxCotisationService service) {
        super(service, "TAUX_COTISATIONS");
    }
}
