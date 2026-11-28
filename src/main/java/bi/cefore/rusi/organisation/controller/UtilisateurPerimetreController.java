// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.controller;

import bi.cefore.rusi.organisation.dto.request.UtilisateurPerimetreRequest;
import bi.cefore.rusi.organisation.dto.response.UtilisateurPerimetreResponse;
import bi.cefore.rusi.organisation.service.UtilisateurPerimetreService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de utilisateur périmètres : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/organisation/utilisateur-perimetres")
@Tag(name = "Organisation & sécurité — Utilisateur périmètres")
public class UtilisateurPerimetreController extends AbstractCrudController<UtilisateurPerimetreRequest, UtilisateurPerimetreResponse> {

    public UtilisateurPerimetreController(UtilisateurPerimetreService service) {
        super(service, "UTILISATEUR_PERIMETRES");
    }
}
