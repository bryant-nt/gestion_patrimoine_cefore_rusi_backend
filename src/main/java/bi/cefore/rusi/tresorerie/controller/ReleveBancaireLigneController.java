// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.controller;

import bi.cefore.rusi.tresorerie.dto.request.ReleveBancaireLigneRequest;
import bi.cefore.rusi.tresorerie.dto.response.ReleveBancaireLigneResponse;
import bi.cefore.rusi.tresorerie.service.ReleveBancaireLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de relevés bancaires lignes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/tresorerie/releves-bancaires-lignes")
@Tag(name = "Trésorerie — Relevés bancaires lignes")
public class ReleveBancaireLigneController extends AbstractCrudController<ReleveBancaireLigneRequest, ReleveBancaireLigneResponse> {

    public ReleveBancaireLigneController(ReleveBancaireLigneService service) {
        super(service, "RELEVES_BANCAIRES_LIGNES");
    }
}
