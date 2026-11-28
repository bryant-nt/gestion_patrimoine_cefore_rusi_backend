// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.controller;

import bi.cefore.rusi.achats.dto.request.ReceptionLigneRequest;
import bi.cefore.rusi.achats.dto.response.ReceptionLigneResponse;
import bi.cefore.rusi.achats.service.ReceptionLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de réceptions lignes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/achats/receptions-lignes")
@Tag(name = "Achats & fournisseurs — Réceptions lignes")
public class ReceptionLigneController extends AbstractCrudController<ReceptionLigneRequest, ReceptionLigneResponse> {

    public ReceptionLigneController(ReceptionLigneService service) {
        super(service, "RECEPTIONS_LIGNES");
    }
}
