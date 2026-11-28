// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.controller;

import bi.cefore.rusi.previsions.dto.request.VersionPrevisionFinanciereRequest;
import bi.cefore.rusi.previsions.dto.response.VersionPrevisionFinanciereResponse;
import bi.cefore.rusi.previsions.service.VersionPrevisionFinanciereService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de versions prévisions financières : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/previsions/versions-previsions-financieres")
@Tag(name = "Prévisions d'investissement — Versions prévisions financières")
public class VersionPrevisionFinanciereController extends AbstractCrudController<VersionPrevisionFinanciereRequest, VersionPrevisionFinanciereResponse> {

    public VersionPrevisionFinanciereController(VersionPrevisionFinanciereService service) {
        super(service, "VERSIONS_PREVISIONS_FINANCIERES");
    }
}
