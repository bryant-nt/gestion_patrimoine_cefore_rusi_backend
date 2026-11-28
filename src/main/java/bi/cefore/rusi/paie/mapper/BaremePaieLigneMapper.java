// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.BaremePaieLigneRequest;
import bi.cefore.rusi.paie.dto.response.BaremePaieLigneResponse;
import bi.cefore.rusi.paie.entity.BaremePaieLigne;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour barèmes paie lignes.
 */
@Component
public class BaremePaieLigneMapper implements EntityMapper<BaremePaieLigne, BaremePaieLigneRequest, BaremePaieLigneResponse> {

    @Override
    public BaremePaieLigne toEntity(BaremePaieLigneRequest req) {
        BaremePaieLigne e = new BaremePaieLigne();
        if (req.getBaremeId() != null) {
            e.setBaremeId(req.getBaremeId());
        }
        if (req.getNumeroTranche() != null) {
            e.setNumeroTranche(req.getNumeroTranche());
        }
        if (req.getBorneInferieure() != null) {
            e.setBorneInferieure(req.getBorneInferieure());
        }
        if (req.getBorneSuperieure() != null) {
            e.setBorneSuperieure(req.getBorneSuperieure());
        }
        if (req.getTaux() != null) {
            e.setTaux(req.getTaux());
        }
        if (req.getMontantFixe() != null) {
            e.setMontantFixe(req.getMontantFixe());
        }
        if (req.getMontantDeduction() != null) {
            e.setMontantDeduction(req.getMontantDeduction());
        }
        if (req.getFormule() != null) {
            e.setFormule(req.getFormule());
        }
        return e;
    }

    @Override
    public void updateEntity(BaremePaieLigne e, BaremePaieLigneRequest req) {
        if (req.getBaremeId() != null) {
            e.setBaremeId(req.getBaremeId());
        }
        if (req.getNumeroTranche() != null) {
            e.setNumeroTranche(req.getNumeroTranche());
        }
        if (req.getBorneInferieure() != null) {
            e.setBorneInferieure(req.getBorneInferieure());
        }
        e.setBorneSuperieure(req.getBorneSuperieure());
        e.setTaux(req.getTaux());
        e.setMontantFixe(req.getMontantFixe());
        e.setMontantDeduction(req.getMontantDeduction());
        e.setFormule(req.getFormule());
    }

    @Override
    public BaremePaieLigneResponse toResponse(BaremePaieLigne e) {
        BaremePaieLigneResponse r = new BaremePaieLigneResponse();
        r.setId(e.getId());
        r.setBaremeId(e.getBaremeId());
        r.setNumeroTranche(e.getNumeroTranche());
        r.setBorneInferieure(e.getBorneInferieure());
        r.setBorneSuperieure(e.getBorneSuperieure());
        r.setTaux(e.getTaux());
        r.setMontantFixe(e.getMontantFixe());
        r.setMontantDeduction(e.getMontantDeduction());
        r.setFormule(e.getFormule());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(BaremePaieLigne e) {
        return new OptionResponse(e.getId(), null, e.getFormule());
    }

    @Override
    public void applyDefaults(BaremePaieLigne e, AutoFillContext ctx) {

    }
}
