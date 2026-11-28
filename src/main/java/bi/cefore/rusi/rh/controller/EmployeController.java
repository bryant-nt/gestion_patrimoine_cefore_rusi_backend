// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.controller;

import bi.cefore.rusi.rh.dto.request.EmployeRequest;
import bi.cefore.rusi.rh.dto.response.EmployeResponse;
import bi.cefore.rusi.rh.service.EmployeService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de employés : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/rh/employes")
@Tag(name = "Ressources humaines — Employés")
public class EmployeController extends AbstractCrudController<EmployeRequest, EmployeResponse> {

    public EmployeController(EmployeService service) {
        super(service, "EMPLOYES");
    }
}
