// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.controller;

import bi.cefore.rusi.organisation.dto.request.UtilisateurRequest;
import bi.cefore.rusi.organisation.dto.response.UtilisateurResponse;
import bi.cefore.rusi.organisation.service.UtilisateurService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de utilisateurs : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/organisation/utilisateurs")
@Tag(name = "Organisation & sécurité — Utilisateurs")
public class UtilisateurController extends AbstractCrudController<UtilisateurRequest, UtilisateurResponse> {

    public UtilisateurController(UtilisateurService service) {
        super(service, "UTILISATEURS");
    }
}
