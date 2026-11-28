// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.dto.request.RetenuePaieRequest;
import bi.cefore.rusi.paie.dto.response.RetenuePaieResponse;
import bi.cefore.rusi.paie.service.RetenuePaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de retenues paie : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/paie/retenues-paie")
@Tag(name = "Paie — Retenues paie")
public class RetenuePaieController extends AbstractCrudController<RetenuePaieRequest, RetenuePaieResponse> {

    public RetenuePaieController(RetenuePaieService service) {
        super(service, "RETENUES_PAIE");
    }
}
