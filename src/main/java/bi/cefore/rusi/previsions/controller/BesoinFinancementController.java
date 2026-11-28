// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.controller;

import bi.cefore.rusi.previsions.dto.request.BesoinFinancementRequest;
import bi.cefore.rusi.previsions.dto.response.BesoinFinancementResponse;
import bi.cefore.rusi.previsions.service.BesoinFinancementService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de besoins financement : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/previsions/besoins-financement")
@Tag(name = "Prévisions d'investissement — Besoins financement")
public class BesoinFinancementController extends AbstractCrudController<BesoinFinancementRequest, BesoinFinancementResponse> {

    public BesoinFinancementController(BesoinFinancementService service) {
        super(service, "BESOINS_FINANCEMENT");
    }
}
