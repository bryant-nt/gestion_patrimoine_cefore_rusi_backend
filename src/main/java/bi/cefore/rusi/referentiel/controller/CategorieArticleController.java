// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.controller;

import bi.cefore.rusi.referentiel.dto.request.CategorieArticleRequest;
import bi.cefore.rusi.referentiel.dto.response.CategorieArticleResponse;
import bi.cefore.rusi.referentiel.service.CategorieArticleService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de catégories articles : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/referentiel/categories-articles")
@Tag(name = "Référentiels — Catégories articles")
public class CategorieArticleController extends AbstractCrudController<CategorieArticleRequest, CategorieArticleResponse> {

    public CategorieArticleController(CategorieArticleService service) {
        super(service, "CATEGORIES_ARTICLES");
    }
}
