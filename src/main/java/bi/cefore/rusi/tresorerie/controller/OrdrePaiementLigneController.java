// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.controller;

import bi.cefore.rusi.tresorerie.dto.request.OrdrePaiementLigneRequest;
import bi.cefore.rusi.tresorerie.dto.response.OrdrePaiementLigneResponse;
import bi.cefore.rusi.tresorerie.service.OrdrePaiementLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de ordres paiement lignes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/tresorerie/ordres-paiement-lignes")
@Tag(name = "Trésorerie — Ordres paiement lignes")
public class OrdrePaiementLigneController extends AbstractCrudController<OrdrePaiementLigneRequest, OrdrePaiementLigneResponse> {

    public OrdrePaiementLigneController(OrdrePaiementLigneService service) {
        super(service, "ORDRES_PAIEMENT_LIGNES");
    }
}
