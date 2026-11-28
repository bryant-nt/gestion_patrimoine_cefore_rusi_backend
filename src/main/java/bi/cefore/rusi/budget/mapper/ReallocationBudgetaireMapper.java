// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.mapper;

import bi.cefore.rusi.budget.dto.request.ReallocationBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.ReallocationBudgetaireResponse;
import bi.cefore.rusi.budget.entity.ReallocationBudgetaire;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour réallocations budgétaires.
 */
@Component
public class ReallocationBudgetaireMapper implements EntityMapper<ReallocationBudgetaire, ReallocationBudgetaireRequest, ReallocationBudgetaireResponse> {

    @Override
    public ReallocationBudgetaire toEntity(ReallocationBudgetaireRequest req) {
        ReallocationBudgetaire e = new ReallocationBudgetaire();
        if (req.getBudgetId() != null) {
            e.setBudgetId(req.getBudgetId());
        }
        if (req.getLigneSourceId() != null) {
            e.setLigneSourceId(req.getLigneSourceId());
        }
        if (req.getLigneDestinationId() != null) {
            e.setLigneDestinationId(req.getLigneDestinationId());
        }
        if (req.getNumeroReallocation() != null) {
            e.setNumeroReallocation(req.getNumeroReallocation());
        }
        if (req.getDateReallocation() != null) {
            e.setDateReallocation(req.getDateReallocation());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getDemandePar() != null) {
            e.setDemandePar(req.getDemandePar());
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
    public void updateEntity(ReallocationBudgetaire e, ReallocationBudgetaireRequest req) {
        e.setBudgetId(req.getBudgetId());
        e.setLigneSourceId(req.getLigneSourceId());
        e.setLigneDestinationId(req.getLigneDestinationId());
        if (req.getNumeroReallocation() != null) {
            e.setNumeroReallocation(req.getNumeroReallocation());
        }
        if (req.getDateReallocation() != null) {
            e.setDateReallocation(req.getDateReallocation());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setDemandePar(req.getDemandePar());
        e.setApprouvePar(req.getApprouvePar());
        e.setDateApprobation(req.getDateApprobation());
    }

    @Override
    public ReallocationBudgetaireResponse toResponse(ReallocationBudgetaire e) {
        ReallocationBudgetaireResponse r = new ReallocationBudgetaireResponse();
        r.setId(e.getId());
        r.setBudgetId(e.getBudgetId());
        r.setLigneSourceId(e.getLigneSourceId());
        r.setLigneDestinationId(e.getLigneDestinationId());
        r.setNumeroReallocation(e.getNumeroReallocation());
        r.setDateReallocation(e.getDateReallocation());
        r.setMontant(e.getMontant());
        r.setMotif(e.getMotif());
        r.setStatut(e.getStatut());
        r.setDemandePar(e.getDemandePar());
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
    public OptionResponse toOption(ReallocationBudgetaire e) {
        return new OptionResponse(e.getId(), e.getNumeroReallocation(), e.getNumeroReallocation());
    }

    @Override
    public void applyDefaults(ReallocationBudgetaire e, AutoFillContext ctx) {
        if (e.getNumeroReallocation() == null || e.getNumeroReallocation().isBlank()) {
            e.setNumeroReallocation(ctx.prochainNumero("reallocations_budgetaires"));
        }
    }

    @Override
    public String statutOf(ReallocationBudgetaire e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(ReallocationBudgetaire e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }
}
