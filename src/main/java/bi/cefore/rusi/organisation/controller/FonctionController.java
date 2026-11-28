// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.controller;

import bi.cefore.rusi.organisation.dto.request.FonctionRequest;
import bi.cefore.rusi.organisation.dto.response.FonctionResponse;
import bi.cefore.rusi.organisation.service.FonctionService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de fonctions : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/organisation/fonctions")
@Tag(name = "Organisation & sécurité — Fonctions")
public class FonctionController extends AbstractCrudController<FonctionRequest, FonctionResponse> {

    public FonctionController(FonctionService service) {
        super(service, "FONCTIONS");
    }
}
