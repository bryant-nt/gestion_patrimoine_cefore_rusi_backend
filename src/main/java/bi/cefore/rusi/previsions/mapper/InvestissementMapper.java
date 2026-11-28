// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.mapper;

import bi.cefore.rusi.previsions.dto.request.InvestissementRequest;
import bi.cefore.rusi.previsions.dto.response.InvestissementResponse;
import bi.cefore.rusi.previsions.entity.Investissement;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour investissements.
 */
@Component
public class InvestissementMapper implements EntityMapper<Investissement, InvestissementRequest, InvestissementResponse> {

    @Override
    public Investissement toEntity(InvestissementRequest req) {
        Investissement e = new Investissement();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getProjetPrevisionId() != null) {
            e.setProjetPrevisionId(req.getProjetPrevisionId());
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
        if (req.getCategorieCoutId() != null) {
            e.setCategorieCoutId(req.getCategorieCoutId());
        }
        if (req.getQuantite() != null) {
            e.setQuantite(req.getQuantite());
        }
        if (req.getCoutUnitaire() != null) {
            e.setCoutUnitaire(req.getCoutUnitaire());
        }
        if (req.getCoutTotal() != null) {
            e.setCoutTotal(req.getCoutTotal());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getDateAcquisitionPrevue() != null) {
            e.setDateAcquisitionPrevue(req.getDateAcquisitionPrevue());
        }
        if (req.getDureeUtilisation() != null) {
            e.setDureeUtilisation(req.getDureeUtilisation());
        }
        if (req.getValeurResiduelle() != null) {
            e.setValeurResiduelle(req.getValeurResiduelle());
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
    public void updateEntity(Investissement e, InvestissementRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getProjetPrevisionId() != null) {
            e.setProjetPrevisionId(req.getProjetPrevisionId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        e.setCategorieCoutId(req.getCategorieCoutId());
        if (req.getQuantite() != null) {
            e.setQuantite(req.getQuantite());
        }
        if (req.getCoutUnitaire() != null) {
            e.setCoutUnitaire(req.getCoutUnitaire());
        }
        if (req.getCoutTotal() != null) {
            e.setCoutTotal(req.getCoutTotal());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        e.setDateAcquisitionPrevue(req.getDateAcquisitionPrevue());
        e.setDureeUtilisation(req.getDureeUtilisation());
        if (req.getValeurResiduelle() != null) {
            e.setValeurResiduelle(req.getValeurResiduelle());
        }
        e.setResponsableId(req.getResponsableId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public InvestissementResponse toResponse(Investissement e) {
        InvestissementResponse r = new InvestissementResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setProjetPrevisionId(e.getProjetPrevisionId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setCategorieCoutId(e.getCategorieCoutId());
        r.setQuantite(e.getQuantite());
        r.setCoutUnitaire(e.getCoutUnitaire());
        r.setCoutTotal(e.getCoutTotal());
        r.setDeviseId(e.getDeviseId());
        r.setDateAcquisitionPrevue(e.getDateAcquisitionPrevue());
        r.setDureeUtilisation(e.getDureeUtilisation());
        r.setValeurResiduelle(e.getValeurResiduelle());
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
    public OptionResponse toOption(Investissement e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(Investissement e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(Investissement e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(Investissement e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "PREVU";
    }

    @Override
    public Long entiteOf(Investissement e) {
        return e.getEntiteId();
    }
}
