// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.controller;

import bi.cefore.rusi.rh.dto.request.HistoriqueAffectationPersonnelRequest;
import bi.cefore.rusi.rh.dto.response.HistoriqueAffectationPersonnelResponse;
import bi.cefore.rusi.rh.service.HistoriqueAffectationPersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de historique affectations personnel : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/rh/historique-affectations-personnel")
@Tag(name = "Ressources humaines — Historique affectations personnel")
public class HistoriqueAffectationPersonnelController extends AbstractCrudController<HistoriqueAffectationPersonnelRequest, HistoriqueAffectationPersonnelResponse> {

    public HistoriqueAffectationPersonnelController(HistoriqueAffectationPersonnelService service) {
        super(service, "HISTORIQUE_AFFECTATIONS_PERSONNEL");
    }
}
