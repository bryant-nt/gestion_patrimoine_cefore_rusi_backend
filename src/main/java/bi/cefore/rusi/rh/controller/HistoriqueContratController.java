// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.controller;

import bi.cefore.rusi.rh.dto.request.HistoriqueContratRequest;
import bi.cefore.rusi.rh.dto.response.HistoriqueContratResponse;
import bi.cefore.rusi.rh.service.HistoriqueContratService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de historique contrats : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/rh/historique-contrats")
@Tag(name = "Ressources humaines — Historique contrats")
public class HistoriqueContratController extends AbstractCrudController<HistoriqueContratRequest, HistoriqueContratResponse> {

    public HistoriqueContratController(HistoriqueContratService service) {
        super(service, "HISTORIQUE_CONTRATS");
    }
}
