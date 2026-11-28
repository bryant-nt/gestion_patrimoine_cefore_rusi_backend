// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.mapper;

import bi.cefore.rusi.organisation.dto.request.PermissionEntityRequest;
import bi.cefore.rusi.organisation.dto.response.PermissionEntityResponse;
import bi.cefore.rusi.organisation.entity.PermissionEntity;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour permissions.
 */
@Component
public class PermissionEntityMapper implements EntityMapper<PermissionEntity, PermissionEntityRequest, PermissionEntityResponse> {

    @Override
    public PermissionEntity toEntity(PermissionEntityRequest req) {
        PermissionEntity e = new PermissionEntity();
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        if (req.getModule() != null) {
            e.setModule(req.getModule());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getAction() != null) {
            e.setAction(req.getAction());
        }
        if (req.getRessource() != null) {
            e.setRessource(req.getRessource());
        }
        return e;
    }

    @Override
    public void updateEntity(PermissionEntity e, PermissionEntityRequest req) {
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        if (req.getModule() != null) {
            e.setModule(req.getModule());
        }
        e.setDescription(req.getDescription());
        e.setAction(req.getAction());
        e.setRessource(req.getRessource());
    }

    @Override
    public PermissionEntityResponse toResponse(PermissionEntity e) {
        PermissionEntityResponse r = new PermissionEntityResponse();
        r.setId(e.getId());
        r.setCode(e.getCode());
        r.setNom(e.getNom());
        r.setModule(e.getModule());
        r.setDescription(e.getDescription());
        r.setAction(e.getAction());
        r.setRessource(e.getRessource());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(PermissionEntity e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getNom());
    }

    @Override
    public void applyDefaults(PermissionEntity e, AutoFillContext ctx) {

    }
}
