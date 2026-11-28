// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.service.impl;

import bi.cefore.rusi.organisation.dto.request.RoleEntityRequest;
import bi.cefore.rusi.organisation.dto.response.RoleEntityResponse;
import bi.cefore.rusi.organisation.entity.RoleEntity;
import bi.cefore.rusi.organisation.mapper.RoleEntityMapper;
import bi.cefore.rusi.organisation.repository.RoleEntityRepository;
import bi.cefore.rusi.organisation.service.RoleEntityService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de roles (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class RoleEntityServiceImpl extends AbstractCrudService<RoleEntity, RoleEntityRequest, RoleEntityResponse> implements RoleEntityService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("roles", "organisation", "ROLES")
            .search("code", "nom", "statut")
            .field("code", FieldType.STRING)
            .field("nom", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("estSysteme", FieldType.BOOLEAN)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles()
            .build();

    public RoleEntityServiceImpl(RoleEntityRepository repository, RoleEntityMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
