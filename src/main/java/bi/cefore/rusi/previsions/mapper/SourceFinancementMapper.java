// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.mapper;

import bi.cefore.rusi.previsions.dto.request.SourceFinancementRequest;
import bi.cefore.rusi.previsions.dto.response.SourceFinancementResponse;
import bi.cefore.rusi.previsions.entity.SourceFinancement;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour sources financement.
 */
@Component
public class SourceFinancementMapper implements EntityMapper<SourceFinancement, SourceFinancementRequest, SourceFinancementResponse> {

    @Override
    public SourceFinancement toEntity(SourceFinancementRequest req) {
        SourceFinancement e = new SourceFinancement();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeSource() != null) {
            e.setTypeSource(req.getTypeSource());
        }
        if (req.getTiersId() != null) {
            e.setTiersId(req.getTiersId());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getEstRemboursable() != null) {
            e.setEstRemboursable(req.getEstRemboursable());
        }
        if (req.getConditionsFinancement() != null) {
            e.setConditionsFinancement(req.getConditionsFinancement());
        }
        if (req.getEstActive() != null) {
            e.setEstActive(req.getEstActive());
        }
        return e;
    }

    @Override
    public void updateEntity(SourceFinancement e, SourceFinancementRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeSource() != null) {
            e.setTypeSource(req.getTypeSource());
        }
        e.setTiersId(req.getTiersId());
        e.setDescription(req.getDescription());
        e.setDeviseId(req.getDeviseId());
        if (req.getEstRemboursable() != null) {
            e.setEstRemboursable(req.getEstRemboursable());
        }
        e.setConditionsFinancement(req.getConditionsFinancement());
        if (req.getEstActive() != null) {
            e.setEstActive(req.getEstActive());
        }
    }

    @Override
    public SourceFinancementResponse toResponse(SourceFinancement e) {
        SourceFinancementResponse r = new SourceFinancementResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setTypeSource(e.getTypeSource());
        r.setTiersId(e.getTiersId());
        r.setDescription(e.getDescription());
        r.setDeviseId(e.getDeviseId());
        r.setEstRemboursable(e.getEstRemboursable());
        r.setConditionsFinancement(e.getConditionsFinancement());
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
    public OptionResponse toOption(SourceFinancement e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(SourceFinancement e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(SourceFinancement e) {
        return e.getEntiteId();
    }
}
