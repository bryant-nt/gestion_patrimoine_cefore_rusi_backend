// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.controller;

import bi.cefore.rusi.exercice.dto.request.ExerciceComptableRequest;
import bi.cefore.rusi.exercice.dto.response.ExerciceComptableResponse;
import bi.cefore.rusi.exercice.service.ExerciceComptableService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de exercices comptables : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/exercice/exercices-comptables")
@Tag(name = "Exercices & périodes — Exercices comptables")
public class ExerciceComptableController extends AbstractCrudController<ExerciceComptableRequest, ExerciceComptableResponse> {

    public ExerciceComptableController(ExerciceComptableService service) {
        super(service, "EXERCICES_COMPTABLES");
    }
}
