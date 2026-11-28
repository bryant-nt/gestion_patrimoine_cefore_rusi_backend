// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.controller;

import bi.cefore.rusi.rh.dto.request.EvaluationPersonnelRequest;
import bi.cefore.rusi.rh.dto.response.EvaluationPersonnelResponse;
import bi.cefore.rusi.rh.service.EvaluationPersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de évaluations personnel : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/rh/evaluations-personnel")
@Tag(name = "Ressources humaines — Évaluations personnel")
public class EvaluationPersonnelController extends AbstractCrudController<EvaluationPersonnelRequest, EvaluationPersonnelResponse> {

    public EvaluationPersonnelController(EvaluationPersonnelService service) {
        super(service, "EVALUATIONS_PERSONNEL");
    }
}
