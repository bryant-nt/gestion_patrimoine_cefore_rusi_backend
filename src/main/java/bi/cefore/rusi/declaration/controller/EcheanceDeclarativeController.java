// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.controller;

import bi.cefore.rusi.declaration.dto.request.EcheanceDeclarativeRequest;
import bi.cefore.rusi.declaration.dto.response.EcheanceDeclarativeResponse;
import bi.cefore.rusi.declaration.service.EcheanceDeclarativeService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de échéances déclaratives : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/declaration/echeances-declaratives")
@Tag(name = "Déclarations — Échéances déclaratives")
public class EcheanceDeclarativeController extends AbstractCrudController<EcheanceDeclarativeRequest, EcheanceDeclarativeResponse> {

    public EcheanceDeclarativeController(EcheanceDeclarativeService service) {
        super(service, "ECHEANCES_DECLARATIVES");
    }
}
