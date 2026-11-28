// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.dto.request.CategorieRubriquePaieRequest;
import bi.cefore.rusi.paie.dto.response.CategorieRubriquePaieResponse;
import bi.cefore.rusi.paie.service.CategorieRubriquePaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de catégories rubriques paie : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/paie/categories-rubriques-paie")
@Tag(name = "Paie — Catégories rubriques paie")
public class CategorieRubriquePaieController extends AbstractCrudController<CategorieRubriquePaieRequest, CategorieRubriquePaieResponse> {

    public CategorieRubriquePaieController(CategorieRubriquePaieService service) {
        super(service, "CATEGORIES_RUBRIQUES_PAIE");
    }
}
