// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.service.impl;

import bi.cefore.rusi.organisation.dto.request.PermissionEntityRequest;
import bi.cefore.rusi.organisation.dto.response.PermissionEntityResponse;
import bi.cefore.rusi.organisation.entity.PermissionEntity;
import bi.cefore.rusi.organisation.mapper.PermissionEntityMapper;
import bi.cefore.rusi.organisation.repository.PermissionEntityRepository;
import bi.cefore.rusi.organisation.service.PermissionEntityService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de permissions (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class PermissionEntityServiceImpl extends AbstractCrudService<PermissionEntity, PermissionEntityRequest, PermissionEntityResponse> implements PermissionEntityService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("permissions", "organisation", "PERMISSIONS")
            .search("code", "nom", "module", "action", "ressource")
            .field("code", FieldType.STRING)
            .field("nom", FieldType.STRING)
            .field("module", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("action", FieldType.STRING)
            .field("ressource", FieldType.STRING)
            .build();

    public PermissionEntityServiceImpl(PermissionEntityRepository repository, PermissionEntityMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
