// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.analytique.controller;

import bi.cefore.rusi.analytique.dto.request.AxeAnalytiqueRequest;
import bi.cefore.rusi.analytique.dto.response.AxeAnalytiqueResponse;
import bi.cefore.rusi.analytique.service.AxeAnalytiqueService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de axes analytiques : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/analytique/axes-analytiques")
@Tag(name = "Analytique — Axes analytiques")
public class AxeAnalytiqueController extends AbstractCrudController<AxeAnalytiqueRequest, AxeAnalytiqueResponse> {

    public AxeAnalytiqueController(AxeAnalytiqueService service) {
        super(service, "AXES_ANALYTIQUES");
    }
}
