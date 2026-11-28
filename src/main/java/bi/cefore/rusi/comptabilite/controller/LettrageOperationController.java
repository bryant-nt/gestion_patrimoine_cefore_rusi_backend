package bi.cefore.rusi.comptabilite.controller;

import bi.cefore.rusi.comptabilite.dto.request.LettrerRequest;
import bi.cefore.rusi.comptabilite.service.LettrageOperationService;
import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.context.RequestContext;
import bi.cefore.rusi.shared.response.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Map;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Lettrage manuel, automatique et délettrage des comptes de tiers.
 */
@RestController
@RequestMapping("/api/v1/comptabilite/lettrage")
@Tag(name = "Comptabilité générale — Lettrage")
public class LettrageOperationController {

    private final LettrageOperationService service;
    private final PermissionChecker perm;
    private final RequestContext ctx;

    public LettrageOperationController(LettrageOperationService service, PermissionChecker perm, RequestContext ctx) {
        this.service = service;
        this.perm = perm;
        this.ctx = ctx;
    }

    @PostMapping("/lettrer")
    public ApiResponse<Map<String, Object>> lettrer(@RequestBody LettrerRequest req) {
        perm.exiger("LETTRAGES", "LETTRER");
        Map<String, Object> r = service.lettrer(req.ligneIds());
        return ApiResponse.ok(r, "Lettrage " + r.get("code") + " effectué");
    }

    @PostMapping("/{id}/delettrer")
    public ApiResponse<Void> delettrer(@PathVariable Long id) {
        perm.exiger("LETTRAGES", "DELETTRER");
        service.delettrer(id);
        return ApiResponse.ok(null, "Délettrage effectué");
    }

    @PostMapping("/lignes/{ligneId}/delettrer")
    public ApiResponse<Void> delettrerLigne(@PathVariable Long ligneId) {
        perm.exiger("LETTRAGES", "DELETTRER");
        service.delettrerLigne(ligneId);
        return ApiResponse.ok(null, "Délettrage effectué");
    }

    @PostMapping("/automatique")
    public ApiResponse<Map<String, Object>> automatique(@RequestParam Long compteId, @RequestParam(required = false) Long tiersId) {
        perm.exiger("LETTRAGES", "LETTRER");
        return ApiResponse.ok(service.automatique(ctx.entiteId(), compteId, tiersId), "Lettrage automatique terminé");
    }
}
