// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.mapper;

import bi.cefore.rusi.referentiel.dto.request.ParametreSystemeRequest;
import bi.cefore.rusi.referentiel.dto.response.ParametreSystemeResponse;
import bi.cefore.rusi.referentiel.entity.ParametreSysteme;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour paramètres système.
 */
@Component
public class ParametreSystemeMapper implements EntityMapper<ParametreSysteme, ParametreSystemeRequest, ParametreSystemeResponse> {

    @Override
    public ParametreSysteme toEntity(ParametreSystemeRequest req) {
        ParametreSysteme e = new ParametreSysteme();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getValeur() != null) {
            e.setValeur(req.getValeur());
        }
        if (req.getTypeValeur() != null) {
            e.setTypeValeur(req.getTypeValeur());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getModifiable() != null) {
            e.setModifiable(req.getModifiable());
        }
        return e;
    }

    @Override
    public void updateEntity(ParametreSysteme e, ParametreSystemeRequest req) {
        e.setEntiteId(req.getEntiteId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setValeur(req.getValeur());
        if (req.getTypeValeur() != null) {
            e.setTypeValeur(req.getTypeValeur());
        }
        e.setDescription(req.getDescription());
        if (req.getModifiable() != null) {
            e.setModifiable(req.getModifiable());
        }
    }

    @Override
    public ParametreSystemeResponse toResponse(ParametreSysteme e) {
        ParametreSystemeResponse r = new ParametreSystemeResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setValeur(e.getValeur());
        r.setTypeValeur(e.getTypeValeur());
        r.setDescription(e.getDescription());
        r.setModifiable(e.getModifiable());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(ParametreSysteme e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(ParametreSysteme e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(ParametreSysteme e) {
        return e.getEntiteId();
    }
}
