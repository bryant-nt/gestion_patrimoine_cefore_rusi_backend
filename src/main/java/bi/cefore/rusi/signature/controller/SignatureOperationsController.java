package bi.cefore.rusi.signature.controller;

import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.dto.MotifRequest;
import bi.cefore.rusi.shared.response.ApiResponse;
import bi.cefore.rusi.signature.service.SignatureOperationService;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Signature et vérification des documents.
 */
@RestController
@RequestMapping("/api/v1/signature/operations")
@Tag(name = "Signatures — Opérations")
public class SignatureOperationsController {

    private final SignatureOperationService service;
    private final PermissionChecker perm;

    public SignatureOperationsController(SignatureOperationService service, PermissionChecker perm) {
        this.service = service;
        this.perm = perm;
    }

    @PostMapping("/documents/{id}/signer")
    public ApiResponse<Map<String, Object>> signer(@PathVariable Long id, @RequestBody(required = false) MotifRequest req) {
        perm.exiger("SIGNATURES_ELECTRONIQUES", "SIGNER");
        return ApiResponse.ok(service.signer(id, req == null ? null : req.motif()), "Document signé");
    }

    @GetMapping("/signatures/{id}/verifier")
    public ApiResponse<Map<String, Object>> verifier(@PathVariable Long id) {
        perm.exiger("SIGNATURES_ELECTRONIQUES", "CONSULTER");
        return ApiResponse.ok(service.verifier(id));
    }
}
