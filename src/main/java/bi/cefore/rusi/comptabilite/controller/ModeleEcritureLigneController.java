// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.controller;

import bi.cefore.rusi.comptabilite.dto.request.ModeleEcritureLigneRequest;
import bi.cefore.rusi.comptabilite.dto.response.ModeleEcritureLigneResponse;
import bi.cefore.rusi.comptabilite.service.ModeleEcritureLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de modèles écritures lignes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/comptabilite/modeles-ecritures-lignes")
@Tag(name = "Comptabilité générale — Modèles écritures lignes")
public class ModeleEcritureLigneController extends AbstractCrudController<ModeleEcritureLigneRequest, ModeleEcritureLigneResponse> {

    public ModeleEcritureLigneController(ModeleEcritureLigneService service) {
        super(service, "MODELES_ECRITURES_LIGNES");
    }
}
