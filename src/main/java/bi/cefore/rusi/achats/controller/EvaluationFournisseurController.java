// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.controller;

import bi.cefore.rusi.achats.dto.request.EvaluationFournisseurRequest;
import bi.cefore.rusi.achats.dto.response.EvaluationFournisseurResponse;
import bi.cefore.rusi.achats.service.EvaluationFournisseurService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de évaluations fournisseurs : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/achats/evaluations-fournisseurs")
@Tag(name = "Achats & fournisseurs — Évaluations fournisseurs")
public class EvaluationFournisseurController extends AbstractCrudController<EvaluationFournisseurRequest, EvaluationFournisseurResponse> {

    public EvaluationFournisseurController(EvaluationFournisseurService service) {
        super(service, "EVALUATIONS_FOURNISSEURS");
    }
}
