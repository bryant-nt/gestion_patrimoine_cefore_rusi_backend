// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.controller;

import bi.cefore.rusi.previsions.dto.request.InvestissementRequest;
import bi.cefore.rusi.previsions.dto.response.InvestissementResponse;
import bi.cefore.rusi.previsions.service.InvestissementService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de investissements : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/previsions/investissements")
@Tag(name = "Prévisions d'investissement — Investissements")
public class InvestissementController extends AbstractCrudController<InvestissementRequest, InvestissementResponse> {

    public InvestissementController(InvestissementService service) {
        super(service, "INVESTISSEMENTS");
    }
}
