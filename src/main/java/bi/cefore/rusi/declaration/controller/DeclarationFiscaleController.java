// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.controller;

import bi.cefore.rusi.declaration.dto.request.DeclarationFiscaleRequest;
import bi.cefore.rusi.declaration.dto.response.DeclarationFiscaleResponse;
import bi.cefore.rusi.declaration.service.DeclarationFiscaleService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de déclarations fiscales : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/declaration/declarations-fiscales")
@Tag(name = "Déclarations — Déclarations fiscales")
public class DeclarationFiscaleController extends AbstractCrudController<DeclarationFiscaleRequest, DeclarationFiscaleResponse> {

    public DeclarationFiscaleController(DeclarationFiscaleService service) {
        super(service, "DECLARATIONS_FISCALES");
    }
}
