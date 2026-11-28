// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.service.impl;

import bi.cefore.rusi.organisation.dto.request.DelegationRequest;
import bi.cefore.rusi.organisation.dto.response.DelegationResponse;
import bi.cefore.rusi.organisation.entity.Delegation;
import bi.cefore.rusi.organisation.mapper.DelegationMapper;
import bi.cefore.rusi.organisation.repository.DelegationRepository;
import bi.cefore.rusi.organisation.service.DelegationService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de délégations (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class DelegationServiceImpl extends AbstractCrudService<Delegation, DelegationRequest, DelegationResponse> implements DelegationService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("delegations", "organisation", "DELEGATIONS")
            .entite("entiteId")
            .search("objet", "statut")
            .field("entiteId", FieldType.LONG)
            .field("delegantId", FieldType.LONG)
            .field("delegataireId", FieldType.LONG)
            .field("objet", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("dateDebut", FieldType.DATETIME)
            .field("dateFin", FieldType.DATETIME)
            .field("statut", FieldType.STRING)
            .field("approuvePar", FieldType.LONG)
            .statutsVerrouilles()
            .build();

    public DelegationServiceImpl(DelegationRepository repository, DelegationMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
