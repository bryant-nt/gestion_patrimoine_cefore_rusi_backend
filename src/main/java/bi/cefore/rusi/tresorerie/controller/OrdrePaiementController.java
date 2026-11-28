// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.controller;

import bi.cefore.rusi.tresorerie.dto.request.OrdrePaiementRequest;
import bi.cefore.rusi.tresorerie.dto.response.OrdrePaiementResponse;
import bi.cefore.rusi.tresorerie.service.OrdrePaiementService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de ordres paiement : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/tresorerie/ordres-paiement")
@Tag(name = "Trésorerie — Ordres paiement")
public class OrdrePaiementController extends AbstractCrudController<OrdrePaiementRequest, OrdrePaiementResponse> {

    public OrdrePaiementController(OrdrePaiementService service) {
        super(service, "ORDRES_PAIEMENT");
    }
}
