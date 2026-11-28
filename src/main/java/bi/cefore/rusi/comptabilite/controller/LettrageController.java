// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.controller;

import bi.cefore.rusi.comptabilite.dto.request.LettrageRequest;
import bi.cefore.rusi.comptabilite.dto.response.LettrageResponse;
import bi.cefore.rusi.comptabilite.service.LettrageService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de lettrages : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/comptabilite/lettrages")
@Tag(name = "Comptabilité générale — Lettrages")
public class LettrageController extends AbstractCrudController<LettrageRequest, LettrageResponse> {

    public LettrageController(LettrageService service) {
        super(service, "LETTRAGES");
    }
}
