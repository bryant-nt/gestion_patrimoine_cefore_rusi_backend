// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.notification.controller;

import bi.cefore.rusi.notification.dto.request.AlerteRequest;
import bi.cefore.rusi.notification.dto.response.AlerteResponse;
import bi.cefore.rusi.notification.service.AlerteService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de alertes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/notification/alertes")
@Tag(name = "Alertes & notifications — Alertes")
public class AlerteController extends AbstractCrudController<AlerteRequest, AlerteResponse> {

    public AlerteController(AlerteService service) {
        super(service, "ALERTES");
    }
}
