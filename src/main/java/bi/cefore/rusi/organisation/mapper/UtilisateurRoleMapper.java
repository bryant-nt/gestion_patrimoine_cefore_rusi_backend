// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.mapper;

import bi.cefore.rusi.organisation.dto.request.UtilisateurRoleRequest;
import bi.cefore.rusi.organisation.dto.response.UtilisateurRoleResponse;
import bi.cefore.rusi.organisation.entity.UtilisateurRole;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour utilisateur roles.
 */
@Component
public class UtilisateurRoleMapper implements EntityMapper<UtilisateurRole, UtilisateurRoleRequest, UtilisateurRoleResponse> {

    @Override
    public UtilisateurRole toEntity(UtilisateurRoleRequest req) {
        UtilisateurRole e = new UtilisateurRole();
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getRoleId() != null) {
            e.setRoleId(req.getRoleId());
        }
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getAttribuePar() != null) {
            e.setAttribuePar(req.getAttribuePar());
        }
        return e;
    }

    @Override
    public void updateEntity(UtilisateurRole e, UtilisateurRoleRequest req) {
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getRoleId() != null) {
            e.setRoleId(req.getRoleId());
        }
        e.setEntiteId(req.getEntiteId());
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        e.setDateFin(req.getDateFin());
        e.setAttribuePar(req.getAttribuePar());
    }

    @Override
    public UtilisateurRoleResponse toResponse(UtilisateurRole e) {
        UtilisateurRoleResponse r = new UtilisateurRoleResponse();
        r.setId(e.getId());
        r.setUtilisateurId(e.getUtilisateurId());
        r.setRoleId(e.getRoleId());
        r.setEntiteId(e.getEntiteId());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setAttribuePar(e.getAttribuePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(UtilisateurRole e) {
        return new OptionResponse(e.getId(), null, "#" + e.getId());
    }

    @Override
    public void applyDefaults(UtilisateurRole e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(UtilisateurRole e) {
        return e.getEntiteId();
    }
}
