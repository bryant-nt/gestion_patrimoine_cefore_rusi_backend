// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.controller;

import bi.cefore.rusi.previsions.dto.request.RubriqueResultatRequest;
import bi.cefore.rusi.previsions.dto.response.RubriqueResultatResponse;
import bi.cefore.rusi.previsions.service.RubriqueResultatService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de rubriques résultat : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/previsions/rubriques-resultat")
@Tag(name = "Prévisions d'investissement — Rubriques résultat")
public class RubriqueResultatController extends AbstractCrudController<RubriqueResultatRequest, RubriqueResultatResponse> {

    public RubriqueResultatController(RubriqueResultatService service) {
        super(service, "RUBRIQUES_RESULTAT");
    }
}
