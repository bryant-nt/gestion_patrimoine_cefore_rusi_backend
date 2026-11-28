// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.mapper;

import bi.cefore.rusi.rh.dto.request.CongeRequest;
import bi.cefore.rusi.rh.dto.response.CongeResponse;
import bi.cefore.rusi.rh.entity.Conge;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour congés.
 */
@Component
public class CongeMapper implements EntityMapper<Conge, CongeRequest, CongeResponse> {

    @Override
    public Conge toEntity(CongeRequest req) {
        Conge e = new Conge();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getAnnee() != null) {
            e.setAnnee(req.getAnnee());
        }
        if (req.getTypeConge() != null) {
            e.setTypeConge(req.getTypeConge());
        }
        if (req.getSoldeInitial() != null) {
            e.setSoldeInitial(req.getSoldeInitial());
        }
        if (req.getJoursAcquis() != null) {
            e.setJoursAcquis(req.getJoursAcquis());
        }
        if (req.getJoursPris() != null) {
            e.setJoursPris(req.getJoursPris());
        }
        if (req.getJoursReportes() != null) {
            e.setJoursReportes(req.getJoursReportes());
        }
        if (req.getJoursRestants() != null) {
            e.setJoursRestants(req.getJoursRestants());
        }
        if (req.getDateDerniereMaj() != null) {
            e.setDateDerniereMaj(req.getDateDerniereMaj());
        }
        return e;
    }

    @Override
    public void updateEntity(Conge e, CongeRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getAnnee() != null) {
            e.setAnnee(req.getAnnee());
        }
        if (req.getTypeConge() != null) {
            e.setTypeConge(req.getTypeConge());
        }
        if (req.getSoldeInitial() != null) {
            e.setSoldeInitial(req.getSoldeInitial());
        }
        if (req.getJoursAcquis() != null) {
            e.setJoursAcquis(req.getJoursAcquis());
        }
        if (req.getJoursPris() != null) {
            e.setJoursPris(req.getJoursPris());
        }
        if (req.getJoursReportes() != null) {
            e.setJoursReportes(req.getJoursReportes());
        }
        if (req.getJoursRestants() != null) {
            e.setJoursRestants(req.getJoursRestants());
        }
        e.setDateDerniereMaj(req.getDateDerniereMaj());
    }

    @Override
    public CongeResponse toResponse(Conge e) {
        CongeResponse r = new CongeResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setEmployeId(e.getEmployeId());
        r.setAnnee(e.getAnnee());
        r.setTypeConge(e.getTypeConge());
        r.setSoldeInitial(e.getSoldeInitial());
        r.setJoursAcquis(e.getJoursAcquis());
        r.setJoursPris(e.getJoursPris());
        r.setJoursReportes(e.getJoursReportes());
        r.setJoursRestants(e.getJoursRestants());
        r.setDateDerniereMaj(e.getDateDerniereMaj());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(Conge e) {
        return new OptionResponse(e.getId(), null, e.getTypeConge());
    }

    @Override
    public void applyDefaults(Conge e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(Conge e) {
        return e.getEntiteId();
    }
}
