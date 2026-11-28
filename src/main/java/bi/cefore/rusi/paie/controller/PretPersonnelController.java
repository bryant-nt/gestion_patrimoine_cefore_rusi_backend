// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.dto.request.PretPersonnelRequest;
import bi.cefore.rusi.paie.dto.response.PretPersonnelResponse;
import bi.cefore.rusi.paie.service.PretPersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de prêts personnel : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/paie/prets-personnel")
@Tag(name = "Paie — Prêts personnel")
public class PretPersonnelController extends AbstractCrudController<PretPersonnelRequest, PretPersonnelResponse> {

    public PretPersonnelController(PretPersonnelService service) {
        super(service, "PRETS_PERSONNEL");
    }
}
