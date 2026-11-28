package bi.cefore.rusi.previsions.controller;

import bi.cefore.rusi.previsions.service.PrevisionFinanciereService;
import bi.cefore.rusi.security.authorization.PermissionChecker;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Opérations de prévision financière.
 */
@RestController
@RequestMapping("/api/v1/previsions/operations")
@Tag(name = "Prévisions financières — Opérations")
public class PrevisionOperationsController {

    private final PrevisionFinanciereService service;
    private final PermissionChecker perm;

    public PrevisionOperationsController(PrevisionFinanciereService service, PermissionChecker perm) {
        this.service = service;
        this.perm = perm;
    }

    @PostMapping("/echeanciers/simuler")
    public ApiResponse<List<Map<String, Object>>> simuler(@RequestBody PrevisionFinanciereService.EcheancierRequest req) {
        perm.exiger("EMPRUNTS_ECHEANCES", "CONSULTER");
        return ApiResponse.ok(service.simuler(req));
    }

    @PostMapping("/echeanciers")
    public ApiResponse<Integer> generer(@RequestBody PrevisionFinanciereService.EcheancierRequest req) {
        perm.exiger("EMPRUNTS_ECHEANCES", "CREER");
        return ApiResponse.ok(service.genererEcheancier(req), "Échéancier généré");
    }

    @PostMapping("/echeances/{id}/payer")
    public ApiResponse<Map<String, Object>> payer(@PathVariable Long id, @RequestBody PrevisionFinanciereService.PaiementEcheanceRequest req) {
        perm.exiger("EMPRUNTS_ECHEANCES", "MODIFIER");
        return ApiResponse.ok(service.payerEcheance(id, req), "Échéance payée et comptabilisée");
    }

    @PostMapping("/projets/{id}/recalculer")
    public ApiResponse<Void> recalculer(@PathVariable Long id) {
        perm.exiger("PROJETS_PREVISIONS", "MODIFIER");
        service.recalculer(id);
        return ApiResponse.ok(null, "Totaux recalculés");
    }

    @GetMapping("/projets/{id}/synthese")
    public ApiResponse<Map<String, Object>> synthese(@PathVariable Long id, @RequestParam(required = false) BigDecimal taux) {
        perm.exiger("PROJETS_PREVISIONS", "CONSULTER");
        return ApiResponse.ok(service.synthese(id, taux));
    }
}
