// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.controller;

import bi.cefore.rusi.tresorerie.dto.request.RapprochementBancaireRequest;
import bi.cefore.rusi.tresorerie.dto.response.RapprochementBancaireResponse;
import bi.cefore.rusi.tresorerie.service.RapprochementBancaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de rapprochements bancaires : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/tresorerie/rapprochements-bancaires")
@Tag(name = "Trésorerie — Rapprochements bancaires")
public class RapprochementBancaireController extends AbstractCrudController<RapprochementBancaireRequest, RapprochementBancaireResponse> {

    public RapprochementBancaireController(RapprochementBancaireService service) {
        super(service, "RAPPROCHEMENTS_BANCAIRES");
    }
}
