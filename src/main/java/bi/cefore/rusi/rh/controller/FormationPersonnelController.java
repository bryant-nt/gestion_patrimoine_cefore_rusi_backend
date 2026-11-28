// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.controller;

import bi.cefore.rusi.rh.dto.request.FormationPersonnelRequest;
import bi.cefore.rusi.rh.dto.response.FormationPersonnelResponse;
import bi.cefore.rusi.rh.service.FormationPersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de formations personnel : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/rh/formations-personnel")
@Tag(name = "Ressources humaines — Formations personnel")
public class FormationPersonnelController extends AbstractCrudController<FormationPersonnelRequest, FormationPersonnelResponse> {

    public FormationPersonnelController(FormationPersonnelService service) {
        super(service, "FORMATIONS_PERSONNEL");
    }
}
