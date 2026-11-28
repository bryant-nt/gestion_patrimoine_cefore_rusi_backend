// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.controller;

import bi.cefore.rusi.tresorerie.dto.request.FermetureCaisseRequest;
import bi.cefore.rusi.tresorerie.dto.response.FermetureCaisseResponse;
import bi.cefore.rusi.tresorerie.service.FermetureCaisseService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de fermetures caisses : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/tresorerie/fermetures-caisses")
@Tag(name = "Trésorerie — Fermetures caisses")
public class FermetureCaisseController extends AbstractCrudController<FermetureCaisseRequest, FermetureCaisseResponse> {

    public FermetureCaisseController(FermetureCaisseService service) {
        super(service, "FERMETURES_CAISSES");
    }
}
