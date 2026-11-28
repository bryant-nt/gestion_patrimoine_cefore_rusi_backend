// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.controller;

import bi.cefore.rusi.achats.dto.request.FactureFournisseurRequest;
import bi.cefore.rusi.achats.dto.response.FactureFournisseurResponse;
import bi.cefore.rusi.achats.service.FactureFournisseurService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de factures fournisseurs : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/achats/factures-fournisseurs")
@Tag(name = "Achats & fournisseurs — Factures fournisseurs")
public class FactureFournisseurController extends AbstractCrudController<FactureFournisseurRequest, FactureFournisseurResponse> {

    public FactureFournisseurController(FactureFournisseurService service) {
        super(service, "FACTURES_FOURNISSEURS");
    }
}
