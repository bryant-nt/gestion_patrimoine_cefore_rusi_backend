// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.dto.request.IndemnitePersonnelRequest;
import bi.cefore.rusi.paie.dto.response.IndemnitePersonnelResponse;
import bi.cefore.rusi.paie.service.IndemnitePersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de indemnites personnel : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/paie/indemnites-personnel")
@Tag(name = "Paie — Indemnites personnel")
public class IndemnitePersonnelController extends AbstractCrudController<IndemnitePersonnelRequest, IndemnitePersonnelResponse> {

    public IndemnitePersonnelController(IndemnitePersonnelService service) {
        super(service, "INDEMNITES_PERSONNEL");
    }
}
