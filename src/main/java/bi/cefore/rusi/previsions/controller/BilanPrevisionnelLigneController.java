// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.controller;

import bi.cefore.rusi.previsions.dto.request.BilanPrevisionnelLigneRequest;
import bi.cefore.rusi.previsions.dto.response.BilanPrevisionnelLigneResponse;
import bi.cefore.rusi.previsions.service.BilanPrevisionnelLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de bilans prévisionnels lignes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/previsions/bilans-previsionnels-lignes")
@Tag(name = "Prévisions d'investissement — Bilans prévisionnels lignes")
public class BilanPrevisionnelLigneController extends AbstractCrudController<BilanPrevisionnelLigneRequest, BilanPrevisionnelLigneResponse> {

    public BilanPrevisionnelLigneController(BilanPrevisionnelLigneService service) {
        super(service, "BILANS_PREVISIONNELS_LIGNES");
    }
}
