// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.service.impl;

import bi.cefore.rusi.organisation.dto.request.RolePermissionRequest;
import bi.cefore.rusi.organisation.dto.response.RolePermissionResponse;
import bi.cefore.rusi.organisation.entity.RolePermission;
import bi.cefore.rusi.organisation.mapper.RolePermissionMapper;
import bi.cefore.rusi.organisation.repository.RolePermissionRepository;
import bi.cefore.rusi.organisation.service.RolePermissionService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de role permissions (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class RolePermissionServiceImpl extends AbstractCrudService<RolePermission, RolePermissionRequest, RolePermissionResponse> implements RolePermissionService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("role_permissions", "organisation", "ROLE_PERMISSIONS")
            .field("roleId", FieldType.LONG)
            .field("permissionId", FieldType.LONG)
            .build();

    public RolePermissionServiceImpl(RolePermissionRepository repository, RolePermissionMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
