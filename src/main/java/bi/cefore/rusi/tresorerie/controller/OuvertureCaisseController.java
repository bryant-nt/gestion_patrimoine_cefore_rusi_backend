// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.controller;

import bi.cefore.rusi.tresorerie.dto.request.OuvertureCaisseRequest;
import bi.cefore.rusi.tresorerie.dto.response.OuvertureCaisseResponse;
import bi.cefore.rusi.tresorerie.service.OuvertureCaisseService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de ouvertures caisses : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/tresorerie/ouvertures-caisses")
@Tag(name = "Trésorerie — Ouvertures caisses")
public class OuvertureCaisseController extends AbstractCrudController<OuvertureCaisseRequest, OuvertureCaisseResponse> {

    public OuvertureCaisseController(OuvertureCaisseService service) {
        super(service, "OUVERTURES_CAISSES");
    }
}
