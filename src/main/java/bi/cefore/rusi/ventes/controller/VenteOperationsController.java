package bi.cefore.rusi.ventes.controller;

import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.response.ApiResponse;
import bi.cefore.rusi.ventes.service.VenteOperationService;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Map;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Ventes et recettes : validation des factures clients et des encaissements.
 */
@RestController
@RequestMapping("/api/v1/ventes/operations")
@Tag(name = "Ventes & recettes — Opérations")
public class VenteOperationsController {

    private final VenteOperationService service;
    private final PermissionChecker perm;

    public VenteOperationsController(VenteOperationService service, PermissionChecker perm) {
        this.service = service;
        this.perm = perm;
    }

    @PostMapping("/factures/{id}/valider")
    public ApiResponse<Map<String, Object>> validerFacture(@PathVariable Long id) {
        perm.exiger("FACTURES_CLIENTS", "VALIDER");
        return ApiResponse.ok(service.validerFacture(id), "Facture validée et comptabilisée");
    }

    @PostMapping("/encaissements/{id}/valider")
    public ApiResponse<Map<String, Object>> validerEncaissement(@PathVariable Long id) {
        perm.exiger("ENCAISSEMENTS_CLIENTS", "VALIDER");
        return ApiResponse.ok(service.validerEncaissement(id), "Encaissement enregistré");
    }
}
