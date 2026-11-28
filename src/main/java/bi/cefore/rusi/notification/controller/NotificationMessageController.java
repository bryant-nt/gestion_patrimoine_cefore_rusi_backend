// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.notification.controller;

import bi.cefore.rusi.notification.dto.request.NotificationMessageRequest;
import bi.cefore.rusi.notification.dto.response.NotificationMessageResponse;
import bi.cefore.rusi.notification.service.NotificationMessageService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de notifications : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/notification/notifications")
@Tag(name = "Alertes & notifications — Notifications")
public class NotificationMessageController extends AbstractCrudController<NotificationMessageRequest, NotificationMessageResponse> {

    public NotificationMessageController(NotificationMessageService service) {
        super(service, "NOTIFICATIONS");
    }
}
