// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.CotisationPaieRequest;
import bi.cefore.rusi.paie.dto.response.CotisationPaieResponse;
import bi.cefore.rusi.paie.entity.CotisationPaie;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour cotisations paie.
 */
@Component
public class CotisationPaieMapper implements EntityMapper<CotisationPaie, CotisationPaieRequest, CotisationPaieResponse> {

    @Override
    public CotisationPaie toEntity(CotisationPaieRequest req) {
        CotisationPaie e = new CotisationPaie();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getBulletinPaieId() != null) {
            e.setBulletinPaieId(req.getBulletinPaieId());
        }
        if (req.getTauxCotisationId() != null) {
            e.setTauxCotisationId(req.getTauxCotisationId());
        }
        if (req.getOrganismeId() != null) {
            e.setOrganismeId(req.getOrganismeId());
        }
        if (req.getBaseCotisation() != null) {
            e.setBaseCotisation(req.getBaseCotisation());
        }
        if (req.getTauxSalarial() != null) {
            e.setTauxSalarial(req.getTauxSalarial());
        }
        if (req.getMontantSalarial() != null) {
            e.setMontantSalarial(req.getMontantSalarial());
        }
        if (req.getTauxPatronal() != null) {
            e.setTauxPatronal(req.getTauxPatronal());
        }
        if (req.getMontantPatronal() != null) {
            e.setMontantPatronal(req.getMontantPatronal());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        return e;
    }

    @Override
    public void updateEntity(CotisationPaie e, CotisationPaieRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getBulletinPaieId() != null) {
            e.setBulletinPaieId(req.getBulletinPaieId());
        }
        if (req.getTauxCotisationId() != null) {
            e.setTauxCotisationId(req.getTauxCotisationId());
        }
        e.setOrganismeId(req.getOrganismeId());
        if (req.getBaseCotisation() != null) {
            e.setBaseCotisation(req.getBaseCotisation());
        }
        if (req.getTauxSalarial() != null) {
            e.setTauxSalarial(req.getTauxSalarial());
        }
        if (req.getMontantSalarial() != null) {
            e.setMontantSalarial(req.getMontantSalarial());
        }
        if (req.getTauxPatronal() != null) {
            e.setTauxPatronal(req.getTauxPatronal());
        }
        if (req.getMontantPatronal() != null) {
            e.setMontantPatronal(req.getMontantPatronal());
        }
        e.setDeviseId(req.getDeviseId());
    }

    @Override
    public CotisationPaieResponse toResponse(CotisationPaie e) {
        CotisationPaieResponse r = new CotisationPaieResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setBulletinPaieId(e.getBulletinPaieId());
        r.setTauxCotisationId(e.getTauxCotisationId());
        r.setOrganismeId(e.getOrganismeId());
        r.setBaseCotisation(e.getBaseCotisation());
        r.setTauxSalarial(e.getTauxSalarial());
        r.setMontantSalarial(e.getMontantSalarial());
        r.setTauxPatronal(e.getTauxPatronal());
        r.setMontantPatronal(e.getMontantPatronal());
        r.setDeviseId(e.getDeviseId());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(CotisationPaie e) {
        return new OptionResponse(e.getId(), null, "#" + e.getId());
    }

    @Override
    public void applyDefaults(CotisationPaie e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(CotisationPaie e) {
        return e.getEntiteId();
    }
}
