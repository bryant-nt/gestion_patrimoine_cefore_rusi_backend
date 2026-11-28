// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.controller;

import bi.cefore.rusi.organisation.dto.request.GroupeUtilisateurRequest;
import bi.cefore.rusi.organisation.dto.response.GroupeUtilisateurResponse;
import bi.cefore.rusi.organisation.service.GroupeUtilisateurService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de groupes utilisateurs : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/organisation/groupes-utilisateurs")
@Tag(name = "Organisation & sécurité — Groupes utilisateurs")
public class GroupeUtilisateurController extends AbstractCrudController<GroupeUtilisateurRequest, GroupeUtilisateurResponse> {

    public GroupeUtilisateurController(GroupeUtilisateurService service) {
        super(service, "GROUPES_UTILISATEURS");
    }
}
