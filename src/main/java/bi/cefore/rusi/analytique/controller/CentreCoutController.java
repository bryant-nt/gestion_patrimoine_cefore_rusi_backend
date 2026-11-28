// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.analytique.controller;

import bi.cefore.rusi.analytique.dto.request.CentreCoutRequest;
import bi.cefore.rusi.analytique.dto.response.CentreCoutResponse;
import bi.cefore.rusi.analytique.service.CentreCoutService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de centres coûts : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/analytique/centres-couts")
@Tag(name = "Analytique — Centres coûts")
public class CentreCoutController extends AbstractCrudController<CentreCoutRequest, CentreCoutResponse> {

    public CentreCoutController(CentreCoutService service) {
        super(service, "CENTRES_COUTS");
    }
}
