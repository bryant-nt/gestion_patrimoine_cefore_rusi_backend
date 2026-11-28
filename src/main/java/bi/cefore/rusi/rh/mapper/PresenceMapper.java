// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.mapper;

import bi.cefore.rusi.rh.dto.request.PresenceRequest;
import bi.cefore.rusi.rh.dto.response.PresenceResponse;
import bi.cefore.rusi.rh.entity.Presence;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour présences.
 */
@Component
public class PresenceMapper implements EntityMapper<Presence, PresenceRequest, PresenceResponse> {

    @Override
    public Presence toEntity(PresenceRequest req) {
        Presence e = new Presence();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getDatePresence() != null) {
            e.setDatePresence(req.getDatePresence());
        }
        if (req.getHoraireId() != null) {
            e.setHoraireId(req.getHoraireId());
        }
        if (req.getHeureArrivee() != null) {
            e.setHeureArrivee(req.getHeureArrivee());
        }
        if (req.getHeureDepart() != null) {
            e.setHeureDepart(req.getHeureDepart());
        }
        if (req.getHeuresPrevues() != null) {
            e.setHeuresPrevues(req.getHeuresPrevues());
        }
        if (req.getHeuresEffectuees() != null) {
            e.setHeuresEffectuees(req.getHeuresEffectuees());
        }
        if (req.getHeuresManquantes() != null) {
            e.setHeuresManquantes(req.getHeuresManquantes());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getCommentaire() != null) {
            e.setCommentaire(req.getCommentaire());
        }
        if (req.getValidePar() != null) {
            e.setValidePar(req.getValidePar());
        }
        return e;
    }

    @Override
    public void updateEntity(Presence e, PresenceRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getDatePresence() != null) {
            e.setDatePresence(req.getDatePresence());
        }
        e.setHoraireId(req.getHoraireId());
        e.setHeureArrivee(req.getHeureArrivee());
        e.setHeureDepart(req.getHeureDepart());
        if (req.getHeuresPrevues() != null) {
            e.setHeuresPrevues(req.getHeuresPrevues());
        }
        if (req.getHeuresEffectuees() != null) {
            e.setHeuresEffectuees(req.getHeuresEffectuees());
        }
        if (req.getHeuresManquantes() != null) {
            e.setHeuresManquantes(req.getHeuresManquantes());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setCommentaire(req.getCommentaire());
        e.setValidePar(req.getValidePar());
    }

    @Override
    public PresenceResponse toResponse(Presence e) {
        PresenceResponse r = new PresenceResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setEmployeId(e.getEmployeId());
        r.setDatePresence(e.getDatePresence());
        r.setHoraireId(e.getHoraireId());
        r.setHeureArrivee(e.getHeureArrivee());
        r.setHeureDepart(e.getHeureDepart());
        r.setHeuresPrevues(e.getHeuresPrevues());
        r.setHeuresEffectuees(e.getHeuresEffectuees());
        r.setHeuresManquantes(e.getHeuresManquantes());
        r.setStatut(e.getStatut());
        r.setCommentaire(e.getCommentaire());
        r.setValidePar(e.getValidePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(Presence e) {
        return new OptionResponse(e.getId(), null, e.getStatut());
    }

    @Override
    public void applyDefaults(Presence e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(Presence e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(Presence e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "PRESENT";
    }

    @Override
    public Long entiteOf(Presence e) {
        return e.getEntiteId();
    }
}
