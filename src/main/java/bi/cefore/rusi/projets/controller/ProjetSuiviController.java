package bi.cefore.rusi.projets.controller;

import bi.cefore.rusi.projets.service.ProjetSuiviService;
import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.context.RequestContext;
import bi.cefore.rusi.shared.response.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Suivi des projets financés.
 */
@RestController
@RequestMapping("/api/v1/projets/suivi")
@Tag(name = "Projets & financements — Suivi")
public class ProjetSuiviController {

    private final ProjetSuiviService service;
    private final PermissionChecker perm;
    private final RequestContext ctx;

    public ProjetSuiviController(ProjetSuiviService service, PermissionChecker perm, RequestContext ctx) {
        this.service = service;
        this.perm = perm;
        this.ctx = ctx;
    }

    /** Mise à jour d'activité. */
    public record ActiviteRequest(BigDecimal realisation, String statut) {
    }

    @GetMapping
    public ApiResponse<List<Map<String, Object>>> portefeuille() {
        perm.exiger("PROJETS", "CONSULTER");
        return ApiResponse.ok(service.portefeuille(ctx.entiteId()));
    }

    @GetMapping("/{id}")
    public ApiResponse<Map<String, Object>> tableauDeBord(@PathVariable Long id) {
        perm.exiger("PROJETS", "CONSULTER");
        return ApiResponse.ok(service.tableauDeBord(id));
    }

    @PostMapping("/tranches/{id}/recevoir")
    public ApiResponse<Map<String, Object>> recevoir(@PathVariable Long id, @RequestBody ProjetSuiviService.ReceptionTrancheRequest req) {
        perm.exiger("TRANCHES_FINANCEMENT", "MODIFIER");
        return ApiResponse.ok(service.recevoirTranche(id, req), "Tranche encaissée et comptabilisée");
    }

    @PostMapping("/activites/{id}")
    public ApiResponse<Void> activite(@PathVariable Long id, @RequestBody ActiviteRequest req) {
        perm.exiger("ACTIVITES_PROJET", "MODIFIER");
        service.majActivite(id, req.realisation(), req.statut());
        return ApiResponse.ok(null, "Activité mise à jour");
    }
}
