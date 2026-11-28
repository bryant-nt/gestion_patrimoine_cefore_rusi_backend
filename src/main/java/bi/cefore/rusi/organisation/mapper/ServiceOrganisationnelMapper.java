// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.mapper;

import bi.cefore.rusi.organisation.dto.request.ServiceOrganisationnelRequest;
import bi.cefore.rusi.organisation.dto.response.ServiceOrganisationnelResponse;
import bi.cefore.rusi.organisation.entity.ServiceOrganisationnel;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour services.
 */
@Component
public class ServiceOrganisationnelMapper implements EntityMapper<ServiceOrganisationnel, ServiceOrganisationnelRequest, ServiceOrganisationnelResponse> {

    @Override
    public ServiceOrganisationnel toEntity(ServiceOrganisationnelRequest req) {
        ServiceOrganisationnel e = new ServiceOrganisationnel();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getServiceParentId() != null) {
            e.setServiceParentId(req.getServiceParentId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getResponsableId() != null) {
            e.setResponsableId(req.getResponsableId());
        }
        if (req.getDateCreation() != null) {
            e.setDateCreation(req.getDateCreation());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(ServiceOrganisationnel e, ServiceOrganisationnelRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setServiceParentId(req.getServiceParentId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        e.setDescription(req.getDescription());
        e.setResponsableId(req.getResponsableId());
        e.setDateCreation(req.getDateCreation());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public ServiceOrganisationnelResponse toResponse(ServiceOrganisationnel e) {
        ServiceOrganisationnelResponse r = new ServiceOrganisationnelResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setServiceParentId(e.getServiceParentId());
        r.setCode(e.getCode());
        r.setNom(e.getNom());
        r.setDescription(e.getDescription());
        r.setResponsableId(e.getResponsableId());
        r.setDateCreation(e.getDateCreation());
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
    public OptionResponse toOption(ServiceOrganisationnel e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getNom());
    }

    @Override
    public void applyDefaults(ServiceOrganisationnel e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(ServiceOrganisationnel e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(ServiceOrganisationnel e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(ServiceOrganisationnel e) {
        return e.getEntiteId();
    }
}
