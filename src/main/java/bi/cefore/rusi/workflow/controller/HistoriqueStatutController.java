// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.controller;

import bi.cefore.rusi.workflow.dto.request.HistoriqueStatutRequest;
import bi.cefore.rusi.workflow.dto.response.HistoriqueStatutResponse;
import bi.cefore.rusi.workflow.service.HistoriqueStatutService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de historique statuts : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/workflow/historique-statuts")
@Tag(name = "Workflows — Historique statuts")
public class HistoriqueStatutController extends AbstractCrudController<HistoriqueStatutRequest, HistoriqueStatutResponse> {

    public HistoriqueStatutController(HistoriqueStatutService service) {
        super(service, "HISTORIQUE_STATUTS");
    }
}
