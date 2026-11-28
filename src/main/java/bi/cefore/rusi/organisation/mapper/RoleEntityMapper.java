// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.mapper;

import bi.cefore.rusi.organisation.dto.request.RoleEntityRequest;
import bi.cefore.rusi.organisation.dto.response.RoleEntityResponse;
import bi.cefore.rusi.organisation.entity.RoleEntity;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour roles.
 */
@Component
public class RoleEntityMapper implements EntityMapper<RoleEntity, RoleEntityRequest, RoleEntityResponse> {

    @Override
    public RoleEntity toEntity(RoleEntityRequest req) {
        RoleEntity e = new RoleEntity();
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getEstSysteme() != null) {
            e.setEstSysteme(req.getEstSysteme());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(RoleEntity e, RoleEntityRequest req) {
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        e.setDescription(req.getDescription());
        if (req.getEstSysteme() != null) {
            e.setEstSysteme(req.getEstSysteme());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public RoleEntityResponse toResponse(RoleEntity e) {
        RoleEntityResponse r = new RoleEntityResponse();
        r.setId(e.getId());
        r.setCode(e.getCode());
        r.setNom(e.getNom());
        r.setDescription(e.getDescription());
        r.setEstSysteme(e.getEstSysteme());
        r.setStatut(e.getStatut());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(RoleEntity e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getNom());
    }

    @Override
    public void applyDefaults(RoleEntity e, AutoFillContext ctx) {

    }

    @Override
    public String statutOf(RoleEntity e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(RoleEntity e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }
}
