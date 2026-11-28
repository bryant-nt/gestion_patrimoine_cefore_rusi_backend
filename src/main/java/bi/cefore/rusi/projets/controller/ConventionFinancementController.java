// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.controller;

import bi.cefore.rusi.projets.dto.request.ConventionFinancementRequest;
import bi.cefore.rusi.projets.dto.response.ConventionFinancementResponse;
import bi.cefore.rusi.projets.service.ConventionFinancementService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de conventions financement : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/projets/conventions-financement")
@Tag(name = "Projets & bailleurs — Conventions financement")
public class ConventionFinancementController extends AbstractCrudController<ConventionFinancementRequest, ConventionFinancementResponse> {

    public ConventionFinancementController(ConventionFinancementService service) {
        super(service, "CONVENTIONS_FINANCEMENT");
    }
}
