// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.controller;

import bi.cefore.rusi.organisation.dto.request.PosteRequest;
import bi.cefore.rusi.organisation.dto.response.PosteResponse;
import bi.cefore.rusi.organisation.service.PosteService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de postes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/organisation/postes")
@Tag(name = "Organisation & sécurité — Postes")
public class PosteController extends AbstractCrudController<PosteRequest, PosteResponse> {

    public PosteController(PosteService service) {
        super(service, "POSTES");
    }
}
