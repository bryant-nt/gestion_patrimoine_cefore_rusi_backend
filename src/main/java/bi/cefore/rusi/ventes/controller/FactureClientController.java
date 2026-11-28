// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.controller;

import bi.cefore.rusi.ventes.dto.request.FactureClientRequest;
import bi.cefore.rusi.ventes.dto.response.FactureClientResponse;
import bi.cefore.rusi.ventes.service.FactureClientService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de factures clients : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/ventes/factures-clients")
@Tag(name = "Ventes & recettes — Factures clients")
public class FactureClientController extends AbstractCrudController<FactureClientRequest, FactureClientResponse> {

    public FactureClientController(FactureClientService service) {
        super(service, "FACTURES_CLIENTS");
    }
}
