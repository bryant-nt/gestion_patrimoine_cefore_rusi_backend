package bi.cefore.rusi.declaration.controller;

import bi.cefore.rusi.declaration.service.DeclarationOperationService;
import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.response.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.time.LocalDate;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Déclarations fiscales et sociales : génération, validation, transmission, calendrier.
 */
@RestController
@RequestMapping("/api/v1/declaration/operations")
@Tag(name = "Déclarations — Opérations")
public class DeclarationOperationsController {

    private final DeclarationOperationService service;
    private final PermissionChecker perm;

    public DeclarationOperationsController(DeclarationOperationService service, PermissionChecker perm) {
        this.service = service;
        this.perm = perm;
    }

    @PostMapping("/sociales/generer")
    public ApiResponse<Long> sociale(@RequestParam Long periodePaieId, @RequestParam(required = false) Long organismeId) {
        perm.exiger("DECLARATIONS_SOCIALES", "GENERER");
        return ApiResponse.ok(service.genererSociale(periodePaieId, organismeId), "Déclaration sociale préparée");
    }

    @PostMapping("/fiscales/generer")
    public ApiResponse<Long> fiscale(@RequestParam String type, @RequestParam(required = false) Long periodePaieId,
                                     @RequestParam(required = false) LocalDate debut, @RequestParam(required = false) LocalDate fin) {
        perm.exiger("DECLARATIONS_FISCALES", "GENERER");
        return ApiResponse.ok(service.genererFiscale(type, periodePaieId, debut, fin), "Déclaration fiscale préparée");
    }

    @PostMapping("/{type}/{id}/valider")
    public ApiResponse<Void> valider(@PathVariable String type, @PathVariable Long id) {
        String table = "sociales".equals(type) ? "declarations_sociales" : "declarations_fiscales";
        perm.exiger(table.toUpperCase(), "VALIDER");
        service.changerStatut(table, id, "VALIDEE", null);
        return ApiResponse.ok(null, "Déclaration validée");
    }

    @PostMapping("/{type}/{id}/transmettre")
    public ApiResponse<Void> transmettre(@PathVariable String type, @PathVariable Long id, @RequestParam(required = false) String reference) {
        String table = "sociales".equals(type) ? "declarations_sociales" : "declarations_fiscales";
        perm.exiger(table.toUpperCase(), "VALIDER");
        service.changerStatut(table, id, "TRANSMISE", reference);
        return ApiResponse.ok(null, "Déclaration transmise");
    }

    @GetMapping("/calendrier")
    public ApiResponse<Map<String, Object>> calendrier() {
        perm.exigerUne("DECLARATIONS_FISCALES_CONSULTER", "DECLARATIONS_SOCIALES_CONSULTER");
        return ApiResponse.ok(service.calendrier());
    }
}
