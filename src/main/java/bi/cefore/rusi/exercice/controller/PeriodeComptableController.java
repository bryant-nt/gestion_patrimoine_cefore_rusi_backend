// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.controller;

import bi.cefore.rusi.exercice.dto.request.PeriodeComptableRequest;
import bi.cefore.rusi.exercice.dto.response.PeriodeComptableResponse;
import bi.cefore.rusi.exercice.service.PeriodeComptableService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de périodes comptables : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/exercice/periodes-comptables")
@Tag(name = "Exercices & périodes — Périodes comptables")
public class PeriodeComptableController extends AbstractCrudController<PeriodeComptableRequest, PeriodeComptableResponse> {

    public PeriodeComptableController(PeriodeComptableService service) {
        super(service, "PERIODES_COMPTABLES");
    }
}
