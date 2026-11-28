// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.dto.request.PeriodeApplicationPaieRequest;
import bi.cefore.rusi.paie.dto.response.PeriodeApplicationPaieResponse;
import bi.cefore.rusi.paie.service.PeriodeApplicationPaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de périodes application paie : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/paie/periodes-application-paie")
@Tag(name = "Paie — Périodes application paie")
public class PeriodeApplicationPaieController extends AbstractCrudController<PeriodeApplicationPaieRequest, PeriodeApplicationPaieResponse> {

    public PeriodeApplicationPaieController(PeriodeApplicationPaieService service) {
        super(service, "PERIODES_APPLICATION_PAIE");
    }
}
