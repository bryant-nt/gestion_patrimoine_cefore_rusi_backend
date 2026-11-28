// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.mapper;

import bi.cefore.rusi.budget.dto.request.PrevisionBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.PrevisionBudgetaireResponse;
import bi.cefore.rusi.budget.entity.PrevisionBudgetaire;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour prévisions budgétaires.
 */
@Component
public class PrevisionBudgetaireMapper implements EntityMapper<PrevisionBudgetaire, PrevisionBudgetaireRequest, PrevisionBudgetaireResponse> {

    @Override
    public PrevisionBudgetaire toEntity(PrevisionBudgetaireRequest req) {
        PrevisionBudgetaire e = new PrevisionBudgetaire();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getLigneBudgetaireId() != null) {
            e.setLigneBudgetaireId(req.getLigneBudgetaireId());
        }
        if (req.getProjetId() != null) {
            e.setProjetId(req.getProjetId());
        }
        if (req.getDatePrevision() != null) {
            e.setDatePrevision(req.getDatePrevision());
        }
        if (req.getPeriode() != null) {
            e.setPeriode(req.getPeriode());
        }
        if (req.getMontantPrevu() != null) {
            e.setMontantPrevu(req.getMontantPrevu());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getVersionPrevision() != null) {
            e.setVersionPrevision(req.getVersionPrevision());
        }
        if (req.getHypothese() != null) {
            e.setHypothese(req.getHypothese());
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
    public void updateEntity(PrevisionBudgetaire e, PrevisionBudgetaireRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        e.setLigneBudgetaireId(req.getLigneBudgetaireId());
        e.setProjetId(req.getProjetId());
        if (req.getDatePrevision() != null) {
            e.setDatePrevision(req.getDatePrevision());
        }
        e.setPeriode(req.getPeriode());
        if (req.getMontantPrevu() != null) {
            e.setMontantPrevu(req.getMontantPrevu());
        }
        e.setDeviseId(req.getDeviseId());
        if (req.getVersionPrevision() != null) {
            e.setVersionPrevision(req.getVersionPrevision());
        }
        e.setHypothese(req.getHypothese());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setCreePar(req.getCreePar());
    }

    @Override
    public PrevisionBudgetaireResponse toResponse(PrevisionBudgetaire e) {
        PrevisionBudgetaireResponse r = new PrevisionBudgetaireResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setLigneBudgetaireId(e.getLigneBudgetaireId());
        r.setProjetId(e.getProjetId());
        r.setDatePrevision(e.getDatePrevision());
        r.setPeriode(e.getPeriode());
        r.setMontantPrevu(e.getMontantPrevu());
        r.setDeviseId(e.getDeviseId());
        r.setVersionPrevision(e.getVersionPrevision());
        r.setHypothese(e.getHypothese());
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
    public OptionResponse toOption(PrevisionBudgetaire e) {
        return new OptionResponse(e.getId(), null, e.getPeriode());
    }

    @Override
    public void applyDefaults(PrevisionBudgetaire e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
        if (e.getCreePar() == null) {
            e.setCreePar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(PrevisionBudgetaire e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(PrevisionBudgetaire e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(PrevisionBudgetaire e) {
        return e.getEntiteId();
    }
}
