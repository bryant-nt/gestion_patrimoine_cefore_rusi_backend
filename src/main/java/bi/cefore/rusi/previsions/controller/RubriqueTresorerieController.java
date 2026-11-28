// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.controller;

import bi.cefore.rusi.previsions.dto.request.RubriqueTresorerieRequest;
import bi.cefore.rusi.previsions.dto.response.RubriqueTresorerieResponse;
import bi.cefore.rusi.previsions.service.RubriqueTresorerieService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de rubriques trésorerie : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/previsions/rubriques-tresorerie")
@Tag(name = "Prévisions d'investissement — Rubriques trésorerie")
public class RubriqueTresorerieController extends AbstractCrudController<RubriqueTresorerieRequest, RubriqueTresorerieResponse> {

    public RubriqueTresorerieController(RubriqueTresorerieService service) {
        super(service, "RUBRIQUES_TRESORERIE");
    }
}
