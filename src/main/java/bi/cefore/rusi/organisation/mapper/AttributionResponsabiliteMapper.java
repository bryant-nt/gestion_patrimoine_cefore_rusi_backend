// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.mapper;

import bi.cefore.rusi.organisation.dto.request.AttributionResponsabiliteRequest;
import bi.cefore.rusi.organisation.dto.response.AttributionResponsabiliteResponse;
import bi.cefore.rusi.organisation.entity.AttributionResponsabilite;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour attributions responsabilités.
 */
@Component
public class AttributionResponsabiliteMapper implements EntityMapper<AttributionResponsabilite, AttributionResponsabiliteRequest, AttributionResponsabiliteResponse> {

    @Override
    public AttributionResponsabilite toEntity(AttributionResponsabiliteRequest req) {
        AttributionResponsabilite e = new AttributionResponsabilite();
        if (req.getResponsabiliteId() != null) {
            e.setResponsabiliteId(req.getResponsabiliteId());
        }
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getServiceId() != null) {
            e.setServiceId(req.getServiceId());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getAttribuePar() != null) {
            e.setAttribuePar(req.getAttribuePar());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(AttributionResponsabilite e, AttributionResponsabiliteRequest req) {
        if (req.getResponsabiliteId() != null) {
            e.setResponsabiliteId(req.getResponsabiliteId());
        }
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setServiceId(req.getServiceId());
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        e.setDateFin(req.getDateFin());
        e.setAttribuePar(req.getAttribuePar());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public AttributionResponsabiliteResponse toResponse(AttributionResponsabilite e) {
        AttributionResponsabiliteResponse r = new AttributionResponsabiliteResponse();
        r.setId(e.getId());
        r.setResponsabiliteId(e.getResponsabiliteId());
        r.setUtilisateurId(e.getUtilisateurId());
        r.setEntiteId(e.getEntiteId());
        r.setServiceId(e.getServiceId());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setAttribuePar(e.getAttribuePar());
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
    public OptionResponse toOption(AttributionResponsabilite e) {
        return new OptionResponse(e.getId(), null, e.getStatut());
    }

    @Override
    public void applyDefaults(AttributionResponsabilite e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(AttributionResponsabilite e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(AttributionResponsabilite e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIVE";
    }

    @Override
    public Long entiteOf(AttributionResponsabilite e) {
        return e.getEntiteId();
    }
}
