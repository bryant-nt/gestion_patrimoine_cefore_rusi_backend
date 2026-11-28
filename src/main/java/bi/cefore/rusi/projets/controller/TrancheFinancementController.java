// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.controller;

import bi.cefore.rusi.projets.dto.request.TrancheFinancementRequest;
import bi.cefore.rusi.projets.dto.response.TrancheFinancementResponse;
import bi.cefore.rusi.projets.service.TrancheFinancementService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de tranches financement : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/projets/tranches-financement")
@Tag(name = "Projets & bailleurs — Tranches financement")
public class TrancheFinancementController extends AbstractCrudController<TrancheFinancementRequest, TrancheFinancementResponse> {

    public TrancheFinancementController(TrancheFinancementService service) {
        super(service, "TRANCHES_FINANCEMENT");
    }
}
