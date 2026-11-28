// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.analytique.mapper;

import bi.cefore.rusi.analytique.dto.request.CentreCoutRequest;
import bi.cefore.rusi.analytique.dto.response.CentreCoutResponse;
import bi.cefore.rusi.analytique.entity.CentreCout;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour centres coûts.
 */
@Component
public class CentreCoutMapper implements EntityMapper<CentreCout, CentreCoutRequest, CentreCoutResponse> {

    @Override
    public CentreCout toEntity(CentreCoutRequest req) {
        CentreCout e = new CentreCout();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getServiceId() != null) {
            e.setServiceId(req.getServiceId());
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
        if (req.getResponsableId() != null) {
            e.setResponsableId(req.getResponsableId());
        }
        if (req.getCentreParentId() != null) {
            e.setCentreParentId(req.getCentreParentId());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        return e;
    }

    @Override
    public void updateEntity(CentreCout e, CentreCoutRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setServiceId(req.getServiceId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        e.setResponsableId(req.getResponsableId());
        e.setCentreParentId(req.getCentreParentId());
        e.setDateDebut(req.getDateDebut());
        e.setDateFin(req.getDateFin());
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
    }

    @Override
    public CentreCoutResponse toResponse(CentreCout e) {
        CentreCoutResponse r = new CentreCoutResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setServiceId(e.getServiceId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setResponsableId(e.getResponsableId());
        r.setCentreParentId(e.getCentreParentId());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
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
    public OptionResponse toOption(CentreCout e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(CentreCout e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(CentreCout e) {
        return e.getEntiteId();
    }
}
