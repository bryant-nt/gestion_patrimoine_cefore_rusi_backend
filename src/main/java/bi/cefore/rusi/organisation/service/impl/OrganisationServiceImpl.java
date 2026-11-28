// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.service.impl;

import bi.cefore.rusi.organisation.dto.request.OrganisationRequest;
import bi.cefore.rusi.organisation.dto.response.OrganisationResponse;
import bi.cefore.rusi.organisation.entity.Organisation;
import bi.cefore.rusi.organisation.mapper.OrganisationMapper;
import bi.cefore.rusi.organisation.repository.OrganisationRepository;
import bi.cefore.rusi.organisation.service.OrganisationService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de organisations (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class OrganisationServiceImpl extends AbstractCrudService<Organisation, OrganisationRequest, OrganisationResponse> implements OrganisationService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("organisations", "organisation", "ORGANISATIONS")
            .search("code", "nom", "sigle", "adresse", "telephone", "email", "pays", "logo")
            .field("code", FieldType.STRING)
            .field("nom", FieldType.STRING)
            .field("sigle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("adresse", FieldType.STRING)
            .field("telephone", FieldType.STRING)
            .field("email", FieldType.STRING)
            .field("pays", FieldType.STRING)
            .field("logo", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles()
            .build();

    public OrganisationServiceImpl(OrganisationRepository repository, OrganisationMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
