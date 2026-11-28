// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.controller;

import bi.cefore.rusi.declaration.dto.request.DeclarationFiscaleLigneRequest;
import bi.cefore.rusi.declaration.dto.response.DeclarationFiscaleLigneResponse;
import bi.cefore.rusi.declaration.service.DeclarationFiscaleLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de déclarations fiscales lignes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/declaration/declarations-fiscales-lignes")
@Tag(name = "Déclarations — Déclarations fiscales lignes")
public class DeclarationFiscaleLigneController extends AbstractCrudController<DeclarationFiscaleLigneRequest, DeclarationFiscaleLigneResponse> {

    public DeclarationFiscaleLigneController(DeclarationFiscaleLigneService service) {
        super(service, "DECLARATIONS_FISCALES_LIGNES");
    }
}
