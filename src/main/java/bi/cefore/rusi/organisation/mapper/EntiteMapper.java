// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.mapper;

import bi.cefore.rusi.organisation.dto.request.EntiteRequest;
import bi.cefore.rusi.organisation.dto.response.EntiteResponse;
import bi.cefore.rusi.organisation.entity.Entite;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour entités.
 */
@Component
public class EntiteMapper implements EntityMapper<Entite, EntiteRequest, EntiteResponse> {

    @Override
    public Entite toEntity(EntiteRequest req) {
        Entite e = new Entite();
        if (req.getOrganisationId() != null) {
            e.setOrganisationId(req.getOrganisationId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        if (req.getSigle() != null) {
            e.setSigle(req.getSigle());
        }
        if (req.getTypeEntite() != null) {
            e.setTypeEntite(req.getTypeEntite());
        }
        if (req.getEntiteParentId() != null) {
            e.setEntiteParentId(req.getEntiteParentId());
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
        if (req.getDeviseBaseId() != null) {
            e.setDeviseBaseId(req.getDeviseBaseId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(Entite e, EntiteRequest req) {
        if (req.getOrganisationId() != null) {
            e.setOrganisationId(req.getOrganisationId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        e.setSigle(req.getSigle());
        if (req.getTypeEntite() != null) {
            e.setTypeEntite(req.getTypeEntite());
        }
        e.setEntiteParentId(req.getEntiteParentId());
        e.setAdresse(req.getAdresse());
        e.setTelephone(req.getTelephone());
        e.setEmail(req.getEmail());
        e.setDeviseBaseId(req.getDeviseBaseId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public EntiteResponse toResponse(Entite e) {
        EntiteResponse r = new EntiteResponse();
        r.setId(e.getId());
        r.setOrganisationId(e.getOrganisationId());
        r.setCode(e.getCode());
        r.setNom(e.getNom());
        r.setSigle(e.getSigle());
        r.setTypeEntite(e.getTypeEntite());
        r.setEntiteParentId(e.getEntiteParentId());
        r.setAdresse(e.getAdresse());
        r.setTelephone(e.getTelephone());
        r.setEmail(e.getEmail());
        r.setDeviseBaseId(e.getDeviseBaseId());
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
    public OptionResponse toOption(Entite e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getNom());
    }

    @Override
    public void applyDefaults(Entite e, AutoFillContext ctx) {

    }

    @Override
    public String statutOf(Entite e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(Entite e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }
}
