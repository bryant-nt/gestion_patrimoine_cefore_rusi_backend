// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.mapper;

import bi.cefore.rusi.previsions.dto.request.CategorieCoutRequest;
import bi.cefore.rusi.previsions.dto.response.CategorieCoutResponse;
import bi.cefore.rusi.previsions.entity.CategorieCout;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour catégories coûts.
 */
@Component
public class CategorieCoutMapper implements EntityMapper<CategorieCout, CategorieCoutRequest, CategorieCoutResponse> {

    @Override
    public CategorieCout toEntity(CategorieCoutRequest req) {
        CategorieCout e = new CategorieCout();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getTypeCout() != null) {
            e.setTypeCout(req.getTypeCout());
        }
        if (req.getCategorieParentId() != null) {
            e.setCategorieParentId(req.getCategorieParentId());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        return e;
    }

    @Override
    public void updateEntity(CategorieCout e, CategorieCoutRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        if (req.getTypeCout() != null) {
            e.setTypeCout(req.getTypeCout());
        }
        e.setCategorieParentId(req.getCategorieParentId());
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
    }

    @Override
    public CategorieCoutResponse toResponse(CategorieCout e) {
        CategorieCoutResponse r = new CategorieCoutResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setTypeCout(e.getTypeCout());
        r.setCategorieParentId(e.getCategorieParentId());
        r.setEstActif(e.getEstActif());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(CategorieCout e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(CategorieCout e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(CategorieCout e) {
        return e.getEntiteId();
    }
}
