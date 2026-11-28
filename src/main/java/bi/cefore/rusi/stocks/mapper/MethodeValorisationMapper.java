// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.stocks.dto.request.MethodeValorisationRequest;
import bi.cefore.rusi.stocks.dto.response.MethodeValorisationResponse;
import bi.cefore.rusi.stocks.entity.MethodeValorisation;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour méthodes valorisation.
 */
@Component
public class MethodeValorisationMapper implements EntityMapper<MethodeValorisation, MethodeValorisationRequest, MethodeValorisationResponse> {

    @Override
    public MethodeValorisation toEntity(MethodeValorisationRequest req) {
        MethodeValorisation e = new MethodeValorisation();
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getMethode() != null) {
            e.setMethode(req.getMethode());
        }
        if (req.getEstMethodeParDefaut() != null) {
            e.setEstMethodeParDefaut(req.getEstMethodeParDefaut());
        }
        if (req.getEstActive() != null) {
            e.setEstActive(req.getEstActive());
        }
        return e;
    }

    @Override
    public void updateEntity(MethodeValorisation e, MethodeValorisationRequest req) {
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        if (req.getMethode() != null) {
            e.setMethode(req.getMethode());
        }
        if (req.getEstMethodeParDefaut() != null) {
            e.setEstMethodeParDefaut(req.getEstMethodeParDefaut());
        }
        if (req.getEstActive() != null) {
            e.setEstActive(req.getEstActive());
        }
    }

    @Override
    public MethodeValorisationResponse toResponse(MethodeValorisation e) {
        MethodeValorisationResponse r = new MethodeValorisationResponse();
        r.setId(e.getId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setMethode(e.getMethode());
        r.setEstMethodeParDefaut(e.getEstMethodeParDefaut());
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
    public OptionResponse toOption(MethodeValorisation e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(MethodeValorisation e, AutoFillContext ctx) {

    }
}
