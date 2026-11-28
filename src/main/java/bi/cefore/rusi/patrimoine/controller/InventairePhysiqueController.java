// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.controller;

import bi.cefore.rusi.patrimoine.dto.request.InventairePhysiqueRequest;
import bi.cefore.rusi.patrimoine.dto.response.InventairePhysiqueResponse;
import bi.cefore.rusi.patrimoine.service.InventairePhysiqueService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de inventaires physiques : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/patrimoine/inventaires-physiques")
@Tag(name = "Immobilisations — Inventaires physiques")
public class InventairePhysiqueController extends AbstractCrudController<InventairePhysiqueRequest, InventairePhysiqueResponse> {

    public InventairePhysiqueController(InventairePhysiqueService service) {
        super(service, "INVENTAIRES_PHYSIQUES");
    }
}
