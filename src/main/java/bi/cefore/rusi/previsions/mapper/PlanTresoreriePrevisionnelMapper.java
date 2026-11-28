// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.mapper;

import bi.cefore.rusi.previsions.dto.request.PlanTresoreriePrevisionnelRequest;
import bi.cefore.rusi.previsions.dto.response.PlanTresoreriePrevisionnelResponse;
import bi.cefore.rusi.previsions.entity.PlanTresoreriePrevisionnel;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour plans trésorerie prévisionnels.
 */
@Component
public class PlanTresoreriePrevisionnelMapper implements EntityMapper<PlanTresoreriePrevisionnel, PlanTresoreriePrevisionnelRequest, PlanTresoreriePrevisionnelResponse> {

    @Override
    public PlanTresoreriePrevisionnel toEntity(PlanTresoreriePrevisionnelRequest req) {
        PlanTresoreriePrevisionnel e = new PlanTresoreriePrevisionnel();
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
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getPeriodicite() != null) {
            e.setPeriodicite(req.getPeriodicite());
        }
        if (req.getSoldeInitial() != null) {
            e.setSoldeInitial(req.getSoldeInitial());
        }
        if (req.getTotalEncaissements() != null) {
            e.setTotalEncaissements(req.getTotalEncaissements());
        }
        if (req.getTotalDecaissements() != null) {
            e.setTotalDecaissements(req.getTotalDecaissements());
        }
        if (req.getSoldeFinalPrevisionnel() != null) {
            e.setSoldeFinalPrevisionnel(req.getSoldeFinalPrevisionnel());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getCreePar() != null) {
            e.setCreePar(req.getCreePar());
        }
        if (req.getValidePar() != null) {
            e.setValidePar(req.getValidePar());
        }
        if (req.getNumeroVersion() != null) {
            e.setNumeroVersion(req.getNumeroVersion());
        }
        return e;
    }

    @Override
    public void updateEntity(PlanTresoreriePrevisionnel e, PlanTresoreriePrevisionnelRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setProjetPrevisionId(req.getProjetPrevisionId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getPeriodicite() != null) {
            e.setPeriodicite(req.getPeriodicite());
        }
        if (req.getSoldeInitial() != null) {
            e.setSoldeInitial(req.getSoldeInitial());
        }
        if (req.getTotalEncaissements() != null) {
            e.setTotalEncaissements(req.getTotalEncaissements());
        }
        if (req.getTotalDecaissements() != null) {
            e.setTotalDecaissements(req.getTotalDecaissements());
        }
        if (req.getSoldeFinalPrevisionnel() != null) {
            e.setSoldeFinalPrevisionnel(req.getSoldeFinalPrevisionnel());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setCreePar(req.getCreePar());
        e.setValidePar(req.getValidePar());
        if (req.getNumeroVersion() != null) {
            e.setNumeroVersion(req.getNumeroVersion());
        }
    }

    @Override
    public PlanTresoreriePrevisionnelResponse toResponse(PlanTresoreriePrevisionnel e) {
        PlanTresoreriePrevisionnelResponse r = new PlanTresoreriePrevisionnelResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setProjetPrevisionId(e.getProjetPrevisionId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setPeriodicite(e.getPeriodicite());
        r.setSoldeInitial(e.getSoldeInitial());
        r.setTotalEncaissements(e.getTotalEncaissements());
        r.setTotalDecaissements(e.getTotalDecaissements());
        r.setSoldeFinalPrevisionnel(e.getSoldeFinalPrevisionnel());
        r.setDeviseId(e.getDeviseId());
        r.setStatut(e.getStatut());
        r.setCreePar(e.getCreePar());
        r.setValidePar(e.getValidePar());
        r.setNumeroVersion(e.getNumeroVersion());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(PlanTresoreriePrevisionnel e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(PlanTresoreriePrevisionnel e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getCreePar() == null) {
            e.setCreePar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(PlanTresoreriePrevisionnel e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(PlanTresoreriePrevisionnel e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(PlanTresoreriePrevisionnel e) {
        return e.getEntiteId();
    }
}
