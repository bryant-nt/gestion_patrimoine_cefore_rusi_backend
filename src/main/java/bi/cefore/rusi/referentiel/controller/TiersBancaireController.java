// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.controller;

import bi.cefore.rusi.referentiel.dto.request.TiersBancaireRequest;
import bi.cefore.rusi.referentiel.dto.response.TiersBancaireResponse;
import bi.cefore.rusi.referentiel.service.TiersBancaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de tiers bancaires : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/referentiel/tiers-bancaires")
@Tag(name = "Référentiels — Tiers bancaires")
public class TiersBancaireController extends AbstractCrudController<TiersBancaireRequest, TiersBancaireResponse> {

    public TiersBancaireController(TiersBancaireService service) {
        super(service, "TIERS_BANCAIRES");
    }
}
