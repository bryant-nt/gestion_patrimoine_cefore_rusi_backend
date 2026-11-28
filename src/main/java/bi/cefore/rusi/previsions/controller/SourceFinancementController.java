// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.controller;

import bi.cefore.rusi.previsions.dto.request.SourceFinancementRequest;
import bi.cefore.rusi.previsions.dto.response.SourceFinancementResponse;
import bi.cefore.rusi.previsions.service.SourceFinancementService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de sources financement : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/previsions/sources-financement")
@Tag(name = "Prévisions d'investissement — Sources financement")
public class SourceFinancementController extends AbstractCrudController<SourceFinancementRequest, SourceFinancementResponse> {

    public SourceFinancementController(SourceFinancementService service) {
        super(service, "SOURCES_FINANCEMENT");
    }
}
