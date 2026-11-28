// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.controller;

import bi.cefore.rusi.patrimoine.dto.request.SortieImmobilisationRequest;
import bi.cefore.rusi.patrimoine.dto.response.SortieImmobilisationResponse;
import bi.cefore.rusi.patrimoine.service.SortieImmobilisationService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de sorties immobilisations : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/patrimoine/sorties-immobilisations")
@Tag(name = "Immobilisations — Sorties immobilisations")
public class SortieImmobilisationController extends AbstractCrudController<SortieImmobilisationRequest, SortieImmobilisationResponse> {

    public SortieImmobilisationController(SortieImmobilisationService service) {
        super(service, "SORTIES_IMMOBILISATIONS");
    }
}
