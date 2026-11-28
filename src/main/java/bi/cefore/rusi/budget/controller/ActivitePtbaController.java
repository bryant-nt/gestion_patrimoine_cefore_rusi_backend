// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.controller;

import bi.cefore.rusi.budget.dto.request.ActivitePtbaRequest;
import bi.cefore.rusi.budget.dto.response.ActivitePtbaResponse;
import bi.cefore.rusi.budget.service.ActivitePtbaService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de activités ptba : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/budget/activites-ptba")
@Tag(name = "Budget & PTBA — Activités PTBA")
public class ActivitePtbaController extends AbstractCrudController<ActivitePtbaRequest, ActivitePtbaResponse> {

    public ActivitePtbaController(ActivitePtbaService service) {
        super(service, "ACTIVITES_PTBA");
    }
}
