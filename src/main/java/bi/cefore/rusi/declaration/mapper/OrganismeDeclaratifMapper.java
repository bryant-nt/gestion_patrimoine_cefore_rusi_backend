// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.mapper;

import bi.cefore.rusi.declaration.dto.request.OrganismeDeclaratifRequest;
import bi.cefore.rusi.declaration.dto.response.OrganismeDeclaratifResponse;
import bi.cefore.rusi.declaration.entity.OrganismeDeclaratif;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour organismes declaratifs.
 */
@Component
public class OrganismeDeclaratifMapper implements EntityMapper<OrganismeDeclaratif, OrganismeDeclaratifRequest, OrganismeDeclaratifResponse> {

    @Override
    public OrganismeDeclaratif toEntity(OrganismeDeclaratifRequest req) {
        OrganismeDeclaratif e = new OrganismeDeclaratif();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        if (req.getTypeOrganisme() != null) {
            e.setTypeOrganisme(req.getTypeOrganisme());
        }
        if (req.getNumeroIdentification() != null) {
            e.setNumeroIdentification(req.getNumeroIdentification());
        }
        if (req.getAdresse() != null) {
            e.setAdresse(req.getAdresse());
        }
        if (req.getVille() != null) {
            e.setVille(req.getVille());
        }
        if (req.getPays() != null) {
            e.setPays(req.getPays());
        }
        if (req.getTelephone() != null) {
            e.setTelephone(req.getTelephone());
        }
        if (req.getEmail() != null) {
            e.setEmail(req.getEmail());
        }
        if (req.getSiteWeb() != null) {
            e.setSiteWeb(req.getSiteWeb());
        }
        if (req.getPersonneContact() != null) {
            e.setPersonneContact(req.getPersonneContact());
        }
        if (req.getObservations() != null) {
            e.setObservations(req.getObservations());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        return e;
    }

    @Override
    public void updateEntity(OrganismeDeclaratif e, OrganismeDeclaratifRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        if (req.getTypeOrganisme() != null) {
            e.setTypeOrganisme(req.getTypeOrganisme());
        }
        e.setNumeroIdentification(req.getNumeroIdentification());
        e.setAdresse(req.getAdresse());
        e.setVille(req.getVille());
        e.setPays(req.getPays());
        e.setTelephone(req.getTelephone());
        e.setEmail(req.getEmail());
        e.setSiteWeb(req.getSiteWeb());
        e.setPersonneContact(req.getPersonneContact());
        e.setObservations(req.getObservations());
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
    }

    @Override
    public OrganismeDeclaratifResponse toResponse(OrganismeDeclaratif e) {
        OrganismeDeclaratifResponse r = new OrganismeDeclaratifResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setNom(e.getNom());
        r.setTypeOrganisme(e.getTypeOrganisme());
        r.setNumeroIdentification(e.getNumeroIdentification());
        r.setAdresse(e.getAdresse());
        r.setVille(e.getVille());
        r.setPays(e.getPays());
        r.setTelephone(e.getTelephone());
        r.setEmail(e.getEmail());
        r.setSiteWeb(e.getSiteWeb());
        r.setPersonneContact(e.getPersonneContact());
        r.setObservations(e.getObservations());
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
    public OptionResponse toOption(OrganismeDeclaratif e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getNom());
    }

    @Override
    public void applyDefaults(OrganismeDeclaratif e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(OrganismeDeclaratif e) {
        return e.getEntiteId();
    }
}
