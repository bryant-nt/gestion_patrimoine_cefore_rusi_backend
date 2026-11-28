// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.controller;

import bi.cefore.rusi.rh.dto.request.DossierPersonnelRequest;
import bi.cefore.rusi.rh.dto.response.DossierPersonnelResponse;
import bi.cefore.rusi.rh.service.DossierPersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de dossiers personnel : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/rh/dossiers-personnel")
@Tag(name = "Ressources humaines — Dossiers personnel")
public class DossierPersonnelController extends AbstractCrudController<DossierPersonnelRequest, DossierPersonnelResponse> {

    public DossierPersonnelController(DossierPersonnelService service) {
        super(service, "DOSSIERS_PERSONNEL");
    }
}
