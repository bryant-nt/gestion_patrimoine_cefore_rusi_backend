package bi.cefore.rusi.organisation.controller;

import bi.cefore.rusi.organisation.dto.request.DelegationRequest;
import bi.cefore.rusi.organisation.dto.response.DelegationResponse;
import bi.cefore.rusi.organisation.service.DelegationActionService;
import bi.cefore.rusi.organisation.service.DelegationService;
import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import bi.cefore.rusi.shared.response.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de délégations : CRUD complet, plus approbation et annulation.
 */
@RestController
@RequestMapping("/api/v1/organisation/delegations")
@Tag(name = "Organisation & sécurité — Délégations")
public class DelegationController extends AbstractCrudController<DelegationRequest, DelegationResponse> {

    private final DelegationActionService actions;
    private final PermissionChecker perm;

    public DelegationController(DelegationService service, DelegationActionService actions, PermissionChecker perm) {
        super(service, "DELEGATIONS");
        this.actions = actions;
        this.perm = perm;
    }

    @PostMapping("/{id}/approuver")
    public ApiResponse<Void> approuver(@PathVariable Long id) {
        perm.exiger("DELEGATIONS", "MODIFIER");
        actions.approuver(id);
        return ApiResponse.ok(null, "Délégation approuvée");
    }

    @PostMapping("/{id}/annuler")
    public ApiResponse<Void> annuler(@PathVariable Long id) {
        perm.exiger("DELEGATIONS", "MODIFIER");
        actions.annuler(id);
        return ApiResponse.ok(null, "Délégation annulée");
    }
}
