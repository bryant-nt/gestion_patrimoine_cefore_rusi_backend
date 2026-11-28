// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.controller;

import bi.cefore.rusi.comptabilite.dto.request.OperationExtourneRequest;
import bi.cefore.rusi.comptabilite.dto.response.OperationExtourneResponse;
import bi.cefore.rusi.comptabilite.service.OperationExtourneService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de opérations extourne : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/comptabilite/operations-extourne")
@Tag(name = "Comptabilité générale — Opérations extourne")
public class OperationExtourneController extends AbstractCrudController<OperationExtourneRequest, OperationExtourneResponse> {

    public OperationExtourneController(OperationExtourneService service) {
        super(service, "OPERATIONS_EXTOURNE");
    }
}
