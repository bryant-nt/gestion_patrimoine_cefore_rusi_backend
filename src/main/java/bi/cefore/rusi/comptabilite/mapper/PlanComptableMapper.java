// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.mapper;

import bi.cefore.rusi.comptabilite.dto.request.PlanComptableRequest;
import bi.cefore.rusi.comptabilite.dto.response.PlanComptableResponse;
import bi.cefore.rusi.comptabilite.entity.PlanComptable;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour plans comptables.
 */
@Component
public class PlanComptableMapper implements EntityMapper<PlanComptable, PlanComptableRequest, PlanComptableResponse> {

    @Override
    public PlanComptable toEntity(PlanComptableRequest req) {
        PlanComptable e = new PlanComptable();
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getPays() != null) {
            e.setPays(req.getPays());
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
        if (req.getNumeroVersion() != null) {
            e.setNumeroVersion(req.getNumeroVersion());
        }
        return e;
    }

    @Override
    public void updateEntity(PlanComptable e, PlanComptableRequest req) {
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        e.setPays(req.getPays());
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        e.setDateFin(req.getDateFin());
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        e.setNumeroVersion(req.getNumeroVersion());
    }

    @Override
    public PlanComptableResponse toResponse(PlanComptable e) {
        PlanComptableResponse r = new PlanComptableResponse();
        r.setId(e.getId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setPays(e.getPays());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setEstActif(e.getEstActif());
        r.setNumeroVersion(e.getNumeroVersion());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(PlanComptable e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(PlanComptable e, AutoFillContext ctx) {

    }
}
