// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.controller;

import bi.cefore.rusi.ventes.dto.request.RecetteRequest;
import bi.cefore.rusi.ventes.dto.response.RecetteResponse;
import bi.cefore.rusi.ventes.service.RecetteService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de recettes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/ventes/recettes")
@Tag(name = "Ventes & recettes — Recettes")
public class RecetteController extends AbstractCrudController<RecetteRequest, RecetteResponse> {

    public RecetteController(RecetteService service) {
        super(service, "RECETTES");
    }
}
