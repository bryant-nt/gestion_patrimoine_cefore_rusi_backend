// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.analytique.mapper;

import bi.cefore.rusi.analytique.dto.request.AxeAnalytiqueRequest;
import bi.cefore.rusi.analytique.dto.response.AxeAnalytiqueResponse;
import bi.cefore.rusi.analytique.entity.AxeAnalytique;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour axes analytiques.
 */
@Component
public class AxeAnalytiqueMapper implements EntityMapper<AxeAnalytique, AxeAnalytiqueRequest, AxeAnalytiqueResponse> {

    @Override
    public AxeAnalytique toEntity(AxeAnalytiqueRequest req) {
        AxeAnalytique e = new AxeAnalytique();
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
        if (req.getTypeAxe() != null) {
            e.setTypeAxe(req.getTypeAxe());
        }
        if (req.getAxeParentId() != null) {
            e.setAxeParentId(req.getAxeParentId());
        }
        if (req.getNiveau() != null) {
            e.setNiveau(req.getNiveau());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        return e;
    }

    @Override
    public void updateEntity(AxeAnalytique e, AxeAnalytiqueRequest req) {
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
        if (req.getTypeAxe() != null) {
            e.setTypeAxe(req.getTypeAxe());
        }
        e.setAxeParentId(req.getAxeParentId());
        if (req.getNiveau() != null) {
            e.setNiveau(req.getNiveau());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
    }

    @Override
    public AxeAnalytiqueResponse toResponse(AxeAnalytique e) {
        AxeAnalytiqueResponse r = new AxeAnalytiqueResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setTypeAxe(e.getTypeAxe());
        r.setAxeParentId(e.getAxeParentId());
        r.setNiveau(e.getNiveau());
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
    public OptionResponse toOption(AxeAnalytique e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(AxeAnalytique e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(AxeAnalytique e) {
        return e.getEntiteId();
    }
}
