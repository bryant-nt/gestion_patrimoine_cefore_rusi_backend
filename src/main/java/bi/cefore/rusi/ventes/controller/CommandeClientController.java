// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.controller;

import bi.cefore.rusi.ventes.dto.request.CommandeClientRequest;
import bi.cefore.rusi.ventes.dto.response.CommandeClientResponse;
import bi.cefore.rusi.ventes.service.CommandeClientService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de commandes clients : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/ventes/commandes-clients")
@Tag(name = "Ventes & recettes — Commandes clients")
public class CommandeClientController extends AbstractCrudController<CommandeClientRequest, CommandeClientResponse> {

    public CommandeClientController(CommandeClientService service) {
        super(service, "COMMANDES_CLIENTS");
    }
}
