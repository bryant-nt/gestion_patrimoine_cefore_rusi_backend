// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.controller;

import bi.cefore.rusi.signature.dto.request.SignataireRequest;
import bi.cefore.rusi.signature.dto.response.SignataireResponse;
import bi.cefore.rusi.signature.service.SignataireService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de signataires : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/signature/signataires")
@Tag(name = "Signatures — Signataires")
public class SignataireController extends AbstractCrudController<SignataireRequest, SignataireResponse> {

    public SignataireController(SignataireService service) {
        super(service, "SIGNATAIRES");
    }
}
