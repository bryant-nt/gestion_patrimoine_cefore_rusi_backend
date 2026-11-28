// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.signature.dto.request.CircuitSignatureRequest;
import bi.cefore.rusi.signature.dto.response.CircuitSignatureResponse;
import bi.cefore.rusi.signature.entity.CircuitSignature;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour circuits signature.
 */
@Component
public class CircuitSignatureMapper implements EntityMapper<CircuitSignature, CircuitSignatureRequest, CircuitSignatureResponse> {

    @Override
    public CircuitSignature toEntity(CircuitSignatureRequest req) {
        CircuitSignature e = new CircuitSignature();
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
        if (req.getTypeDocument() != null) {
            e.setTypeDocument(req.getTypeDocument());
        }
        if (req.getModeSignature() != null) {
            e.setModeSignature(req.getModeSignature());
        }
        if (req.getOrdreSignature() != null) {
            e.setOrdreSignature(req.getOrdreSignature());
        }
        if (req.getNombreSignaturesRequises() != null) {
            e.setNombreSignaturesRequises(req.getNombreSignaturesRequises());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        if (req.getCreePar() != null) {
            e.setCreePar(req.getCreePar());
        }
        return e;
    }

    @Override
    public void updateEntity(CircuitSignature e, CircuitSignatureRequest req) {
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
        if (req.getTypeDocument() != null) {
            e.setTypeDocument(req.getTypeDocument());
        }
        if (req.getModeSignature() != null) {
            e.setModeSignature(req.getModeSignature());
        }
        if (req.getOrdreSignature() != null) {
            e.setOrdreSignature(req.getOrdreSignature());
        }
        if (req.getNombreSignaturesRequises() != null) {
            e.setNombreSignaturesRequises(req.getNombreSignaturesRequises());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        e.setCreePar(req.getCreePar());
    }

    @Override
    public CircuitSignatureResponse toResponse(CircuitSignature e) {
        CircuitSignatureResponse r = new CircuitSignatureResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setTypeDocument(e.getTypeDocument());
        r.setModeSignature(e.getModeSignature());
        r.setOrdreSignature(e.getOrdreSignature());
        r.setNombreSignaturesRequises(e.getNombreSignaturesRequises());
        r.setEstActif(e.getEstActif());
        r.setCreePar(e.getCreePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(CircuitSignature e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(CircuitSignature e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getCreePar() == null) {
            e.setCreePar(ctx.utilisateurId());
        }
    }

    @Override
    public Long entiteOf(CircuitSignature e) {
        return e.getEntiteId();
    }
}
