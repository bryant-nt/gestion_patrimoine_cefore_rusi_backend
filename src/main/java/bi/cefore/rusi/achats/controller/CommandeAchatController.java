// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.controller;

import bi.cefore.rusi.achats.dto.request.CommandeAchatRequest;
import bi.cefore.rusi.achats.dto.response.CommandeAchatResponse;
import bi.cefore.rusi.achats.service.CommandeAchatService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de commandes achat : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/achats/commandes-achat")
@Tag(name = "Achats & fournisseurs — Commandes achat")
public class CommandeAchatController extends AbstractCrudController<CommandeAchatRequest, CommandeAchatResponse> {

    public CommandeAchatController(CommandeAchatService service) {
        super(service, "COMMANDES_ACHAT");
    }
}
