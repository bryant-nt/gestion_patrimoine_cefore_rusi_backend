// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.controller;

import bi.cefore.rusi.tresorerie.dto.request.PaiementRequest;
import bi.cefore.rusi.tresorerie.dto.response.PaiementResponse;
import bi.cefore.rusi.tresorerie.service.PaiementService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de paiements : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/tresorerie/paiements")
@Tag(name = "Trésorerie — Paiements")
public class PaiementController extends AbstractCrudController<PaiementRequest, PaiementResponse> {

    public PaiementController(PaiementService service) {
        super(service, "PAIEMENTS");
    }
}
