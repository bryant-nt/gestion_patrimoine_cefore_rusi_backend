// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.controller;

import bi.cefore.rusi.projets.dto.request.DepenseEligibleRequest;
import bi.cefore.rusi.projets.dto.response.DepenseEligibleResponse;
import bi.cefore.rusi.projets.service.DepenseEligibleService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de dépenses éligibles : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/projets/depenses-eligibles")
@Tag(name = "Projets & bailleurs — Dépenses éligibles")
public class DepenseEligibleController extends AbstractCrudController<DepenseEligibleRequest, DepenseEligibleResponse> {

    public DepenseEligibleController(DepenseEligibleService service) {
        super(service, "DEPENSES_ELIGIBLES");
    }
}
