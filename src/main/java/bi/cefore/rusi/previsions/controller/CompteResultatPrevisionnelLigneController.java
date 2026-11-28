// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.controller;

import bi.cefore.rusi.previsions.dto.request.CompteResultatPrevisionnelLigneRequest;
import bi.cefore.rusi.previsions.dto.response.CompteResultatPrevisionnelLigneResponse;
import bi.cefore.rusi.previsions.service.CompteResultatPrevisionnelLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de comptes résultat prévisionnels lignes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/previsions/comptes-resultat-previsionnels-lignes")
@Tag(name = "Prévisions d'investissement — Comptes résultat prévisionnels lignes")
public class CompteResultatPrevisionnelLigneController extends AbstractCrudController<CompteResultatPrevisionnelLigneRequest, CompteResultatPrevisionnelLigneResponse> {

    public CompteResultatPrevisionnelLigneController(CompteResultatPrevisionnelLigneService service) {
        super(service, "COMPTES_RESULTAT_PREVISIONNELS_LIGNES");
    }
}
