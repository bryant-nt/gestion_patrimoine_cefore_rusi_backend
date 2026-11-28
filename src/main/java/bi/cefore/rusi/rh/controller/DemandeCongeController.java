// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.controller;

import bi.cefore.rusi.rh.dto.request.DemandeCongeRequest;
import bi.cefore.rusi.rh.dto.response.DemandeCongeResponse;
import bi.cefore.rusi.rh.service.DemandeCongeService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de demandes congés : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/rh/demandes-conges")
@Tag(name = "Ressources humaines — Demandes congés")
public class DemandeCongeController extends AbstractCrudController<DemandeCongeRequest, DemandeCongeResponse> {

    public DemandeCongeController(DemandeCongeService service) {
        super(service, "DEMANDES_CONGES");
    }
}
