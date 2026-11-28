// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.controller;

import bi.cefore.rusi.organisation.dto.request.SessionUtilisateurRequest;
import bi.cefore.rusi.organisation.dto.response.SessionUtilisateurResponse;
import bi.cefore.rusi.organisation.service.SessionUtilisateurService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de sessions utilisateurs : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/organisation/sessions-utilisateurs")
@Tag(name = "Organisation & sécurité — Sessions utilisateurs")
public class SessionUtilisateurController extends AbstractCrudController<SessionUtilisateurRequest, SessionUtilisateurResponse> {

    public SessionUtilisateurController(SessionUtilisateurService service) {
        super(service, "SESSIONS_UTILISATEURS");
    }
}
