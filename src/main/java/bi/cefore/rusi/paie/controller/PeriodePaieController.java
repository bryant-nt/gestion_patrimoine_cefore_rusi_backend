// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.dto.request.PeriodePaieRequest;
import bi.cefore.rusi.paie.dto.response.PeriodePaieResponse;
import bi.cefore.rusi.paie.service.PeriodePaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de périodes paie : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/paie/periodes-paie")
@Tag(name = "Paie — Périodes paie")
public class PeriodePaieController extends AbstractCrudController<PeriodePaieRequest, PeriodePaieResponse> {

    public PeriodePaieController(PeriodePaieService service) {
        super(service, "PERIODES_PAIE");
    }
}
