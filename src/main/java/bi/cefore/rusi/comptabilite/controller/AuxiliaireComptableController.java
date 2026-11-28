// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.controller;

import bi.cefore.rusi.comptabilite.dto.request.AuxiliaireComptableRequest;
import bi.cefore.rusi.comptabilite.dto.response.AuxiliaireComptableResponse;
import bi.cefore.rusi.comptabilite.service.AuxiliaireComptableService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de auxiliaires comptables : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/comptabilite/auxiliaires-comptables")
@Tag(name = "Comptabilité générale — Auxiliaires comptables")
public class AuxiliaireComptableController extends AbstractCrudController<AuxiliaireComptableRequest, AuxiliaireComptableResponse> {

    public AuxiliaireComptableController(AuxiliaireComptableService service) {
        super(service, "AUXILIAIRES_COMPTABLES");
    }
}
