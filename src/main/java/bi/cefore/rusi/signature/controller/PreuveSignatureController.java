// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.controller;

import bi.cefore.rusi.signature.dto.request.PreuveSignatureRequest;
import bi.cefore.rusi.signature.dto.response.PreuveSignatureResponse;
import bi.cefore.rusi.signature.service.PreuveSignatureService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de preuves signature : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/signature/preuves-signature")
@Tag(name = "Signatures — Preuves signature")
public class PreuveSignatureController extends AbstractCrudController<PreuveSignatureRequest, PreuveSignatureResponse> {

    public PreuveSignatureController(PreuveSignatureService service) {
        super(service, "PREUVES_SIGNATURE");
    }
}
