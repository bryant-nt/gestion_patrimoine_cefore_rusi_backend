// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.controller;

import bi.cefore.rusi.achats.dto.request.OffreFournisseurRequest;
import bi.cefore.rusi.achats.dto.response.OffreFournisseurResponse;
import bi.cefore.rusi.achats.service.OffreFournisseurService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de offres fournisseurs : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/achats/offres-fournisseurs")
@Tag(name = "Achats & fournisseurs — Offres fournisseurs")
public class OffreFournisseurController extends AbstractCrudController<OffreFournisseurRequest, OffreFournisseurResponse> {

    public OffreFournisseurController(OffreFournisseurService service) {
        super(service, "OFFRES_FOURNISSEURS");
    }
}
