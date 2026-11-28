// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.controller;

import bi.cefore.rusi.organisation.dto.request.DelegationRequest;
import bi.cefore.rusi.organisation.dto.response.DelegationResponse;
import bi.cefore.rusi.organisation.service.DelegationService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de délégations : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/organisation/delegations")
@Tag(name = "Organisation & sécurité — Délégations")
public class DelegationController extends AbstractCrudController<DelegationRequest, DelegationResponse> {

    public DelegationController(DelegationService service) {
        super(service, "DELEGATIONS");
    }
}
