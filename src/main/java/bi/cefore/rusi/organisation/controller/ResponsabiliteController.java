// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.controller;

import bi.cefore.rusi.organisation.dto.request.ResponsabiliteRequest;
import bi.cefore.rusi.organisation.dto.response.ResponsabiliteResponse;
import bi.cefore.rusi.organisation.service.ResponsabiliteService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de responsabilités : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/organisation/responsabilites")
@Tag(name = "Organisation & sécurité — Responsabilités")
public class ResponsabiliteController extends AbstractCrudController<ResponsabiliteRequest, ResponsabiliteResponse> {

    public ResponsabiliteController(ResponsabiliteService service) {
        super(service, "RESPONSABILITES");
    }
}
