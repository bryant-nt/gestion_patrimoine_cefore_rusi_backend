// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.controller;

import bi.cefore.rusi.stocks.dto.request.ArticleRequest;
import bi.cefore.rusi.stocks.dto.response.ArticleResponse;
import bi.cefore.rusi.stocks.service.ArticleService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de articles : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/stocks/articles")
@Tag(name = "Stocks — Articles")
public class ArticleController extends AbstractCrudController<ArticleRequest, ArticleResponse> {

    public ArticleController(ArticleService service) {
        super(service, "ARTICLES");
    }
}
