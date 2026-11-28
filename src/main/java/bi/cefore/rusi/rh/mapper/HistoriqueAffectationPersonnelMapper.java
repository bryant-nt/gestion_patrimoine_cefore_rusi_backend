// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.mapper;

import bi.cefore.rusi.rh.dto.request.HistoriqueAffectationPersonnelRequest;
import bi.cefore.rusi.rh.dto.response.HistoriqueAffectationPersonnelResponse;
import bi.cefore.rusi.rh.entity.HistoriqueAffectationPersonnel;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour historique affectations personnel.
 */
@Component
public class HistoriqueAffectationPersonnelMapper implements EntityMapper<HistoriqueAffectationPersonnel, HistoriqueAffectationPersonnelRequest, HistoriqueAffectationPersonnelResponse> {

    @Override
    public HistoriqueAffectationPersonnel toEntity(HistoriqueAffectationPersonnelRequest req) {
        HistoriqueAffectationPersonnel e = new HistoriqueAffectationPersonnel();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getAffectationId() != null) {
            e.setAffectationId(req.getAffectationId());
        }
        if (req.getAncienServiceId() != null) {
            e.setAncienServiceId(req.getAncienServiceId());
        }
        if (req.getNouveauServiceId() != null) {
            e.setNouveauServiceId(req.getNouveauServiceId());
        }
        if (req.getAncienPosteId() != null) {
            e.setAncienPosteId(req.getAncienPosteId());
        }
        if (req.getNouveauPosteId() != null) {
            e.setNouveauPosteId(req.getNouveauPosteId());
        }
        if (req.getDateChangement() != null) {
            e.setDateChangement(req.getDateChangement());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        if (req.getModifiePar() != null) {
            e.setModifiePar(req.getModifiePar());
        }
        return e;
    }

    @Override
    public void updateEntity(HistoriqueAffectationPersonnel e, HistoriqueAffectationPersonnelRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getAffectationId() != null) {
            e.setAffectationId(req.getAffectationId());
        }
        e.setAncienServiceId(req.getAncienServiceId());
        e.setNouveauServiceId(req.getNouveauServiceId());
        e.setAncienPosteId(req.getAncienPosteId());
        e.setNouveauPosteId(req.getNouveauPosteId());
        if (req.getDateChangement() != null) {
            e.setDateChangement(req.getDateChangement());
        }
        e.setMotif(req.getMotif());
        e.setModifiePar(req.getModifiePar());
    }

    @Override
    public HistoriqueAffectationPersonnelResponse toResponse(HistoriqueAffectationPersonnel e) {
        HistoriqueAffectationPersonnelResponse r = new HistoriqueAffectationPersonnelResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setAffectationId(e.getAffectationId());
        r.setAncienServiceId(e.getAncienServiceId());
        r.setNouveauServiceId(e.getNouveauServiceId());
        r.setAncienPosteId(e.getAncienPosteId());
        r.setNouveauPosteId(e.getNouveauPosteId());
        r.setDateChangement(e.getDateChangement());
        r.setMotif(e.getMotif());
        r.setModifiePar(e.getModifiePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(HistoriqueAffectationPersonnel e) {
        return new OptionResponse(e.getId(), null, e.getMotif());
    }

    @Override
    public void applyDefaults(HistoriqueAffectationPersonnel e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateChangement() == null) {
            e.setDateChangement(LocalDateTime.now());
        }
    }

    @Override
    public Long entiteOf(HistoriqueAffectationPersonnel e) {
        return e.getEntiteId();
    }
}
