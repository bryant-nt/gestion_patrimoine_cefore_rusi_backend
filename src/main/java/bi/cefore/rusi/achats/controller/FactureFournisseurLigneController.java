// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.controller;

import bi.cefore.rusi.achats.dto.request.FactureFournisseurLigneRequest;
import bi.cefore.rusi.achats.dto.response.FactureFournisseurLigneResponse;
import bi.cefore.rusi.achats.service.FactureFournisseurLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de factures fournisseurs lignes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/achats/factures-fournisseurs-lignes")
@Tag(name = "Achats & fournisseurs — Factures fournisseurs lignes")
public class FactureFournisseurLigneController extends AbstractCrudController<FactureFournisseurLigneRequest, FactureFournisseurLigneResponse> {

    public FactureFournisseurLigneController(FactureFournisseurLigneService service) {
        super(service, "FACTURES_FOURNISSEURS_LIGNES");
    }
}
