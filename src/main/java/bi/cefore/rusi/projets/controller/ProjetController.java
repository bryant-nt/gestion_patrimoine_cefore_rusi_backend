// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.controller;

import bi.cefore.rusi.projets.dto.request.ProjetRequest;
import bi.cefore.rusi.projets.dto.response.ProjetResponse;
import bi.cefore.rusi.projets.service.ProjetService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de projets : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/projets/projets")
@Tag(name = "Projets & bailleurs — Projets")
public class ProjetController extends AbstractCrudController<ProjetRequest, ProjetResponse> {

    public ProjetController(ProjetService service) {
        super(service, "PROJETS");
    }
}
