// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.controller;

import bi.cefore.rusi.previsions.dto.request.CategorieCoutRequest;
import bi.cefore.rusi.previsions.dto.response.CategorieCoutResponse;
import bi.cefore.rusi.previsions.service.CategorieCoutService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de catégories coûts : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/previsions/categories-couts")
@Tag(name = "Prévisions d'investissement — Catégories coûts")
public class CategorieCoutController extends AbstractCrudController<CategorieCoutRequest, CategorieCoutResponse> {

    public CategorieCoutController(CategorieCoutService service) {
        super(service, "CATEGORIES_COUTS");
    }
}
