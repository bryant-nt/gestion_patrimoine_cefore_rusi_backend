// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.controller;

import bi.cefore.rusi.previsions.dto.request.BilanPrevisionnelRequest;
import bi.cefore.rusi.previsions.dto.response.BilanPrevisionnelResponse;
import bi.cefore.rusi.previsions.service.BilanPrevisionnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de bilans prévisionnels : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/previsions/bilans-previsionnels")
@Tag(name = "Prévisions d'investissement — Bilans prévisionnels")
public class BilanPrevisionnelController extends AbstractCrudController<BilanPrevisionnelRequest, BilanPrevisionnelResponse> {

    public BilanPrevisionnelController(BilanPrevisionnelService service) {
        super(service, "BILANS_PREVISIONNELS");
    }
}
