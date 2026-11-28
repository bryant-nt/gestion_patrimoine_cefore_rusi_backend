// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.controller;

import bi.cefore.rusi.achats.dto.request.CommandeAchatLigneRequest;
import bi.cefore.rusi.achats.dto.response.CommandeAchatLigneResponse;
import bi.cefore.rusi.achats.service.CommandeAchatLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de commandes achat lignes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/achats/commandes-achat-lignes")
@Tag(name = "Achats & fournisseurs — Commandes achat lignes")
public class CommandeAchatLigneController extends AbstractCrudController<CommandeAchatLigneRequest, CommandeAchatLigneResponse> {

    public CommandeAchatLigneController(CommandeAchatLigneService service) {
        super(service, "COMMANDES_ACHAT_LIGNES");
    }
}
