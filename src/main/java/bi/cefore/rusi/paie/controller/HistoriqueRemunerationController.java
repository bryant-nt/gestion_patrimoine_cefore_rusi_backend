// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.controller;

import bi.cefore.rusi.paie.dto.request.HistoriqueRemunerationRequest;
import bi.cefore.rusi.paie.dto.response.HistoriqueRemunerationResponse;
import bi.cefore.rusi.paie.service.HistoriqueRemunerationService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de historique rémunérations : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/paie/historique-remunerations")
@Tag(name = "Paie — Historique rémunérations")
public class HistoriqueRemunerationController extends AbstractCrudController<HistoriqueRemunerationRequest, HistoriqueRemunerationResponse> {

    public HistoriqueRemunerationController(HistoriqueRemunerationService service) {
        super(service, "HISTORIQUE_REMUNERATIONS");
    }
}
