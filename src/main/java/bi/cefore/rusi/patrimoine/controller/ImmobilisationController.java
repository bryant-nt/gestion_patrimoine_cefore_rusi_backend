// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.controller;

import bi.cefore.rusi.patrimoine.dto.request.ImmobilisationRequest;
import bi.cefore.rusi.patrimoine.dto.response.ImmobilisationResponse;
import bi.cefore.rusi.patrimoine.service.ImmobilisationService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de immobilisations : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/patrimoine/immobilisations")
@Tag(name = "Immobilisations — Immobilisations")
public class ImmobilisationController extends AbstractCrudController<ImmobilisationRequest, ImmobilisationResponse> {

    public ImmobilisationController(ImmobilisationService service) {
        super(service, "IMMOBILISATIONS");
    }
}
