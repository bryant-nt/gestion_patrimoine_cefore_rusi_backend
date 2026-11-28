// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.ventes.dto.request.ActiviteProductionRequest;
import bi.cefore.rusi.ventes.dto.response.ActiviteProductionResponse;
import bi.cefore.rusi.ventes.entity.ActiviteProduction;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour activités production.
 */
@Component
public class ActiviteProductionMapper implements EntityMapper<ActiviteProduction, ActiviteProductionRequest, ActiviteProductionResponse> {

    @Override
    public ActiviteProduction toEntity(ActiviteProductionRequest req) {
        ActiviteProduction e = new ActiviteProduction();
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
        if (req.getCategorie() != null) {
            e.setCategorie(req.getCategorie());
        }
        if (req.getUniteMesureId() != null) {
            e.setUniteMesureId(req.getUniteMesureId());
        }
        if (req.getCoutStandard() != null) {
            e.setCoutStandard(req.getCoutStandard());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getResponsableId() != null) {
            e.setResponsableId(req.getResponsableId());
        }
        if (req.getEstActive() != null) {
            e.setEstActive(req.getEstActive());
        }
        return e;
    }

    @Override
    public void updateEntity(ActiviteProduction e, ActiviteProductionRequest req) {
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
        e.setCategorie(req.getCategorie());
        e.setUniteMesureId(req.getUniteMesureId());
        if (req.getCoutStandard() != null) {
            e.setCoutStandard(req.getCoutStandard());
        }
        e.setDeviseId(req.getDeviseId());
        e.setResponsableId(req.getResponsableId());
        if (req.getEstActive() != null) {
            e.setEstActive(req.getEstActive());
        }
    }

    @Override
    public ActiviteProductionResponse toResponse(ActiviteProduction e) {
        ActiviteProductionResponse r = new ActiviteProductionResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setCategorie(e.getCategorie());
        r.setUniteMesureId(e.getUniteMesureId());
        r.setCoutStandard(e.getCoutStandard());
        r.setDeviseId(e.getDeviseId());
        r.setResponsableId(e.getResponsableId());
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
    public OptionResponse toOption(ActiviteProduction e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(ActiviteProduction e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(ActiviteProduction e) {
        return e.getEntiteId();
    }
}
