// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.mapper;

import bi.cefore.rusi.budget.dto.request.OrdonnancementBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.OrdonnancementBudgetaireResponse;
import bi.cefore.rusi.budget.entity.OrdonnancementBudgetaire;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour ordonnancements budgétaires.
 */
@Component
public class OrdonnancementBudgetaireMapper implements EntityMapper<OrdonnancementBudgetaire, OrdonnancementBudgetaireRequest, OrdonnancementBudgetaireResponse> {

    @Override
    public OrdonnancementBudgetaire toEntity(OrdonnancementBudgetaireRequest req) {
        OrdonnancementBudgetaire e = new OrdonnancementBudgetaire();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getLiquidationId() != null) {
            e.setLiquidationId(req.getLiquidationId());
        }
        if (req.getNumeroOrdonnancement() != null) {
            e.setNumeroOrdonnancement(req.getNumeroOrdonnancement());
        }
        if (req.getDateOrdonnancement() != null) {
            e.setDateOrdonnancement(req.getDateOrdonnancement());
        }
        if (req.getMontantOrdonnance() != null) {
            e.setMontantOrdonnance(req.getMontantOrdonnance());
        }
        if (req.getBeneficiaireId() != null) {
            e.setBeneficiaireId(req.getBeneficiaireId());
        }
        if (req.getModePaiementId() != null) {
            e.setModePaiementId(req.getModePaiementId());
        }
        if (req.getReference() != null) {
            e.setReference(req.getReference());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getOrdonnePar() != null) {
            e.setOrdonnePar(req.getOrdonnePar());
        }
        if (req.getApprouvePar() != null) {
            e.setApprouvePar(req.getApprouvePar());
        }
        if (req.getDateApprobation() != null) {
            e.setDateApprobation(req.getDateApprobation());
        }
        return e;
    }

    @Override
    public void updateEntity(OrdonnancementBudgetaire e, OrdonnancementBudgetaireRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        e.setLiquidationId(req.getLiquidationId());
        if (req.getNumeroOrdonnancement() != null) {
            e.setNumeroOrdonnancement(req.getNumeroOrdonnancement());
        }
        if (req.getDateOrdonnancement() != null) {
            e.setDateOrdonnancement(req.getDateOrdonnancement());
        }
        if (req.getMontantOrdonnance() != null) {
            e.setMontantOrdonnance(req.getMontantOrdonnance());
        }
        e.setBeneficiaireId(req.getBeneficiaireId());
        e.setModePaiementId(req.getModePaiementId());
        e.setReference(req.getReference());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setOrdonnePar(req.getOrdonnePar());
        e.setApprouvePar(req.getApprouvePar());
        e.setDateApprobation(req.getDateApprobation());
    }

    @Override
    public OrdonnancementBudgetaireResponse toResponse(OrdonnancementBudgetaire e) {
        OrdonnancementBudgetaireResponse r = new OrdonnancementBudgetaireResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setLiquidationId(e.getLiquidationId());
        r.setNumeroOrdonnancement(e.getNumeroOrdonnancement());
        r.setDateOrdonnancement(e.getDateOrdonnancement());
        r.setMontantOrdonnance(e.getMontantOrdonnance());
        r.setBeneficiaireId(e.getBeneficiaireId());
        r.setModePaiementId(e.getModePaiementId());
        r.setReference(e.getReference());
        r.setStatut(e.getStatut());
        r.setOrdonnePar(e.getOrdonnePar());
        r.setApprouvePar(e.getApprouvePar());
        r.setDateApprobation(e.getDateApprobation());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(OrdonnancementBudgetaire e) {
        return new OptionResponse(e.getId(), e.getReference(), e.getReference());
    }

    @Override
    public void applyDefaults(OrdonnancementBudgetaire e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
        if (e.getOrdonnePar() == null) {
            e.setOrdonnePar(ctx.utilisateurId());
        }
        if (e.getNumeroOrdonnancement() == null || e.getNumeroOrdonnancement().isBlank()) {
            e.setNumeroOrdonnancement(ctx.prochainNumero("ordonnancements_budgetaires"));
        }
    }

    @Override
    public String statutOf(OrdonnancementBudgetaire e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(OrdonnancementBudgetaire e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(OrdonnancementBudgetaire e) {
        return e.getEntiteId();
    }
}
