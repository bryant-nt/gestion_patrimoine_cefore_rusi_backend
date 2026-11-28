// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.controller;

import bi.cefore.rusi.referentiel.dto.request.CategorieTaxeRequest;
import bi.cefore.rusi.referentiel.dto.response.CategorieTaxeResponse;
import bi.cefore.rusi.referentiel.service.CategorieTaxeService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de catégories taxes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/referentiel/categories-taxes")
@Tag(name = "Référentiels — Catégories taxes")
public class CategorieTaxeController extends AbstractCrudController<CategorieTaxeRequest, CategorieTaxeResponse> {

    public CategorieTaxeController(CategorieTaxeService service) {
        super(service, "CATEGORIES_TAXES");
    }
}
