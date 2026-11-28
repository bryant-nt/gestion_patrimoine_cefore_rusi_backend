// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.controller;

import bi.cefore.rusi.referentiel.dto.request.TiersBeneficiaireRequest;
import bi.cefore.rusi.referentiel.dto.response.TiersBeneficiaireResponse;
import bi.cefore.rusi.referentiel.service.TiersBeneficiaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de tiers bénéficiaires : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/referentiel/tiers-beneficiaires")
@Tag(name = "Référentiels — Tiers bénéficiaires")
public class TiersBeneficiaireController extends AbstractCrudController<TiersBeneficiaireRequest, TiersBeneficiaireResponse> {

    public TiersBeneficiaireController(TiersBeneficiaireService service) {
        super(service, "TIERS_BENEFICIAIRES");
    }
}
