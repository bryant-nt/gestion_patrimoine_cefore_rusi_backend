// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.controller;

import bi.cefore.rusi.signature.dto.request.HorodatageSignatureRequest;
import bi.cefore.rusi.signature.dto.response.HorodatageSignatureResponse;
import bi.cefore.rusi.signature.service.HorodatageSignatureService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de horodatages signature : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/signature/horodatages-signature")
@Tag(name = "Signatures — Horodatages signature")
public class HorodatageSignatureController extends AbstractCrudController<HorodatageSignatureRequest, HorodatageSignatureResponse> {

    public HorodatageSignatureController(HorodatageSignatureService service) {
        super(service, "HORODATAGES_SIGNATURE");
    }
}
