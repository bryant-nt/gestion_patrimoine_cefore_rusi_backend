package bi.cefore.rusi.patrimoine.controller;

import bi.cefore.rusi.patrimoine.service.ImmobilisationOperationService;
import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.response.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Immobilisations : mise en service, plans d'amortissement, dotations, cessions.
 */
@RestController
@RequestMapping("/api/v1/patrimoine/operations")
@Tag(name = "Immobilisations — Opérations")
public class ImmobilisationOperationsController {

    private final ImmobilisationOperationService service;
    private final PermissionChecker perm;

    public ImmobilisationOperationsController(ImmobilisationOperationService service, PermissionChecker perm) {
        this.service = service;
        this.perm = perm;
    }

    /** Cession d'une immobilisation. */
    public record CessionRequest(LocalDate date, BigDecimal prix, String motif, Long acquereurId) {
    }

    @PostMapping("/immobilisations/{id}/mettre-en-service")
    public ApiResponse<Map<String, Object>> mettreEnService(@PathVariable Long id, @RequestParam(required = false) LocalDate date) {
        perm.exiger("IMMOBILISATIONS", "MODIFIER");
        return ApiResponse.ok(service.mettreEnService(id, date), "Immobilisation mise en service, plan d'amortissement généré");
    }

    @PostMapping("/immobilisations/{id}/plan")
    public ApiResponse<Map<String, Object>> plan(@PathVariable Long id) {
        perm.exiger("IMMOBILISATIONS", "AMORTIR");
        return ApiResponse.ok(service.genererPlan(id), "Plan d'amortissement recalculé");
    }

    @PostMapping("/dotations/comptabiliser")
    public ApiResponse<Map<String, Object>> dotations(@RequestParam(required = false) LocalDate jusquAu) {
        perm.exiger("AMORTISSEMENTS", "COMPTABILISER");
        return ApiResponse.ok(service.comptabiliserDotations(jusquAu), "Dotations comptabilisées");
    }

    @PostMapping("/immobilisations/{id}/ceder")
    public ApiResponse<Map<String, Object>> ceder(@PathVariable Long id, @RequestBody CessionRequest req) {
        perm.exiger("SORTIES_IMMOBILISATIONS", "CREER");
        return ApiResponse.ok(service.ceder(id, req.date(), req.prix(), req.motif(), req.acquereurId()), "Sortie de l'actif enregistrée");
    }
}
