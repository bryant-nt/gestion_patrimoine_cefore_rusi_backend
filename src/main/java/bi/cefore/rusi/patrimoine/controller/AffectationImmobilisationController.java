// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.controller;

import bi.cefore.rusi.patrimoine.dto.request.AffectationImmobilisationRequest;
import bi.cefore.rusi.patrimoine.dto.response.AffectationImmobilisationResponse;
import bi.cefore.rusi.patrimoine.service.AffectationImmobilisationService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de affectations immobilisations : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/patrimoine/affectations-immobilisations")
@Tag(name = "Immobilisations — Affectations immobilisations")
public class AffectationImmobilisationController extends AbstractCrudController<AffectationImmobilisationRequest, AffectationImmobilisationResponse> {

    public AffectationImmobilisationController(AffectationImmobilisationService service) {
        super(service, "AFFECTATIONS_IMMOBILISATIONS");
    }
}
