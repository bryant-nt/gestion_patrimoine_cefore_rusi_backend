// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.controller;

import bi.cefore.rusi.signature.dto.request.SignatureElectroniqueRequest;
import bi.cefore.rusi.signature.dto.response.SignatureElectroniqueResponse;
import bi.cefore.rusi.signature.service.SignatureElectroniqueService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de signatures électroniques : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/signature/signatures-electroniques")
@Tag(name = "Signatures — Signatures électroniques")
public class SignatureElectroniqueController extends AbstractCrudController<SignatureElectroniqueRequest, SignatureElectroniqueResponse> {

    public SignatureElectroniqueController(SignatureElectroniqueService service) {
        super(service, "SIGNATURES_ELECTRONIQUES");
    }
}
