// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.controller;

import bi.cefore.rusi.exercice.dto.request.ClotureComptableRequest;
import bi.cefore.rusi.exercice.dto.response.ClotureComptableResponse;
import bi.cefore.rusi.exercice.service.ClotureComptableService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de clôtures comptables : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/exercice/clotures-comptables")
@Tag(name = "Exercices & périodes — Clôtures comptables")
public class ClotureComptableController extends AbstractCrudController<ClotureComptableRequest, ClotureComptableResponse> {

    public ClotureComptableController(ClotureComptableService service) {
        super(service, "CLOTURES_COMPTABLES");
    }
}
