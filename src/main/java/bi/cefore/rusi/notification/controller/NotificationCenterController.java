package bi.cefore.rusi.notification.controller;

import bi.cefore.rusi.notification.service.AlerteScheduler;
import bi.cefore.rusi.notification.service.NotificationCenterService;
import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.response.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Notifications de l'utilisateur connecté et déclenchement manuel des alertes.
 */
@RestController
@RequestMapping("/api/v1/notification/centre")
@Tag(name = "Alertes & notifications — Centre")
public class NotificationCenterController {

    private final NotificationCenterService service;
    private final AlerteScheduler alertes;
    private final PermissionChecker perm;

    public NotificationCenterController(NotificationCenterService service, AlerteScheduler alertes, PermissionChecker perm) {
        this.service = service;
        this.alertes = alertes;
        this.perm = perm;
    }

    @GetMapping
    public ApiResponse<Map<String, Object>> mesNotifications(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int taille,
                                                             @RequestParam(defaultValue = "false") boolean nonLues) {
        return ApiResponse.ok(service.mesNotifications(page, Math.min(taille, 100), nonLues));
    }

    @GetMapping("/non-lues")
    public ApiResponse<Long> nonLues() {
        return ApiResponse.ok(service.nonLues());
    }

    @PostMapping("/{id}/lue")
    public ApiResponse<Void> lue(@PathVariable Long id) {
        service.marquerLue(id);
        return ApiResponse.ok(null);
    }

    @PostMapping("/tout-lire")
    public ApiResponse<Void> toutLire() {
        service.toutLire();
        return ApiResponse.ok(null, "Toutes les notifications sont marquées comme lues");
    }

    @PostMapping("/alertes/verifier")
    public ApiResponse<Void> verifier() {
        perm.exiger("REGLES_ALERTES", "MODIFIER");
        alertes.quotidien();
        alertes.horaire();
        return ApiResponse.ok(null, "Règles d'alerte vérifiées");
    }
}
