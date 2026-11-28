// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.controller;

import bi.cefore.rusi.previsions.dto.request.EmpruntEcheanceRequest;
import bi.cefore.rusi.previsions.dto.response.EmpruntEcheanceResponse;
import bi.cefore.rusi.previsions.service.EmpruntEcheanceService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de emprunts échéances : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/previsions/emprunts-echeances")
@Tag(name = "Prévisions d'investissement — Emprunts échéances")
public class EmpruntEcheanceController extends AbstractCrudController<EmpruntEcheanceRequest, EmpruntEcheanceResponse> {

    public EmpruntEcheanceController(EmpruntEcheanceService service) {
        super(service, "EMPRUNTS_ECHEANCES");
    }
}
