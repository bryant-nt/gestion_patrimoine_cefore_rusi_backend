// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.dto.request.AvantagePersonnelRequest;
import bi.cefore.rusi.paie.dto.response.AvantagePersonnelResponse;
import bi.cefore.rusi.paie.service.AvantagePersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de avantages personnel : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/paie/avantages-personnel")
@Tag(name = "Paie — Avantages personnel")
public class AvantagePersonnelController extends AbstractCrudController<AvantagePersonnelRequest, AvantagePersonnelResponse> {

    public AvantagePersonnelController(AvantagePersonnelService service) {
        super(service, "AVANTAGES_PERSONNEL");
    }
}
