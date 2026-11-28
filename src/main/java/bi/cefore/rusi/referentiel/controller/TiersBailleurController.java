// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.controller;

import bi.cefore.rusi.referentiel.dto.request.TiersBailleurRequest;
import bi.cefore.rusi.referentiel.dto.response.TiersBailleurResponse;
import bi.cefore.rusi.referentiel.service.TiersBailleurService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de tiers bailleurs : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/referentiel/tiers-bailleurs")
@Tag(name = "Référentiels — Tiers bailleurs")
public class TiersBailleurController extends AbstractCrudController<TiersBailleurRequest, TiersBailleurResponse> {

    public TiersBailleurController(TiersBailleurService service) {
        super(service, "TIERS_BAILLEURS");
    }
}
