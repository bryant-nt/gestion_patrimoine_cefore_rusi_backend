// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.controller;

import bi.cefore.rusi.tresorerie.dto.request.RapprochementBancaireLigneRequest;
import bi.cefore.rusi.tresorerie.dto.response.RapprochementBancaireLigneResponse;
import bi.cefore.rusi.tresorerie.service.RapprochementBancaireLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de rapprochements bancaires lignes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/tresorerie/rapprochements-bancaires-lignes")
@Tag(name = "Trésorerie — Rapprochements bancaires lignes")
public class RapprochementBancaireLigneController extends AbstractCrudController<RapprochementBancaireLigneRequest, RapprochementBancaireLigneResponse> {

    public RapprochementBancaireLigneController(RapprochementBancaireLigneService service) {
        super(service, "RAPPROCHEMENTS_BANCAIRES_LIGNES");
    }
}
