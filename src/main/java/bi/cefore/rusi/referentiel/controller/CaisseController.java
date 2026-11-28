// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.controller;

import bi.cefore.rusi.referentiel.dto.request.CaisseRequest;
import bi.cefore.rusi.referentiel.dto.response.CaisseResponse;
import bi.cefore.rusi.referentiel.service.CaisseService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de caisses : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/referentiel/caisses")
@Tag(name = "Référentiels — Caisses")
public class CaisseController extends AbstractCrudController<CaisseRequest, CaisseResponse> {

    public CaisseController(CaisseService service) {
        super(service, "CAISSES");
    }
}
