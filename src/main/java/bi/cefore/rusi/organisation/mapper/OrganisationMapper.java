// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.mapper;

import bi.cefore.rusi.organisation.dto.request.OrganisationRequest;
import bi.cefore.rusi.organisation.dto.response.OrganisationResponse;
import bi.cefore.rusi.organisation.entity.Organisation;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour organisations.
 */
@Component
public class OrganisationMapper implements EntityMapper<Organisation, OrganisationRequest, OrganisationResponse> {

    @Override
    public Organisation toEntity(OrganisationRequest req) {
        Organisation e = new Organisation();
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        if (req.getSigle() != null) {
            e.setSigle(req.getSigle());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getAdresse() != null) {
            e.setAdresse(req.getAdresse());
        }
        if (req.getTelephone() != null) {
            e.setTelephone(req.getTelephone());
        }
        if (req.getEmail() != null) {
            e.setEmail(req.getEmail());
        }
        if (req.getPays() != null) {
            e.setPays(req.getPays());
        }
        if (req.getLogo() != null) {
            e.setLogo(req.getLogo());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(Organisation e, OrganisationRequest req) {
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        e.setSigle(req.getSigle());
        e.setDescription(req.getDescription());
        e.setAdresse(req.getAdresse());
        e.setTelephone(req.getTelephone());
        e.setEmail(req.getEmail());
        e.setPays(req.getPays());
        e.setLogo(req.getLogo());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public OrganisationResponse toResponse(Organisation e) {
        OrganisationResponse r = new OrganisationResponse();
        r.setId(e.getId());
        r.setCode(e.getCode());
        r.setNom(e.getNom());
        r.setSigle(e.getSigle());
        r.setDescription(e.getDescription());
        r.setAdresse(e.getAdresse());
        r.setTelephone(e.getTelephone());
        r.setEmail(e.getEmail());
        r.setPays(e.getPays());
        r.setLogo(e.getLogo());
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
    public OptionResponse toOption(Organisation e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getNom());
    }

    @Override
    public void applyDefaults(Organisation e, AutoFillContext ctx) {

    }

    @Override
    public String statutOf(Organisation e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(Organisation e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }
}
