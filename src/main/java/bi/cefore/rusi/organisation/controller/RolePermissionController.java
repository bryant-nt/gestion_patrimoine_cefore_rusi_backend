// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.controller;

import bi.cefore.rusi.organisation.dto.request.RolePermissionRequest;
import bi.cefore.rusi.organisation.dto.response.RolePermissionResponse;
import bi.cefore.rusi.organisation.service.RolePermissionService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de role permissions : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/organisation/role-permissions")
@Tag(name = "Organisation & sécurité — Role permissions")
public class RolePermissionController extends AbstractCrudController<RolePermissionRequest, RolePermissionResponse> {

    public RolePermissionController(RolePermissionService service) {
        super(service, "ROLE_PERMISSIONS");
    }
}
