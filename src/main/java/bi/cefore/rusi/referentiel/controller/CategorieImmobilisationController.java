// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.controller;

import bi.cefore.rusi.referentiel.dto.request.CategorieImmobilisationRequest;
import bi.cefore.rusi.referentiel.dto.response.CategorieImmobilisationResponse;
import bi.cefore.rusi.referentiel.service.CategorieImmobilisationService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de catégories immobilisations : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/referentiel/categories-immobilisations")
@Tag(name = "Référentiels — Catégories immobilisations")
public class CategorieImmobilisationController extends AbstractCrudController<CategorieImmobilisationRequest, CategorieImmobilisationResponse> {

    public CategorieImmobilisationController(CategorieImmobilisationService service) {
        super(service, "CATEGORIES_IMMOBILISATIONS");
    }
}
