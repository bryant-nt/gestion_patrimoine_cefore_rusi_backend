// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.controller;

import bi.cefore.rusi.tresorerie.dto.request.OperationBancaireRequest;
import bi.cefore.rusi.tresorerie.dto.response.OperationBancaireResponse;
import bi.cefore.rusi.tresorerie.service.OperationBancaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de opérations bancaires : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/tresorerie/operations-bancaires")
@Tag(name = "Trésorerie — Opérations bancaires")
public class OperationBancaireController extends AbstractCrudController<OperationBancaireRequest, OperationBancaireResponse> {

    public OperationBancaireController(OperationBancaireService service) {
        super(service, "OPERATIONS_BANCAIRES");
    }
}
