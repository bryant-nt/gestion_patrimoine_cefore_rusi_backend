// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.analytique.controller;

import bi.cefore.rusi.analytique.dto.request.RepartitionCoutLigneRequest;
import bi.cefore.rusi.analytique.dto.response.RepartitionCoutLigneResponse;
import bi.cefore.rusi.analytique.service.RepartitionCoutLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de répartitions coûts lignes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/analytique/repartitions-couts-lignes")
@Tag(name = "Analytique — Répartitions coûts lignes")
public class RepartitionCoutLigneController extends AbstractCrudController<RepartitionCoutLigneRequest, RepartitionCoutLigneResponse> {

    public RepartitionCoutLigneController(RepartitionCoutLigneService service) {
        super(service, "REPARTITIONS_COUTS_LIGNES");
    }
}
