// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.mapper;

import bi.cefore.rusi.rh.dto.request.FonctionPersonnelRequest;
import bi.cefore.rusi.rh.dto.response.FonctionPersonnelResponse;
import bi.cefore.rusi.rh.entity.FonctionPersonnel;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour fonctions personnel.
 */
@Component
public class FonctionPersonnelMapper implements EntityMapper<FonctionPersonnel, FonctionPersonnelRequest, FonctionPersonnelResponse> {

    @Override
    public FonctionPersonnel toEntity(FonctionPersonnelRequest req) {
        FonctionPersonnel e = new FonctionPersonnel();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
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
        if (req.getNiveauResponsabilite() != null) {
            e.setNiveauResponsabilite(req.getNiveauResponsabilite());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        return e;
    }

    @Override
    public void updateEntity(FonctionPersonnel e, FonctionPersonnelRequest req) {
        e.setEntiteId(req.getEntiteId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        e.setNiveauResponsabilite(req.getNiveauResponsabilite());
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
    }

    @Override
    public FonctionPersonnelResponse toResponse(FonctionPersonnel e) {
        FonctionPersonnelResponse r = new FonctionPersonnelResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setNiveauResponsabilite(e.getNiveauResponsabilite());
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
    public OptionResponse toOption(FonctionPersonnel e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(FonctionPersonnel e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(FonctionPersonnel e) {
        return e.getEntiteId();
    }
}
