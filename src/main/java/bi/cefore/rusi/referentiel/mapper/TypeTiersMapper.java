package bi.cefore.rusi.referentiel.mapper;

import bi.cefore.rusi.referentiel.dto.request.TypeTiersRequest;
import bi.cefore.rusi.referentiel.dto.response.TypeTiersResponse;
import bi.cefore.rusi.referentiel.entity.TypeTiers;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour types de tiers.
 */
@Component
public class TypeTiersMapper implements EntityMapper<TypeTiers, TypeTiersRequest, TypeTiersResponse> {

    @Override
    public TypeTiers toEntity(TypeTiersRequest req) {
        TypeTiers e = new TypeTiers();
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(TypeTiers e, TypeTiersRequest req) {
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public TypeTiersResponse toResponse(TypeTiers e) {
        TypeTiersResponse r = new TypeTiersResponse();
        r.setId(e.getId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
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
    public OptionResponse toOption(TypeTiers e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(TypeTiers e, AutoFillContext ctx) {

    }

    @Override
    public String statutOf(TypeTiers e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(TypeTiers e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }
}

