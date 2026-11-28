// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.service.impl;

import bi.cefore.rusi.organisation.dto.request.ServiceOrganisationnelRequest;
import bi.cefore.rusi.organisation.dto.response.ServiceOrganisationnelResponse;
import bi.cefore.rusi.organisation.entity.ServiceOrganisationnel;
import bi.cefore.rusi.organisation.mapper.ServiceOrganisationnelMapper;
import bi.cefore.rusi.organisation.repository.ServiceOrganisationnelRepository;
import bi.cefore.rusi.organisation.service.ServiceOrganisationnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de services (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ServiceOrganisationnelServiceImpl extends AbstractCrudService<ServiceOrganisationnel, ServiceOrganisationnelRequest, ServiceOrganisationnelResponse> implements ServiceOrganisationnelService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("services", "organisation", "SERVICES")
            .entite("entiteId")
            .search("code", "nom", "statut")
            .field("entiteId", FieldType.LONG)
            .field("serviceParentId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("nom", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("responsableId", FieldType.LONG)
            .field("dateCreation", FieldType.DATE)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles()
            .build();

    public ServiceOrganisationnelServiceImpl(ServiceOrganisationnelRepository repository, ServiceOrganisationnelMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
