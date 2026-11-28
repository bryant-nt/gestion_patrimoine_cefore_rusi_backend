// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.controller;

import bi.cefore.rusi.referentiel.dto.request.ModePaiementRequest;
import bi.cefore.rusi.referentiel.dto.response.ModePaiementResponse;
import bi.cefore.rusi.referentiel.service.ModePaiementService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de modes paiement : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/referentiel/modes-paiement")
@Tag(name = "Référentiels — Modes paiement")
public class ModePaiementController extends AbstractCrudController<ModePaiementRequest, ModePaiementResponse> {

    public ModePaiementController(ModePaiementService service) {
        super(service, "MODES_PAIEMENT");
    }
}
