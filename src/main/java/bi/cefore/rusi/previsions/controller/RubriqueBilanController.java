// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.controller;

import bi.cefore.rusi.previsions.dto.request.RubriqueBilanRequest;
import bi.cefore.rusi.previsions.dto.response.RubriqueBilanResponse;
import bi.cefore.rusi.previsions.service.RubriqueBilanService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de rubriques bilan : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/previsions/rubriques-bilan")
@Tag(name = "Prévisions d'investissement — Rubriques bilan")
public class RubriqueBilanController extends AbstractCrudController<RubriqueBilanRequest, RubriqueBilanResponse> {

    public RubriqueBilanController(RubriqueBilanService service) {
        super(service, "RUBRIQUES_BILAN");
    }
}
