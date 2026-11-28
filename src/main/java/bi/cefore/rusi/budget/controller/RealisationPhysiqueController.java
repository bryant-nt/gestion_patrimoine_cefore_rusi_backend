// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.controller;

import bi.cefore.rusi.budget.dto.request.RealisationPhysiqueRequest;
import bi.cefore.rusi.budget.dto.response.RealisationPhysiqueResponse;
import bi.cefore.rusi.budget.service.RealisationPhysiqueService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de réalisations physiques : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/budget/realisations-physiques")
@Tag(name = "Budget & PTBA — Réalisations physiques")
public class RealisationPhysiqueController extends AbstractCrudController<RealisationPhysiqueRequest, RealisationPhysiqueResponse> {

    public RealisationPhysiqueController(RealisationPhysiqueService service) {
        super(service, "REALISATIONS_PHYSIQUES");
    }
}
