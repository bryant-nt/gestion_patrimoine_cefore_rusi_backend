// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.mapper;

import bi.cefore.rusi.budget.dto.request.LiquidationBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.LiquidationBudgetaireResponse;
import bi.cefore.rusi.budget.entity.LiquidationBudgetaire;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour liquidations budgétaires.
 */
@Component
public class LiquidationBudgetaireMapper implements EntityMapper<LiquidationBudgetaire, LiquidationBudgetaireRequest, LiquidationBudgetaireResponse> {

    @Override
    public LiquidationBudgetaire toEntity(LiquidationBudgetaireRequest req) {
        LiquidationBudgetaire e = new LiquidationBudgetaire();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getEngagementId() != null) {
            e.setEngagementId(req.getEngagementId());
        }
        if (req.getLigneBudgetaireId() != null) {
            e.setLigneBudgetaireId(req.getLigneBudgetaireId());
        }
        if (req.getTiersId() != null) {
            e.setTiersId(req.getTiersId());
        }
        if (req.getNumeroLiquidation() != null) {
            e.setNumeroLiquidation(req.getNumeroLiquidation());
        }
        if (req.getDateLiquidation() != null) {
            e.setDateLiquidation(req.getDateLiquidation());
        }
        if (req.getObjet() != null) {
            e.setObjet(req.getObjet());
        }
        if (req.getMontantDemande() != null) {
            e.setMontantDemande(req.getMontantDemande());
        }
        if (req.getMontantLiquide() != null) {
            e.setMontantLiquide(req.getMontantLiquide());
        }
        if (req.getReferenceJustificative() != null) {
            e.setReferenceJustificative(req.getReferenceJustificative());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getLiquidePar() != null) {
            e.setLiquidePar(req.getLiquidePar());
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
    public void updateEntity(LiquidationBudgetaire e, LiquidationBudgetaireRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        e.setEngagementId(req.getEngagementId());
        e.setLigneBudgetaireId(req.getLigneBudgetaireId());
        e.setTiersId(req.getTiersId());
        if (req.getNumeroLiquidation() != null) {
            e.setNumeroLiquidation(req.getNumeroLiquidation());
        }
        if (req.getDateLiquidation() != null) {
            e.setDateLiquidation(req.getDateLiquidation());
        }
        if (req.getObjet() != null) {
            e.setObjet(req.getObjet());
        }
        if (req.getMontantDemande() != null) {
            e.setMontantDemande(req.getMontantDemande());
        }
        if (req.getMontantLiquide() != null) {
            e.setMontantLiquide(req.getMontantLiquide());
        }
        e.setReferenceJustificative(req.getReferenceJustificative());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setLiquidePar(req.getLiquidePar());
        e.setValidePar(req.getValidePar());
        e.setDateValidation(req.getDateValidation());
    }

    @Override
    public LiquidationBudgetaireResponse toResponse(LiquidationBudgetaire e) {
        LiquidationBudgetaireResponse r = new LiquidationBudgetaireResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setEngagementId(e.getEngagementId());
        r.setLigneBudgetaireId(e.getLigneBudgetaireId());
        r.setTiersId(e.getTiersId());
        r.setNumeroLiquidation(e.getNumeroLiquidation());
        r.setDateLiquidation(e.getDateLiquidation());
        r.setObjet(e.getObjet());
        r.setMontantDemande(e.getMontantDemande());
        r.setMontantLiquide(e.getMontantLiquide());
        r.setReferenceJustificative(e.getReferenceJustificative());
        r.setStatut(e.getStatut());
        r.setLiquidePar(e.getLiquidePar());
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
    public OptionResponse toOption(LiquidationBudgetaire e) {
        return new OptionResponse(e.getId(), e.getNumeroLiquidation(), e.getObjet());
    }

    @Override
    public void applyDefaults(LiquidationBudgetaire e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
        if (e.getLiquidePar() == null) {
            e.setLiquidePar(ctx.utilisateurId());
        }
        if (e.getNumeroLiquidation() == null || e.getNumeroLiquidation().isBlank()) {
            e.setNumeroLiquidation(ctx.prochainNumero("liquidations_budgetaires"));
        }
    }

    @Override
    public String statutOf(LiquidationBudgetaire e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(LiquidationBudgetaire e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(LiquidationBudgetaire e) {
        return e.getEntiteId();
    }
}
