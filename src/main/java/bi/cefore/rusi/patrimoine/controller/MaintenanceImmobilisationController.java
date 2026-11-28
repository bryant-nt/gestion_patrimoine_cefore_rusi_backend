// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.controller;

import bi.cefore.rusi.patrimoine.dto.request.MaintenanceImmobilisationRequest;
import bi.cefore.rusi.patrimoine.dto.response.MaintenanceImmobilisationResponse;
import bi.cefore.rusi.patrimoine.service.MaintenanceImmobilisationService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de maintenances immobilisations : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/patrimoine/maintenances-immobilisations")
@Tag(name = "Immobilisations — Maintenances immobilisations")
public class MaintenanceImmobilisationController extends AbstractCrudController<MaintenanceImmobilisationRequest, MaintenanceImmobilisationResponse> {

    public MaintenanceImmobilisationController(MaintenanceImmobilisationService service) {
        super(service, "MAINTENANCES_IMMOBILISATIONS");
    }
}
