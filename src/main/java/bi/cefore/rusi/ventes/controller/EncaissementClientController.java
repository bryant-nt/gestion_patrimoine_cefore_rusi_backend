// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.controller;

import bi.cefore.rusi.ventes.dto.request.EncaissementClientRequest;
import bi.cefore.rusi.ventes.dto.response.EncaissementClientResponse;
import bi.cefore.rusi.ventes.service.EncaissementClientService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de encaissements clients : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/ventes/encaissements-clients")
@Tag(name = "Ventes & recettes — Encaissements clients")
public class EncaissementClientController extends AbstractCrudController<EncaissementClientRequest, EncaissementClientResponse> {

    public EncaissementClientController(EncaissementClientService service) {
        super(service, "ENCAISSEMENTS_CLIENTS");
    }
}
