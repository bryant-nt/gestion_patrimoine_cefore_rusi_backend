// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.notification.controller;

import bi.cefore.rusi.notification.dto.request.PreferenceNotificationRequest;
import bi.cefore.rusi.notification.dto.response.PreferenceNotificationResponse;
import bi.cefore.rusi.notification.service.PreferenceNotificationService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de préférences notifications : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/notification/preferences-notifications")
@Tag(name = "Alertes & notifications — Préférences notifications")
public class PreferenceNotificationController extends AbstractCrudController<PreferenceNotificationRequest, PreferenceNotificationResponse> {

    public PreferenceNotificationController(PreferenceNotificationService service) {
        super(service, "PREFERENCES_NOTIFICATIONS");
    }
}
