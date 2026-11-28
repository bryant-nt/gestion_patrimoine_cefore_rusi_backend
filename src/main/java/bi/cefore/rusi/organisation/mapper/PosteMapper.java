// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.mapper;

import bi.cefore.rusi.organisation.dto.request.PosteRequest;
import bi.cefore.rusi.organisation.dto.response.PosteResponse;
import bi.cefore.rusi.organisation.entity.Poste;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour postes.
 */
@Component
public class PosteMapper implements EntityMapper<Poste, PosteRequest, PosteResponse> {

    @Override
    public Poste toEntity(PosteRequest req) {
        Poste e = new Poste();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getServiceId() != null) {
            e.setServiceId(req.getServiceId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getNiveauHierarchique() != null) {
            e.setNiveauHierarchique(req.getNiveauHierarchique());
        }
        if (req.getEstResponsable() != null) {
            e.setEstResponsable(req.getEstResponsable());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(Poste e, PosteRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setServiceId(req.getServiceId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        e.setNiveauHierarchique(req.getNiveauHierarchique());
        if (req.getEstResponsable() != null) {
            e.setEstResponsable(req.getEstResponsable());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public PosteResponse toResponse(Poste e) {
        PosteResponse r = new PosteResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setServiceId(e.getServiceId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setNiveauHierarchique(e.getNiveauHierarchique());
        r.setEstResponsable(e.getEstResponsable());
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
    public OptionResponse toOption(Poste e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(Poste e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(Poste e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(Poste e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(Poste e) {
        return e.getEntiteId();
    }
}
