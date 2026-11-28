// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.controller;

import bi.cefore.rusi.previsions.dto.request.ProjetPrevisionObjectifRequest;
import bi.cefore.rusi.previsions.dto.response.ProjetPrevisionObjectifResponse;
import bi.cefore.rusi.previsions.service.ProjetPrevisionObjectifService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de projets prévisions objectifs : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/previsions/projets-previsions-objectifs")
@Tag(name = "Prévisions d'investissement — Projets prévisions objectifs")
public class ProjetPrevisionObjectifController extends AbstractCrudController<ProjetPrevisionObjectifRequest, ProjetPrevisionObjectifResponse> {

    public ProjetPrevisionObjectifController(ProjetPrevisionObjectifService service) {
        super(service, "PROJETS_PREVISIONS_OBJECTIFS");
    }
}
