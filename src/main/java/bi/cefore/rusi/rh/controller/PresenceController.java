// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.controller;

import bi.cefore.rusi.rh.dto.request.PresenceRequest;
import bi.cefore.rusi.rh.dto.response.PresenceResponse;
import bi.cefore.rusi.rh.service.PresenceService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de présences : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/rh/presences")
@Tag(name = "Ressources humaines — Présences")
public class PresenceController extends AbstractCrudController<PresenceRequest, PresenceResponse> {

    public PresenceController(PresenceService service) {
        super(service, "PRESENCES");
    }
}
