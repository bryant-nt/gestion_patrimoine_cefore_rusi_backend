// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.controller;

import bi.cefore.rusi.tresorerie.dto.request.ReleveBancaireRequest;
import bi.cefore.rusi.tresorerie.dto.response.ReleveBancaireResponse;
import bi.cefore.rusi.tresorerie.service.ReleveBancaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de relevés bancaires : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/tresorerie/releves-bancaires")
@Tag(name = "Trésorerie — Relevés bancaires")
public class ReleveBancaireController extends AbstractCrudController<ReleveBancaireRequest, ReleveBancaireResponse> {

    public ReleveBancaireController(ReleveBancaireService service) {
        super(service, "RELEVES_BANCAIRES");
    }
}
