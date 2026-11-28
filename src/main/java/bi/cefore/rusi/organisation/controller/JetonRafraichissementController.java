// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.controller;

import bi.cefore.rusi.organisation.dto.request.JetonRafraichissementRequest;
import bi.cefore.rusi.organisation.dto.response.JetonRafraichissementResponse;
import bi.cefore.rusi.organisation.service.JetonRafraichissementService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de jetons rafraîchissement : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/organisation/jetons-rafraichissement")
@Tag(name = "Organisation & sécurité — Jetons rafraîchissement")
public class JetonRafraichissementController extends AbstractCrudController<JetonRafraichissementRequest, JetonRafraichissementResponse> {

    public JetonRafraichissementController(JetonRafraichissementService service) {
        super(service, "JETONS_RAFRAICHISSEMENT");
    }
}
