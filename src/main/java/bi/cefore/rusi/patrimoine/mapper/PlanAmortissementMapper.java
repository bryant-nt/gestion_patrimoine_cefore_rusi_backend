// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.mapper;

import bi.cefore.rusi.patrimoine.dto.request.PlanAmortissementRequest;
import bi.cefore.rusi.patrimoine.dto.response.PlanAmortissementResponse;
import bi.cefore.rusi.patrimoine.entity.PlanAmortissement;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour plans amortissement.
 */
@Component
public class PlanAmortissementMapper implements EntityMapper<PlanAmortissement, PlanAmortissementRequest, PlanAmortissementResponse> {

    @Override
    public PlanAmortissement toEntity(PlanAmortissementRequest req) {
        PlanAmortissement e = new PlanAmortissement();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getImmobilisationId() != null) {
            e.setImmobilisationId(req.getImmobilisationId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getCodePlan() != null) {
            e.setCodePlan(req.getCodePlan());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getMethodeAmortissement() != null) {
            e.setMethodeAmortissement(req.getMethodeAmortissement());
        }
        if (req.getBaseAmortissable() != null) {
            e.setBaseAmortissable(req.getBaseAmortissable());
        }
        if (req.getValeurResiduelle() != null) {
            e.setValeurResiduelle(req.getValeurResiduelle());
        }
        if (req.getDureeMois() != null) {
            e.setDureeMois(req.getDureeMois());
        }
        if (req.getTauxAnnuel() != null) {
            e.setTauxAnnuel(req.getTauxAnnuel());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFinPrevue() != null) {
            e.setDateFinPrevue(req.getDateFinPrevue());
        }
        if (req.getPeriodicite() != null) {
            e.setPeriodicite(req.getPeriodicite());
        }
        if (req.getMontantAmortissementPrevisionnel() != null) {
            e.setMontantAmortissementPrevisionnel(req.getMontantAmortissementPrevisionnel());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getCreePar() != null) {
            e.setCreePar(req.getCreePar());
        }
        return e;
    }

    @Override
    public void updateEntity(PlanAmortissement e, PlanAmortissementRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getImmobilisationId() != null) {
            e.setImmobilisationId(req.getImmobilisationId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getCodePlan() != null) {
            e.setCodePlan(req.getCodePlan());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getMethodeAmortissement() != null) {
            e.setMethodeAmortissement(req.getMethodeAmortissement());
        }
        if (req.getBaseAmortissable() != null) {
            e.setBaseAmortissable(req.getBaseAmortissable());
        }
        if (req.getValeurResiduelle() != null) {
            e.setValeurResiduelle(req.getValeurResiduelle());
        }
        if (req.getDureeMois() != null) {
            e.setDureeMois(req.getDureeMois());
        }
        e.setTauxAnnuel(req.getTauxAnnuel());
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        e.setDateFinPrevue(req.getDateFinPrevue());
        if (req.getPeriodicite() != null) {
            e.setPeriodicite(req.getPeriodicite());
        }
        if (req.getMontantAmortissementPrevisionnel() != null) {
            e.setMontantAmortissementPrevisionnel(req.getMontantAmortissementPrevisionnel());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getCreePar() != null) {
            e.setCreePar(req.getCreePar());
        }
    }

    @Override
    public PlanAmortissementResponse toResponse(PlanAmortissement e) {
        PlanAmortissementResponse r = new PlanAmortissementResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setImmobilisationId(e.getImmobilisationId());
        r.setExerciceComptableId(e.getExerciceComptableId());
        r.setCodePlan(e.getCodePlan());
        r.setLibelle(e.getLibelle());
        r.setMethodeAmortissement(e.getMethodeAmortissement());
        r.setBaseAmortissable(e.getBaseAmortissable());
        r.setValeurResiduelle(e.getValeurResiduelle());
        r.setDureeMois(e.getDureeMois());
        r.setTauxAnnuel(e.getTauxAnnuel());
        r.setDateDebut(e.getDateDebut());
        r.setDateFinPrevue(e.getDateFinPrevue());
        r.setPeriodicite(e.getPeriodicite());
        r.setMontantAmortissementPrevisionnel(e.getMontantAmortissementPrevisionnel());
        r.setStatut(e.getStatut());
        r.setCreePar(e.getCreePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(PlanAmortissement e) {
        return new OptionResponse(e.getId(), null, e.getLibelle());
    }

    @Override
    public void applyDefaults(PlanAmortissement e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceComptableId() == null) {
            e.setExerciceComptableId(ctx.exerciceComptableId());
        }
        if (e.getCreePar() == null) {
            e.setCreePar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(PlanAmortissement e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(PlanAmortissement e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(PlanAmortissement e) {
        return e.getEntiteId();
    }
}
