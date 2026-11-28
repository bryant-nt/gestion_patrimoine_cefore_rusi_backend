// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.audit.controller;

import bi.cefore.rusi.audit.dto.request.HistoriqueAuditRequest;
import bi.cefore.rusi.audit.dto.response.HistoriqueAuditResponse;
import bi.cefore.rusi.audit.service.HistoriqueAuditService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de historique audit : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/audit/historique-audit")
@Tag(name = "Audit & corbeille — Historique audit")
public class HistoriqueAuditController extends AbstractCrudController<HistoriqueAuditRequest, HistoriqueAuditResponse> {

    public HistoriqueAuditController(HistoriqueAuditService service) {
        super(service, "HISTORIQUE_AUDIT");
    }
}
