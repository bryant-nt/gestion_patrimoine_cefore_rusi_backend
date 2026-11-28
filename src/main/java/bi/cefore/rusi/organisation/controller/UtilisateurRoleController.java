// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.controller;

import bi.cefore.rusi.organisation.dto.request.UtilisateurRoleRequest;
import bi.cefore.rusi.organisation.dto.response.UtilisateurRoleResponse;
import bi.cefore.rusi.organisation.service.UtilisateurRoleService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de utilisateur roles : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/organisation/utilisateur-roles")
@Tag(name = "Organisation & sécurité — Utilisateur roles")
public class UtilisateurRoleController extends AbstractCrudController<UtilisateurRoleRequest, UtilisateurRoleResponse> {

    public UtilisateurRoleController(UtilisateurRoleService service) {
        super(service, "UTILISATEUR_ROLES");
    }
}
