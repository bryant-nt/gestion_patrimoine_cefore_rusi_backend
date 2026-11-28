// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.controller;

import bi.cefore.rusi.tresorerie.dto.request.JustificationAvanceRequest;
import bi.cefore.rusi.tresorerie.dto.response.JustificationAvanceResponse;
import bi.cefore.rusi.tresorerie.service.JustificationAvanceService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de justifications avances : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/tresorerie/justifications-avances")
@Tag(name = "Trésorerie — Justifications avances")
public class JustificationAvanceController extends AbstractCrudController<JustificationAvanceRequest, JustificationAvanceResponse> {

    public JustificationAvanceController(JustificationAvanceService service) {
        super(service, "JUSTIFICATIONS_AVANCES");
    }
}
