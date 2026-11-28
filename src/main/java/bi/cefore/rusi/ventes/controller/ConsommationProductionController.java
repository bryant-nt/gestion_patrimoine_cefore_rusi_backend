// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.controller;

import bi.cefore.rusi.ventes.dto.request.ConsommationProductionRequest;
import bi.cefore.rusi.ventes.dto.response.ConsommationProductionResponse;
import bi.cefore.rusi.ventes.service.ConsommationProductionService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de consommations production : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/ventes/consommations-production")
@Tag(name = "Ventes & recettes — Consommations production")
public class ConsommationProductionController extends AbstractCrudController<ConsommationProductionRequest, ConsommationProductionResponse> {

    public ConsommationProductionController(ConsommationProductionService service) {
        super(service, "CONSOMMATIONS_PRODUCTION");
    }
}
