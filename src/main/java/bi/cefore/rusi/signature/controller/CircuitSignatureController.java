// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.controller;

import bi.cefore.rusi.signature.dto.request.CircuitSignatureRequest;
import bi.cefore.rusi.signature.dto.response.CircuitSignatureResponse;
import bi.cefore.rusi.signature.service.CircuitSignatureService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de circuits signature : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/signature/circuits-signature")
@Tag(name = "Signatures — Circuits signature")
public class CircuitSignatureController extends AbstractCrudController<CircuitSignatureRequest, CircuitSignatureResponse> {

    public CircuitSignatureController(CircuitSignatureService service) {
        super(service, "CIRCUITS_SIGNATURE");
    }
}
