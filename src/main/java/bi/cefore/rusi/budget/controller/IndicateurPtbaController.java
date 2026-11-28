// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.controller;

import bi.cefore.rusi.budget.dto.request.IndicateurPtbaRequest;
import bi.cefore.rusi.budget.dto.response.IndicateurPtbaResponse;
import bi.cefore.rusi.budget.service.IndicateurPtbaService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de indicateurs ptba : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/budget/indicateurs-ptba")
@Tag(name = "Budget & PTBA — Indicateurs PTBA")
public class IndicateurPtbaController extends AbstractCrudController<IndicateurPtbaRequest, IndicateurPtbaResponse> {

    public IndicateurPtbaController(IndicateurPtbaService service) {
        super(service, "INDICATEURS_PTBA");
    }
}
