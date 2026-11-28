// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.mapper;

import bi.cefore.rusi.previsions.dto.request.RubriqueResultatRequest;
import bi.cefore.rusi.previsions.dto.response.RubriqueResultatResponse;
import bi.cefore.rusi.previsions.entity.RubriqueResultat;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour rubriques résultat.
 */
@Component
public class RubriqueResultatMapper implements EntityMapper<RubriqueResultat, RubriqueResultatRequest, RubriqueResultatResponse> {

    @Override
    public RubriqueResultat toEntity(RubriqueResultatRequest req) {
        RubriqueResultat e = new RubriqueResultat();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeRubrique() != null) {
            e.setTypeRubrique(req.getTypeRubrique());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getRubriqueParentId() != null) {
            e.setRubriqueParentId(req.getRubriqueParentId());
        }
        if (req.getOrdreAffichage() != null) {
            e.setOrdreAffichage(req.getOrdreAffichage());
        }
        if (req.getEstCalculable() != null) {
            e.setEstCalculable(req.getEstCalculable());
        }
        if (req.getEstActive() != null) {
            e.setEstActive(req.getEstActive());
        }
        return e;
    }

    @Override
    public void updateEntity(RubriqueResultat e, RubriqueResultatRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeRubrique() != null) {
            e.setTypeRubrique(req.getTypeRubrique());
        }
        e.setDescription(req.getDescription());
        e.setRubriqueParentId(req.getRubriqueParentId());
        if (req.getOrdreAffichage() != null) {
            e.setOrdreAffichage(req.getOrdreAffichage());
        }
        if (req.getEstCalculable() != null) {
            e.setEstCalculable(req.getEstCalculable());
        }
        if (req.getEstActive() != null) {
            e.setEstActive(req.getEstActive());
        }
    }

    @Override
    public RubriqueResultatResponse toResponse(RubriqueResultat e) {
        RubriqueResultatResponse r = new RubriqueResultatResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setTypeRubrique(e.getTypeRubrique());
        r.setDescription(e.getDescription());
        r.setRubriqueParentId(e.getRubriqueParentId());
        r.setOrdreAffichage(e.getOrdreAffichage());
        r.setEstCalculable(e.getEstCalculable());
        r.setEstActive(e.getEstActive());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(RubriqueResultat e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(RubriqueResultat e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(RubriqueResultat e) {
        return e.getEntiteId();
    }
}
