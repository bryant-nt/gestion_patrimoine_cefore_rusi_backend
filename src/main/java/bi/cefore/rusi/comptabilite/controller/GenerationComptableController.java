// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.controller;

import bi.cefore.rusi.comptabilite.dto.request.GenerationComptableRequest;
import bi.cefore.rusi.comptabilite.dto.response.GenerationComptableResponse;
import bi.cefore.rusi.comptabilite.service.GenerationComptableService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de générations comptables : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/comptabilite/generations-comptables")
@Tag(name = "Comptabilité générale — Générations comptables")
public class GenerationComptableController extends AbstractCrudController<GenerationComptableRequest, GenerationComptableResponse> {

    public GenerationComptableController(GenerationComptableService service) {
        super(service, "GENERATIONS_COMPTABLES");
    }
}
