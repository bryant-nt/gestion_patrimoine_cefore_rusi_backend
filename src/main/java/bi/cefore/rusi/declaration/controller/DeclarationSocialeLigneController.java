// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.controller;

import bi.cefore.rusi.declaration.dto.request.DeclarationSocialeLigneRequest;
import bi.cefore.rusi.declaration.dto.response.DeclarationSocialeLigneResponse;
import bi.cefore.rusi.declaration.service.DeclarationSocialeLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de déclarations sociales lignes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/declaration/declarations-sociales-lignes")
@Tag(name = "Déclarations — Déclarations sociales lignes")
public class DeclarationSocialeLigneController extends AbstractCrudController<DeclarationSocialeLigneRequest, DeclarationSocialeLigneResponse> {

    public DeclarationSocialeLigneController(DeclarationSocialeLigneService service) {
        super(service, "DECLARATIONS_SOCIALES_LIGNES");
    }
}
