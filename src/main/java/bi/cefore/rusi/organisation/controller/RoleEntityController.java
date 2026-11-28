// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.controller;

import bi.cefore.rusi.organisation.dto.request.RoleEntityRequest;
import bi.cefore.rusi.organisation.dto.response.RoleEntityResponse;
import bi.cefore.rusi.organisation.service.RoleEntityService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de roles : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/organisation/roles")
@Tag(name = "Organisation & sécurité — Roles")
public class RoleEntityController extends AbstractCrudController<RoleEntityRequest, RoleEntityResponse> {

    public RoleEntityController(RoleEntityService service) {
        super(service, "ROLES");
    }
}
