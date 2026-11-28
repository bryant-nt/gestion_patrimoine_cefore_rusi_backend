// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.controller;

import bi.cefore.rusi.rh.dto.request.CategoriePersonnelRequest;
import bi.cefore.rusi.rh.dto.response.CategoriePersonnelResponse;
import bi.cefore.rusi.rh.service.CategoriePersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de catégories personnel : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/rh/categories-personnel")
@Tag(name = "Ressources humaines — Catégories personnel")
public class CategoriePersonnelController extends AbstractCrudController<CategoriePersonnelRequest, CategoriePersonnelResponse> {

    public CategoriePersonnelController(CategoriePersonnelService service) {
        super(service, "CATEGORIES_PERSONNEL");
    }
}
