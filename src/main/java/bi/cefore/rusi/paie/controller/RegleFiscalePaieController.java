// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.dto.request.RegleFiscalePaieRequest;
import bi.cefore.rusi.paie.dto.response.RegleFiscalePaieResponse;
import bi.cefore.rusi.paie.service.RegleFiscalePaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de règles fiscales paie : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/paie/regles-fiscales-paie")
@Tag(name = "Paie — Règles fiscales paie")
public class RegleFiscalePaieController extends AbstractCrudController<RegleFiscalePaieRequest, RegleFiscalePaieResponse> {

    public RegleFiscalePaieController(RegleFiscalePaieService service) {
        super(service, "REGLES_FISCALES_PAIE");
    }
}
