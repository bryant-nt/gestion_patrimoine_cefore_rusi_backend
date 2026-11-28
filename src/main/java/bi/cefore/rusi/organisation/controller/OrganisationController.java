// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.controller;

import bi.cefore.rusi.organisation.dto.request.OrganisationRequest;
import bi.cefore.rusi.organisation.dto.response.OrganisationResponse;
import bi.cefore.rusi.organisation.service.OrganisationService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de organisations : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/organisation/organisations")
@Tag(name = "Organisation & sécurité — Organisations")
public class OrganisationController extends AbstractCrudController<OrganisationRequest, OrganisationResponse> {

    public OrganisationController(OrganisationService service) {
        super(service, "ORGANISATIONS");
    }
}
