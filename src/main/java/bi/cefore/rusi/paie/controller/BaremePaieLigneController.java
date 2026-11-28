// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.dto.request.BaremePaieLigneRequest;
import bi.cefore.rusi.paie.dto.response.BaremePaieLigneResponse;
import bi.cefore.rusi.paie.service.BaremePaieLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de barèmes paie lignes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/paie/baremes-paie-lignes")
@Tag(name = "Paie — Barèmes paie lignes")
public class BaremePaieLigneController extends AbstractCrudController<BaremePaieLigneRequest, BaremePaieLigneResponse> {

    public BaremePaieLigneController(BaremePaieLigneService service) {
        super(service, "BAREMES_PAIE_LIGNES");
    }
}
