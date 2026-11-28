// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.controller;

import bi.cefore.rusi.comptabilite.dto.request.ModeleEcritureRequest;
import bi.cefore.rusi.comptabilite.dto.response.ModeleEcritureResponse;
import bi.cefore.rusi.comptabilite.service.ModeleEcritureService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de modèles écritures : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/comptabilite/modeles-ecritures")
@Tag(name = "Comptabilité générale — Modèles écritures")
public class ModeleEcritureController extends AbstractCrudController<ModeleEcritureRequest, ModeleEcritureResponse> {

    public ModeleEcritureController(ModeleEcritureService service) {
        super(service, "MODELES_ECRITURES");
    }
}
