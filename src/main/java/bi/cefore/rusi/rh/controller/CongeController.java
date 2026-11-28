// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.controller;

import bi.cefore.rusi.rh.dto.request.CongeRequest;
import bi.cefore.rusi.rh.dto.response.CongeResponse;
import bi.cefore.rusi.rh.service.CongeService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de congés : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/rh/conges")
@Tag(name = "Ressources humaines — Congés")
public class CongeController extends AbstractCrudController<CongeRequest, CongeResponse> {

    public CongeController(CongeService service) {
        super(service, "CONGES");
    }
}
