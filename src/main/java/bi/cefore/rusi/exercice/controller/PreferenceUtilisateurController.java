// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.controller;

import bi.cefore.rusi.exercice.dto.request.PreferenceUtilisateurRequest;
import bi.cefore.rusi.exercice.dto.response.PreferenceUtilisateurResponse;
import bi.cefore.rusi.exercice.service.PreferenceUtilisateurService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de préférences utilisateurs : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/exercice/preferences-utilisateurs")
@Tag(name = "Exercices & périodes — Préférences utilisateurs")
public class PreferenceUtilisateurController extends AbstractCrudController<PreferenceUtilisateurRequest, PreferenceUtilisateurResponse> {

    public PreferenceUtilisateurController(PreferenceUtilisateurService service) {
        super(service, "PREFERENCES_UTILISATEURS");
    }
}
