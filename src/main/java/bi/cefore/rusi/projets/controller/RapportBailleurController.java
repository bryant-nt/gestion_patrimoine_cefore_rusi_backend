// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.controller;

import bi.cefore.rusi.projets.dto.request.RapportBailleurRequest;
import bi.cefore.rusi.projets.dto.response.RapportBailleurResponse;
import bi.cefore.rusi.projets.service.RapportBailleurService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de rapports bailleurs : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/projets/rapports-bailleurs")
@Tag(name = "Projets & bailleurs — Rapports bailleurs")
public class RapportBailleurController extends AbstractCrudController<RapportBailleurRequest, RapportBailleurResponse> {

    public RapportBailleurController(RapportBailleurService service) {
        super(service, "RAPPORTS_BAILLEURS");
    }
}
