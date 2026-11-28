// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.controller;

import bi.cefore.rusi.rh.dto.request.HeureSupplementaireRequest;
import bi.cefore.rusi.rh.dto.response.HeureSupplementaireResponse;
import bi.cefore.rusi.rh.service.HeureSupplementaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de heures supplémentaires : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/rh/heures-supplementaires")
@Tag(name = "Ressources humaines — Heures supplémentaires")
public class HeureSupplementaireController extends AbstractCrudController<HeureSupplementaireRequest, HeureSupplementaireResponse> {

    public HeureSupplementaireController(HeureSupplementaireService service) {
        super(service, "HEURES_SUPPLEMENTAIRES");
    }
}
