// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.ModeCalculPaieRequest;
import bi.cefore.rusi.paie.dto.response.ModeCalculPaieResponse;
import bi.cefore.rusi.paie.entity.ModeCalculPaie;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.shared.util.JsonUtils;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour modes calcul paie.
 */
@Component
public class ModeCalculPaieMapper implements EntityMapper<ModeCalculPaie, ModeCalculPaieRequest, ModeCalculPaieResponse> {

    @Override
    public ModeCalculPaie toEntity(ModeCalculPaieRequest req) {
        ModeCalculPaie e = new ModeCalculPaie();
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
        if (req.getTypeCalcul() != null) {
            e.setTypeCalcul(req.getTypeCalcul());
        }
        if (JsonUtils.normaliser(req.getParametres()) != null) {
            e.setParametres(JsonUtils.normaliser(req.getParametres()));
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        return e;
    }

    @Override
    public void updateEntity(ModeCalculPaie e, ModeCalculPaieRequest req) {
        e.setEntiteId(req.getEntiteId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        if (req.getTypeCalcul() != null) {
            e.setTypeCalcul(req.getTypeCalcul());
        }
        e.setParametres(JsonUtils.normaliser(req.getParametres()));
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
    }

    @Override
    public ModeCalculPaieResponse toResponse(ModeCalculPaie e) {
        ModeCalculPaieResponse r = new ModeCalculPaieResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setTypeCalcul(e.getTypeCalcul());
        r.setParametres(e.getParametres());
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
    public OptionResponse toOption(ModeCalculPaie e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(ModeCalculPaie e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(ModeCalculPaie e) {
        return e.getEntiteId();
    }
}
