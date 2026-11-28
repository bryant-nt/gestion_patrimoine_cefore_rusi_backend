// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.mapper;

import bi.cefore.rusi.budget.dto.request.BudgetRequest;
import bi.cefore.rusi.budget.dto.response.BudgetResponse;
import bi.cefore.rusi.budget.entity.Budget;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour budgets.
 */
@Component
public class BudgetMapper implements EntityMapper<Budget, BudgetRequest, BudgetResponse> {

    @Override
    public Budget toEntity(BudgetRequest req) {
        Budget e = new Budget();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getProjetId() != null) {
            e.setProjetId(req.getProjetId());
        }
        if (req.getBailleurId() != null) {
            e.setBailleurId(req.getBailleurId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeBudget() != null) {
            e.setTypeBudget(req.getTypeBudget());
        }
        if (req.getDatePreparation() != null) {
            e.setDatePreparation(req.getDatePreparation());
        }
        if (req.getDateApprobation() != null) {
            e.setDateApprobation(req.getDateApprobation());
        }
        if (req.getMontantTotal() != null) {
            e.setMontantTotal(req.getMontantTotal());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getPreparePar() != null) {
            e.setPreparePar(req.getPreparePar());
        }
        if (req.getApprouvePar() != null) {
            e.setApprouvePar(req.getApprouvePar());
        }
        if (req.getNumeroVersion() != null) {
            e.setNumeroVersion(req.getNumeroVersion());
        }
        return e;
    }

    @Override
    public void updateEntity(Budget e, BudgetRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        e.setProjetId(req.getProjetId());
        e.setBailleurId(req.getBailleurId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeBudget() != null) {
            e.setTypeBudget(req.getTypeBudget());
        }
        e.setDatePreparation(req.getDatePreparation());
        e.setDateApprobation(req.getDateApprobation());
        if (req.getMontantTotal() != null) {
            e.setMontantTotal(req.getMontantTotal());
        }
        e.setDeviseId(req.getDeviseId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setPreparePar(req.getPreparePar());
        e.setApprouvePar(req.getApprouvePar());
        if (req.getNumeroVersion() != null) {
            e.setNumeroVersion(req.getNumeroVersion());
        }
    }

    @Override
    public BudgetResponse toResponse(Budget e) {
        BudgetResponse r = new BudgetResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setProjetId(e.getProjetId());
        r.setBailleurId(e.getBailleurId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setTypeBudget(e.getTypeBudget());
        r.setDatePreparation(e.getDatePreparation());
        r.setDateApprobation(e.getDateApprobation());
        r.setMontantTotal(e.getMontantTotal());
        r.setDeviseId(e.getDeviseId());
        r.setStatut(e.getStatut());
        r.setPreparePar(e.getPreparePar());
        r.setApprouvePar(e.getApprouvePar());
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
    public OptionResponse toOption(Budget e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(Budget e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
        if (e.getPreparePar() == null) {
            e.setPreparePar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(Budget e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(Budget e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(Budget e) {
        return e.getEntiteId();
    }
}
