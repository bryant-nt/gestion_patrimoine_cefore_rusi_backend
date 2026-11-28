// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.mapper;

import bi.cefore.rusi.referentiel.dto.request.LieuxGeographiqueRequest;
import bi.cefore.rusi.referentiel.dto.response.LieuxGeographiqueResponse;
import bi.cefore.rusi.referentiel.entity.LieuxGeographique;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour lieux géographiques.
 */
@Component
public class LieuxGeographiqueMapper implements EntityMapper<LieuxGeographique, LieuxGeographiqueRequest, LieuxGeographiqueResponse> {

    @Override
    public LieuxGeographique toEntity(LieuxGeographiqueRequest req) {
        LieuxGeographique e = new LieuxGeographique();
        if (req.getLieuParentId() != null) {
            e.setLieuParentId(req.getLieuParentId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        if (req.getTypeLieu() != null) {
            e.setTypeLieu(req.getTypeLieu());
        }
        if (req.getPays() != null) {
            e.setPays(req.getPays());
        }
        if (req.getLatitude() != null) {
            e.setLatitude(req.getLatitude());
        }
        if (req.getLongitude() != null) {
            e.setLongitude(req.getLongitude());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(LieuxGeographique e, LieuxGeographiqueRequest req) {
        e.setLieuParentId(req.getLieuParentId());
        e.setCode(req.getCode());
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        if (req.getTypeLieu() != null) {
            e.setTypeLieu(req.getTypeLieu());
        }
        e.setPays(req.getPays());
        e.setLatitude(req.getLatitude());
        e.setLongitude(req.getLongitude());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public LieuxGeographiqueResponse toResponse(LieuxGeographique e) {
        LieuxGeographiqueResponse r = new LieuxGeographiqueResponse();
        r.setId(e.getId());
        r.setLieuParentId(e.getLieuParentId());
        r.setCode(e.getCode());
        r.setNom(e.getNom());
        r.setTypeLieu(e.getTypeLieu());
        r.setPays(e.getPays());
        r.setLatitude(e.getLatitude());
        r.setLongitude(e.getLongitude());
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
    public OptionResponse toOption(LieuxGeographique e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getNom());
    }

    @Override
    public void applyDefaults(LieuxGeographique e, AutoFillContext ctx) {

    }

    @Override
    public String statutOf(LieuxGeographique e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(LieuxGeographique e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }
}
