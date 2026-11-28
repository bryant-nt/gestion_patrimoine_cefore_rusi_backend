// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.dto.request.RubriqueCategoriePersonnelRequest;
import bi.cefore.rusi.paie.dto.response.RubriqueCategoriePersonnelResponse;
import bi.cefore.rusi.paie.service.RubriqueCategoriePersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de rubriques catégories personnel : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/paie/rubriques-categories-personnel")
@Tag(name = "Paie — Rubriques catégories personnel")
public class RubriqueCategoriePersonnelController extends AbstractCrudController<RubriqueCategoriePersonnelRequest, RubriqueCategoriePersonnelResponse> {

    public RubriqueCategoriePersonnelController(RubriqueCategoriePersonnelService service) {
        super(service, "RUBRIQUES_CATEGORIES_PERSONNEL");
    }
}
