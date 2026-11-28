// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.mapper;

import bi.cefore.rusi.organisation.dto.request.GroupeUtilisateurRequest;
import bi.cefore.rusi.organisation.dto.response.GroupeUtilisateurResponse;
import bi.cefore.rusi.organisation.entity.GroupeUtilisateur;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour groupes utilisateurs.
 */
@Component
public class GroupeUtilisateurMapper implements EntityMapper<GroupeUtilisateur, GroupeUtilisateurRequest, GroupeUtilisateurResponse> {

    @Override
    public GroupeUtilisateur toEntity(GroupeUtilisateurRequest req) {
        GroupeUtilisateur e = new GroupeUtilisateur();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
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
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(GroupeUtilisateur e, GroupeUtilisateurRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        e.setDescription(req.getDescription());
        e.setResponsableId(req.getResponsableId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public GroupeUtilisateurResponse toResponse(GroupeUtilisateur e) {
        GroupeUtilisateurResponse r = new GroupeUtilisateurResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setNom(e.getNom());
        r.setDescription(e.getDescription());
        r.setResponsableId(e.getResponsableId());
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
    public OptionResponse toOption(GroupeUtilisateur e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getNom());
    }

    @Override
    public void applyDefaults(GroupeUtilisateur e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(GroupeUtilisateur e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(GroupeUtilisateur e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(GroupeUtilisateur e) {
        return e.getEntiteId();
    }
}
