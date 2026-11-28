// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.controller;

import bi.cefore.rusi.rh.dto.request.FonctionPersonnelRequest;
import bi.cefore.rusi.rh.dto.response.FonctionPersonnelResponse;
import bi.cefore.rusi.rh.service.FonctionPersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de fonctions personnel : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/rh/fonctions-personnel")
@Tag(name = "Ressources humaines — Fonctions personnel")
public class FonctionPersonnelController extends AbstractCrudController<FonctionPersonnelRequest, FonctionPersonnelResponse> {

    public FonctionPersonnelController(FonctionPersonnelService service) {
        super(service, "FONCTIONS_PERSONNEL");
    }
}
