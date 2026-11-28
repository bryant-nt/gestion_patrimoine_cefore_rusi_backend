// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.BaremePaieRequest;
import bi.cefore.rusi.paie.dto.response.BaremePaieResponse;
import bi.cefore.rusi.paie.entity.BaremePaie;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour barèmes paie.
 */
@Component
public class BaremePaieMapper implements EntityMapper<BaremePaie, BaremePaieRequest, BaremePaieResponse> {

    @Override
    public BaremePaie toEntity(BaremePaieRequest req) {
        BaremePaie e = new BaremePaie();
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
        if (req.getTypeBareme() != null) {
            e.setTypeBareme(req.getTypeBareme());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getDateDebutApplication() != null) {
            e.setDateDebutApplication(req.getDateDebutApplication());
        }
        if (req.getDateFinApplication() != null) {
            e.setDateFinApplication(req.getDateFinApplication());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(BaremePaie e, BaremePaieRequest req) {
        e.setEntiteId(req.getEntiteId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        if (req.getTypeBareme() != null) {
            e.setTypeBareme(req.getTypeBareme());
        }
        e.setDeviseId(req.getDeviseId());
        if (req.getDateDebutApplication() != null) {
            e.setDateDebutApplication(req.getDateDebutApplication());
        }
        e.setDateFinApplication(req.getDateFinApplication());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public BaremePaieResponse toResponse(BaremePaie e) {
        BaremePaieResponse r = new BaremePaieResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setTypeBareme(e.getTypeBareme());
        r.setDeviseId(e.getDeviseId());
        r.setDateDebutApplication(e.getDateDebutApplication());
        r.setDateFinApplication(e.getDateFinApplication());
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
    public OptionResponse toOption(BaremePaie e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(BaremePaie e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(BaremePaie e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(BaremePaie e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(BaremePaie e) {
        return e.getEntiteId();
    }
}
