// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.controller;

import bi.cefore.rusi.referentiel.dto.request.BanqueRequest;
import bi.cefore.rusi.referentiel.dto.response.BanqueResponse;
import bi.cefore.rusi.referentiel.service.BanqueService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de banques : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/referentiel/banques")
@Tag(name = "Référentiels — Banques")
public class BanqueController extends AbstractCrudController<BanqueRequest, BanqueResponse> {

    public BanqueController(BanqueService service) {
        super(service, "BANQUES");
    }
}
