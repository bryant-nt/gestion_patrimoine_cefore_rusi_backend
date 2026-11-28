// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.controller;

import bi.cefore.rusi.rh.dto.request.AffectationPersonnelRequest;
import bi.cefore.rusi.rh.dto.response.AffectationPersonnelResponse;
import bi.cefore.rusi.rh.service.AffectationPersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de affectations personnel : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/rh/affectations-personnel")
@Tag(name = "Ressources humaines — Affectations personnel")
public class AffectationPersonnelController extends AbstractCrudController<AffectationPersonnelRequest, AffectationPersonnelResponse> {

    public AffectationPersonnelController(AffectationPersonnelService service) {
        super(service, "AFFECTATIONS_PERSONNEL");
    }
}
