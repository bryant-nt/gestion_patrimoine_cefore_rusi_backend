// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.dto.request.AvanceSalaireRequest;
import bi.cefore.rusi.paie.dto.response.AvanceSalaireResponse;
import bi.cefore.rusi.paie.service.AvanceSalaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de avances salaire : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/paie/avances-salaire")
@Tag(name = "Paie — Avances salaire")
public class AvanceSalaireController extends AbstractCrudController<AvanceSalaireRequest, AvanceSalaireResponse> {

    public AvanceSalaireController(AvanceSalaireService service) {
        super(service, "AVANCES_SALAIRE");
    }
}
