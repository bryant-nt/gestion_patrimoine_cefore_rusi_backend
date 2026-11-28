// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.controller;

import bi.cefore.rusi.organisation.dto.request.ServiceOrganisationnelRequest;
import bi.cefore.rusi.organisation.dto.response.ServiceOrganisationnelResponse;
import bi.cefore.rusi.organisation.service.ServiceOrganisationnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudController;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API REST de services : liste paginée, filtres, détail, création, modification,
 * suppression logique, restauration, options de sélection et export CSV/Excel.
 */
@RestController
@RequestMapping("/api/v1/organisation/services")
@Tag(name = "Organisation & sécurité — Services")
public class ServiceOrganisationnelController extends AbstractCrudController<ServiceOrganisationnelRequest, ServiceOrganisationnelResponse> {

    public ServiceOrganisationnelController(ServiceOrganisationnelService service) {
        super(service, "SERVICES");
    }
}
