// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.controller;

import bi.cefore.rusi.achats.dto.request.DetteFournisseurRequest;
import bi.cefore.rusi.achats.dto.response.DetteFournisseurResponse;
import bi.cefore.rusi.achats.service.DetteFournisseurService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de dettes fournisseurs : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/achats/dettes-fournisseurs")
@Tag(name = "Achats & fournisseurs — Dettes fournisseurs")
public class DetteFournisseurController extends AbstractCrudController<DetteFournisseurRequest, DetteFournisseurResponse> {

    public DetteFournisseurController(DetteFournisseurService service) {
        super(service, "DETTES_FOURNISSEURS");
    }
}
