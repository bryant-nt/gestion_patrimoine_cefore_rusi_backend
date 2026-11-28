// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.controller;

import bi.cefore.rusi.tresorerie.dto.request.MouvementCaisseRequest;
import bi.cefore.rusi.tresorerie.dto.response.MouvementCaisseResponse;
import bi.cefore.rusi.tresorerie.service.MouvementCaisseService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de mouvements caisse : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/tresorerie/mouvements-caisse")
@Tag(name = "Trésorerie — Mouvements caisse")
public class MouvementCaisseController extends AbstractCrudController<MouvementCaisseRequest, MouvementCaisseResponse> {

    public MouvementCaisseController(MouvementCaisseService service) {
        super(service, "MOUVEMENTS_CAISSE");
    }
}
