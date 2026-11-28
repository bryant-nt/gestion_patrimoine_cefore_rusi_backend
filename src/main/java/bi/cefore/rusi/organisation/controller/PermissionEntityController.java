// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.controller;

import bi.cefore.rusi.organisation.dto.request.PermissionEntityRequest;
import bi.cefore.rusi.organisation.dto.response.PermissionEntityResponse;
import bi.cefore.rusi.organisation.service.PermissionEntityService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de permissions : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/organisation/permissions")
@Tag(name = "Organisation & sécurité — Permissions")
public class PermissionEntityController extends AbstractCrudController<PermissionEntityRequest, PermissionEntityResponse> {

    public PermissionEntityController(PermissionEntityService service) {
        super(service, "PERMISSIONS");
    }
}
