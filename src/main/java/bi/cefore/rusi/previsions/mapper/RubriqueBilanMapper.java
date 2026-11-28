// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.mapper;

import bi.cefore.rusi.previsions.dto.request.RubriqueBilanRequest;
import bi.cefore.rusi.previsions.dto.response.RubriqueBilanResponse;
import bi.cefore.rusi.previsions.entity.RubriqueBilan;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour rubriques bilan.
 */
@Component
public class RubriqueBilanMapper implements EntityMapper<RubriqueBilan, RubriqueBilanRequest, RubriqueBilanResponse> {

    @Override
    public RubriqueBilan toEntity(RubriqueBilanRequest req) {
        RubriqueBilan e = new RubriqueBilan();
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
        if (req.getEstActive() != null) {
            e.setEstActive(req.getEstActive());
        }
        return e;
    }

    @Override
    public void updateEntity(RubriqueBilan e, RubriqueBilanRequest req) {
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
        if (req.getEstActive() != null) {
            e.setEstActive(req.getEstActive());
        }
    }

    @Override
    public RubriqueBilanResponse toResponse(RubriqueBilan e) {
        RubriqueBilanResponse r = new RubriqueBilanResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setTypeRubrique(e.getTypeRubrique());
        r.setDescription(e.getDescription());
        r.setRubriqueParentId(e.getRubriqueParentId());
        r.setOrdreAffichage(e.getOrdreAffichage());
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
    public OptionResponse toOption(RubriqueBilan e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(RubriqueBilan e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(RubriqueBilan e) {
        return e.getEntiteId();
    }
}
