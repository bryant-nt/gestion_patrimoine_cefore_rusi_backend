package bi.cefore.rusi.reporting.controller;

import bi.cefore.rusi.reporting.service.DashboardService;
import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.response.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Tableau de bord global.
 */
@RestController
@RequestMapping("/api/v1/reporting")
@Tag(name = "Reporting — Tableaux de bord")
public class DashboardController {

    private final DashboardService service;
    private final PermissionChecker perm;

    public DashboardController(DashboardService service, PermissionChecker perm) {
        this.service = service;
        this.perm = perm;
    }

    @GetMapping("/tableau-de-bord")
    public ApiResponse<Map<String, Object>> tableauDeBord() {
        perm.exiger("DASHBOARD_CONSULTER");
        return ApiResponse.ok(service.tableauDeBord());
    }
}
