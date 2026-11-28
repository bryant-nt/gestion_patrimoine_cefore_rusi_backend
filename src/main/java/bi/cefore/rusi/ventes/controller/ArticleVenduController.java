// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.controller;

import bi.cefore.rusi.ventes.dto.request.ArticleVenduRequest;
import bi.cefore.rusi.ventes.dto.response.ArticleVenduResponse;
import bi.cefore.rusi.ventes.service.ArticleVenduService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de articles vendus : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/ventes/articles-vendus")
@Tag(name = "Ventes & recettes — Articles vendus")
public class ArticleVenduController extends AbstractCrudController<ArticleVenduRequest, ArticleVenduResponse> {

    public ArticleVenduController(ArticleVenduService service) {
        super(service, "ARTICLES_VENDUS");
    }
}
