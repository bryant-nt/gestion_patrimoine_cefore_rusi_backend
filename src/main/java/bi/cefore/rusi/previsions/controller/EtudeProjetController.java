// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.controller;

import bi.cefore.rusi.previsions.dto.request.EtudeProjetRequest;
import bi.cefore.rusi.previsions.dto.response.EtudeProjetResponse;
import bi.cefore.rusi.previsions.service.EtudeProjetService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de études projets : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/previsions/etudes-projets")
@Tag(name = "Prévisions d'investissement — Études projets")
public class EtudeProjetController extends AbstractCrudController<EtudeProjetRequest, EtudeProjetResponse> {

    public EtudeProjetController(EtudeProjetService service) {
        super(service, "ETUDES_PROJETS");
    }
}
