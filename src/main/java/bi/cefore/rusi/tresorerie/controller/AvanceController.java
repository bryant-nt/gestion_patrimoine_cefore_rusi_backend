// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.controller;

import bi.cefore.rusi.tresorerie.dto.request.AvanceRequest;
import bi.cefore.rusi.tresorerie.dto.response.AvanceResponse;
import bi.cefore.rusi.tresorerie.service.AvanceService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de avances : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/tresorerie/avances")
@Tag(name = "Trésorerie — Avances")
public class AvanceController extends AbstractCrudController<AvanceRequest, AvanceResponse> {

    public AvanceController(AvanceService service) {
        super(service, "AVANCES");
    }
}
