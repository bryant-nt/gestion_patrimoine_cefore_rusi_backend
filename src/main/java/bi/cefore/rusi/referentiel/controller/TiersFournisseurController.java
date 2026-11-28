// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.controller;

import bi.cefore.rusi.referentiel.dto.request.TiersFournisseurRequest;
import bi.cefore.rusi.referentiel.dto.response.TiersFournisseurResponse;
import bi.cefore.rusi.referentiel.service.TiersFournisseurService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de tiers fournisseurs : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/referentiel/tiers-fournisseurs")
@Tag(name = "Référentiels — Tiers fournisseurs")
public class TiersFournisseurController extends AbstractCrudController<TiersFournisseurRequest, TiersFournisseurResponse> {

    public TiersFournisseurController(TiersFournisseurService service) {
        super(service, "TIERS_FOURNISSEURS");
    }
}
