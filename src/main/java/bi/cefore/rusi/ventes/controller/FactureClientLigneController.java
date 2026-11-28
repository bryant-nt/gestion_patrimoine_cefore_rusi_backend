// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.controller;

import bi.cefore.rusi.ventes.dto.request.FactureClientLigneRequest;
import bi.cefore.rusi.ventes.dto.response.FactureClientLigneResponse;
import bi.cefore.rusi.ventes.service.FactureClientLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de factures clients lignes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/ventes/factures-clients-lignes")
@Tag(name = "Ventes & recettes — Factures clients lignes")
public class FactureClientLigneController extends AbstractCrudController<FactureClientLigneRequest, FactureClientLigneResponse> {

    public FactureClientLigneController(FactureClientLigneService service) {
        super(service, "FACTURES_CLIENTS_LIGNES");
    }
}
