// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.controller;

import bi.cefore.rusi.rh.dto.request.SanctionPersonnelRequest;
import bi.cefore.rusi.rh.dto.response.SanctionPersonnelResponse;
import bi.cefore.rusi.rh.service.SanctionPersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de sanctions personnel : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/rh/sanctions-personnel")
@Tag(name = "Ressources humaines — Sanctions personnel")
public class SanctionPersonnelController extends AbstractCrudController<SanctionPersonnelRequest, SanctionPersonnelResponse> {

    public SanctionPersonnelController(SanctionPersonnelService service) {
        super(service, "SANCTIONS_PERSONNEL");
    }
}
