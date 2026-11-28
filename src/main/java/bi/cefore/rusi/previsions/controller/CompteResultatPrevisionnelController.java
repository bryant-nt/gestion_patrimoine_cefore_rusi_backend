// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.controller;

import bi.cefore.rusi.previsions.dto.request.CompteResultatPrevisionnelRequest;
import bi.cefore.rusi.previsions.dto.response.CompteResultatPrevisionnelResponse;
import bi.cefore.rusi.previsions.service.CompteResultatPrevisionnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de comptes résultat prévisionnels : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/previsions/comptes-resultat-previsionnels")
@Tag(name = "Prévisions d'investissement — Comptes résultat prévisionnels")
public class CompteResultatPrevisionnelController extends AbstractCrudController<CompteResultatPrevisionnelRequest, CompteResultatPrevisionnelResponse> {

    public CompteResultatPrevisionnelController(CompteResultatPrevisionnelService service) {
        super(service, "COMPTES_RESULTAT_PREVISIONNELS");
    }
}
