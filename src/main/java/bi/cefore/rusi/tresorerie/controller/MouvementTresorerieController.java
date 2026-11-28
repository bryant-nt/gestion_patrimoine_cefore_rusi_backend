// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.controller;

import bi.cefore.rusi.tresorerie.dto.request.MouvementTresorerieRequest;
import bi.cefore.rusi.tresorerie.dto.response.MouvementTresorerieResponse;
import bi.cefore.rusi.tresorerie.service.MouvementTresorerieService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de mouvements trésorerie : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/tresorerie/mouvements-tresorerie")
@Tag(name = "Trésorerie — Mouvements trésorerie")
public class MouvementTresorerieController extends AbstractCrudController<MouvementTresorerieRequest, MouvementTresorerieResponse> {

    public MouvementTresorerieController(MouvementTresorerieService service) {
        super(service, "MOUVEMENTS_TRESORERIE");
    }
}
