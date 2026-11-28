// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.controller;

import bi.cefore.rusi.projets.dto.request.ActiviteProjetRequest;
import bi.cefore.rusi.projets.dto.response.ActiviteProjetResponse;
import bi.cefore.rusi.projets.service.ActiviteProjetService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de activités projet : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/projets/activites-projet")
@Tag(name = "Projets & bailleurs — Activités projet")
public class ActiviteProjetController extends AbstractCrudController<ActiviteProjetRequest, ActiviteProjetResponse> {

    public ActiviteProjetController(ActiviteProjetService service) {
        super(service, "ACTIVITES_PROJET");
    }
}
