// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.mapper;

import bi.cefore.rusi.organisation.dto.request.RolePermissionRequest;
import bi.cefore.rusi.organisation.dto.response.RolePermissionResponse;
import bi.cefore.rusi.organisation.entity.RolePermission;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour role permissions.
 */
@Component
public class RolePermissionMapper implements EntityMapper<RolePermission, RolePermissionRequest, RolePermissionResponse> {

    @Override
    public RolePermission toEntity(RolePermissionRequest req) {
        RolePermission e = new RolePermission();
        if (req.getRoleId() != null) {
            e.setRoleId(req.getRoleId());
        }
        if (req.getPermissionId() != null) {
            e.setPermissionId(req.getPermissionId());
        }
        return e;
    }

    @Override
    public void updateEntity(RolePermission e, RolePermissionRequest req) {
        if (req.getRoleId() != null) {
            e.setRoleId(req.getRoleId());
        }
        if (req.getPermissionId() != null) {
            e.setPermissionId(req.getPermissionId());
        }
    }

    @Override
    public RolePermissionResponse toResponse(RolePermission e) {
        RolePermissionResponse r = new RolePermissionResponse();
        r.setId(e.getId());
        r.setRoleId(e.getRoleId());
        r.setPermissionId(e.getPermissionId());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(RolePermission e) {
        return new OptionResponse(e.getId(), null, "#" + e.getId());
    }

    @Override
    public void applyDefaults(RolePermission e, AutoFillContext ctx) {

    }
}
