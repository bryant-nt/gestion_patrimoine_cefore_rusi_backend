// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.controller;

import bi.cefore.rusi.comptabilite.dto.request.CompteComptableRequest;
import bi.cefore.rusi.comptabilite.dto.response.CompteComptableResponse;
import bi.cefore.rusi.comptabilite.service.CompteComptableService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de comptes comptables : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/comptabilite/comptes-comptables")
@Tag(name = "Comptabilité générale — Comptes comptables")
public class CompteComptableController extends AbstractCrudController<CompteComptableRequest, CompteComptableResponse> {

    public CompteComptableController(CompteComptableService service) {
        super(service, "COMPTES_COMPTABLES");
    }
}
