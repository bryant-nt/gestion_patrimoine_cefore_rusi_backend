// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.mapper;

import bi.cefore.rusi.organisation.dto.request.DelegationRequest;
import bi.cefore.rusi.organisation.dto.response.DelegationResponse;
import bi.cefore.rusi.organisation.entity.Delegation;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour délégations.
 */
@Component
public class DelegationMapper implements EntityMapper<Delegation, DelegationRequest, DelegationResponse> {

    @Override
    public Delegation toEntity(DelegationRequest req) {
        Delegation e = new Delegation();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getDelegantId() != null) {
            e.setDelegantId(req.getDelegantId());
        }
        if (req.getDelegataireId() != null) {
            e.setDelegataireId(req.getDelegataireId());
        }
        if (req.getObjet() != null) {
            e.setObjet(req.getObjet());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getApprouvePar() != null) {
            e.setApprouvePar(req.getApprouvePar());
        }
        return e;
    }

    @Override
    public void updateEntity(Delegation e, DelegationRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getDelegantId() != null) {
            e.setDelegantId(req.getDelegantId());
        }
        if (req.getDelegataireId() != null) {
            e.setDelegataireId(req.getDelegataireId());
        }
        if (req.getObjet() != null) {
            e.setObjet(req.getObjet());
        }
        e.setDescription(req.getDescription());
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setApprouvePar(req.getApprouvePar());
    }

    @Override
    public DelegationResponse toResponse(Delegation e) {
        DelegationResponse r = new DelegationResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setDelegantId(e.getDelegantId());
        r.setDelegataireId(e.getDelegataireId());
        r.setObjet(e.getObjet());
        r.setDescription(e.getDescription());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setStatut(e.getStatut());
        r.setApprouvePar(e.getApprouvePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(Delegation e) {
        return new OptionResponse(e.getId(), null, e.getObjet());
    }

    @Override
    public void applyDefaults(Delegation e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateDebut() == null) {
            e.setDateDebut(LocalDateTime.now());
        }
        if (e.getDateFin() == null) {
            e.setDateFin(LocalDateTime.now());
        }
    }

    @Override
    public String statutOf(Delegation e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(Delegation e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "EN_ATTENTE";
    }

    @Override
    public Long entiteOf(Delegation e) {
        return e.getEntiteId();
    }
}
