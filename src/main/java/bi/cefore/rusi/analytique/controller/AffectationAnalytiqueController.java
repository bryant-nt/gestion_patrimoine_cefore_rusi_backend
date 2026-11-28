// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.analytique.controller;

import bi.cefore.rusi.analytique.dto.request.AffectationAnalytiqueRequest;
import bi.cefore.rusi.analytique.dto.response.AffectationAnalytiqueResponse;
import bi.cefore.rusi.analytique.service.AffectationAnalytiqueService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de affectations analytiques : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/analytique/affectations-analytiques")
@Tag(name = "Analytique — Affectations analytiques")
public class AffectationAnalytiqueController extends AbstractCrudController<AffectationAnalytiqueRequest, AffectationAnalytiqueResponse> {

    public AffectationAnalytiqueController(AffectationAnalytiqueService service) {
        super(service, "AFFECTATIONS_ANALYTIQUES");
    }
}
