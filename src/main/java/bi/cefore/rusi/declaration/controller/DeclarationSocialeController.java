// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.controller;

import bi.cefore.rusi.declaration.dto.request.DeclarationSocialeRequest;
import bi.cefore.rusi.declaration.dto.response.DeclarationSocialeResponse;
import bi.cefore.rusi.declaration.service.DeclarationSocialeService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de déclarations sociales : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/declaration/declarations-sociales")
@Tag(name = "Déclarations — Déclarations sociales")
public class DeclarationSocialeController extends AbstractCrudController<DeclarationSocialeRequest, DeclarationSocialeResponse> {

    public DeclarationSocialeController(DeclarationSocialeService service) {
        super(service, "DECLARATIONS_SOCIALES");
    }
}
