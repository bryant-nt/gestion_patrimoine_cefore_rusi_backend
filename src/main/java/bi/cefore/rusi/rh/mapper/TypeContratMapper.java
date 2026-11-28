// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.mapper;

import bi.cefore.rusi.rh.dto.request.TypeContratRequest;
import bi.cefore.rusi.rh.dto.response.TypeContratResponse;
import bi.cefore.rusi.rh.entity.TypeContrat;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour types contrats.
 */
@Component
public class TypeContratMapper implements EntityMapper<TypeContrat, TypeContratRequest, TypeContratResponse> {

    @Override
    public TypeContrat toEntity(TypeContratRequest req) {
        TypeContrat e = new TypeContrat();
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
        if (req.getDureeDeterminable() != null) {
            e.setDureeDeterminable(req.getDureeDeterminable());
        }
        if (req.getDureeMaxMois() != null) {
            e.setDureeMaxMois(req.getDureeMaxMois());
        }
        if (req.getRenouvelable() != null) {
            e.setRenouvelable(req.getRenouvelable());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        return e;
    }

    @Override
    public void updateEntity(TypeContrat e, TypeContratRequest req) {
        e.setEntiteId(req.getEntiteId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        if (req.getDureeDeterminable() != null) {
            e.setDureeDeterminable(req.getDureeDeterminable());
        }
        e.setDureeMaxMois(req.getDureeMaxMois());
        if (req.getRenouvelable() != null) {
            e.setRenouvelable(req.getRenouvelable());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
    }

    @Override
    public TypeContratResponse toResponse(TypeContrat e) {
        TypeContratResponse r = new TypeContratResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setDureeDeterminable(e.getDureeDeterminable());
        r.setDureeMaxMois(e.getDureeMaxMois());
        r.setRenouvelable(e.getRenouvelable());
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
    public OptionResponse toOption(TypeContrat e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(TypeContrat e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(TypeContrat e) {
        return e.getEntiteId();
    }
}
