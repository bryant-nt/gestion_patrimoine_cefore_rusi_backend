// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.mapper;

import bi.cefore.rusi.budget.dto.request.EngagementBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.EngagementBudgetaireResponse;
import bi.cefore.rusi.budget.entity.EngagementBudgetaire;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour engagements budgétaires.
 */
@Component
public class EngagementBudgetaireMapper implements EntityMapper<EngagementBudgetaire, EngagementBudgetaireRequest, EngagementBudgetaireResponse> {

    @Override
    public EngagementBudgetaire toEntity(EngagementBudgetaireRequest req) {
        EngagementBudgetaire e = new EngagementBudgetaire();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getLigneBudgetaireId() != null) {
            e.setLigneBudgetaireId(req.getLigneBudgetaireId());
        }
        if (req.getTiersId() != null) {
            e.setTiersId(req.getTiersId());
        }
        if (req.getProjetId() != null) {
            e.setProjetId(req.getProjetId());
        }
        if (req.getNumeroEngagement() != null) {
            e.setNumeroEngagement(req.getNumeroEngagement());
        }
        if (req.getDateEngagement() != null) {
            e.setDateEngagement(req.getDateEngagement());
        }
        if (req.getObjet() != null) {
            e.setObjet(req.getObjet());
        }
        if (req.getMontantEngage() != null) {
            e.setMontantEngage(req.getMontantEngage());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getReferenceExterne() != null) {
            e.setReferenceExterne(req.getReferenceExterne());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getDemandeurId() != null) {
            e.setDemandeurId(req.getDemandeurId());
        }
        if (req.getValidePar() != null) {
            e.setValidePar(req.getValidePar());
        }
        if (req.getDateValidation() != null) {
            e.setDateValidation(req.getDateValidation());
        }
        return e;
    }

    @Override
    public void updateEntity(EngagementBudgetaire e, EngagementBudgetaireRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        e.setLigneBudgetaireId(req.getLigneBudgetaireId());
        e.setTiersId(req.getTiersId());
        e.setProjetId(req.getProjetId());
        if (req.getNumeroEngagement() != null) {
            e.setNumeroEngagement(req.getNumeroEngagement());
        }
        if (req.getDateEngagement() != null) {
            e.setDateEngagement(req.getDateEngagement());
        }
        if (req.getObjet() != null) {
            e.setObjet(req.getObjet());
        }
        if (req.getMontantEngage() != null) {
            e.setMontantEngage(req.getMontantEngage());
        }
        e.setDeviseId(req.getDeviseId());
        e.setReferenceExterne(req.getReferenceExterne());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setDemandeurId(req.getDemandeurId());
        e.setValidePar(req.getValidePar());
        e.setDateValidation(req.getDateValidation());
    }

    @Override
    public EngagementBudgetaireResponse toResponse(EngagementBudgetaire e) {
        EngagementBudgetaireResponse r = new EngagementBudgetaireResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setLigneBudgetaireId(e.getLigneBudgetaireId());
        r.setTiersId(e.getTiersId());
        r.setProjetId(e.getProjetId());
        r.setNumeroEngagement(e.getNumeroEngagement());
        r.setDateEngagement(e.getDateEngagement());
        r.setObjet(e.getObjet());
        r.setMontantEngage(e.getMontantEngage());
        r.setDeviseId(e.getDeviseId());
        r.setReferenceExterne(e.getReferenceExterne());
        r.setStatut(e.getStatut());
        r.setDemandeurId(e.getDemandeurId());
        r.setValidePar(e.getValidePar());
        r.setDateValidation(e.getDateValidation());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(EngagementBudgetaire e) {
        return new OptionResponse(e.getId(), e.getNumeroEngagement(), e.getObjet());
    }

    @Override
    public void applyDefaults(EngagementBudgetaire e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
        if (e.getDemandeurId() == null) {
            e.setDemandeurId(ctx.utilisateurId());
        }
        if (e.getNumeroEngagement() == null || e.getNumeroEngagement().isBlank()) {
            e.setNumeroEngagement(ctx.prochainNumero("engagements_budgetaires"));
        }
    }

    @Override
    public String statutOf(EngagementBudgetaire e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(EngagementBudgetaire e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(EngagementBudgetaire e) {
        return e.getEntiteId();
    }
}
