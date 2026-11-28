// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.controller;

import bi.cefore.rusi.comptabilite.dto.request.LettrageLigneRequest;
import bi.cefore.rusi.comptabilite.dto.response.LettrageLigneResponse;
import bi.cefore.rusi.comptabilite.service.LettrageLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de lettrages lignes : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/comptabilite/lettrages-lignes")
@Tag(name = "Comptabilité générale — Lettrages lignes")
public class LettrageLigneController extends AbstractCrudController<LettrageLigneRequest, LettrageLigneResponse> {

    public LettrageLigneController(LettrageLigneService service) {
        super(service, "LETTRAGES_LIGNES");
    }
}
