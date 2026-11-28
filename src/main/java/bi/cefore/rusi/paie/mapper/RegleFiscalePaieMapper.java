// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.RegleFiscalePaieRequest;
import bi.cefore.rusi.paie.dto.response.RegleFiscalePaieResponse;
import bi.cefore.rusi.paie.entity.RegleFiscalePaie;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour règles fiscales paie.
 */
@Component
public class RegleFiscalePaieMapper implements EntityMapper<RegleFiscalePaie, RegleFiscalePaieRequest, RegleFiscalePaieResponse> {

    @Override
    public RegleFiscalePaie toEntity(RegleFiscalePaieRequest req) {
        RegleFiscalePaie e = new RegleFiscalePaie();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeImpot() != null) {
            e.setTypeImpot(req.getTypeImpot());
        }
        if (req.getBaremeId() != null) {
            e.setBaremeId(req.getBaremeId());
        }
        if (req.getBaseImposable() != null) {
            e.setBaseImposable(req.getBaseImposable());
        }
        if (req.getTauxFixe() != null) {
            e.setTauxFixe(req.getTauxFixe());
        }
        if (req.getMontantAbattement() != null) {
            e.setMontantAbattement(req.getMontantAbattement());
        }
        if (req.getMontantPlafond() != null) {
            e.setMontantPlafond(req.getMontantPlafond());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(RegleFiscalePaie e, RegleFiscalePaieRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeImpot() != null) {
            e.setTypeImpot(req.getTypeImpot());
        }
        e.setBaremeId(req.getBaremeId());
        e.setBaseImposable(req.getBaseImposable());
        e.setTauxFixe(req.getTauxFixe());
        e.setMontantAbattement(req.getMontantAbattement());
        e.setMontantPlafond(req.getMontantPlafond());
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        e.setDateFin(req.getDateFin());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public RegleFiscalePaieResponse toResponse(RegleFiscalePaie e) {
        RegleFiscalePaieResponse r = new RegleFiscalePaieResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setTypeImpot(e.getTypeImpot());
        r.setBaremeId(e.getBaremeId());
        r.setBaseImposable(e.getBaseImposable());
        r.setTauxFixe(e.getTauxFixe());
        r.setMontantAbattement(e.getMontantAbattement());
        r.setMontantPlafond(e.getMontantPlafond());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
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
    public OptionResponse toOption(RegleFiscalePaie e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(RegleFiscalePaie e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(RegleFiscalePaie e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(RegleFiscalePaie e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIVE";
    }

    @Override
    public Long entiteOf(RegleFiscalePaie e) {
        return e.getEntiteId();
    }
}
