// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.mapper;

import bi.cefore.rusi.budget.dto.request.ExecutionBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.ExecutionBudgetaireResponse;
import bi.cefore.rusi.budget.entity.ExecutionBudgetaire;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour exécutions budgétaires.
 */
@Component
public class ExecutionBudgetaireMapper implements EntityMapper<ExecutionBudgetaire, ExecutionBudgetaireRequest, ExecutionBudgetaireResponse> {

    @Override
    public ExecutionBudgetaire toEntity(ExecutionBudgetaireRequest req) {
        ExecutionBudgetaire e = new ExecutionBudgetaire();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getLigneBudgetaireId() != null) {
            e.setLigneBudgetaireId(req.getLigneBudgetaireId());
        }
        if (req.getDateSituation() != null) {
            e.setDateSituation(req.getDateSituation());
        }
        if (req.getMontantInitial() != null) {
            e.setMontantInitial(req.getMontantInitial());
        }
        if (req.getMontantRevise() != null) {
            e.setMontantRevise(req.getMontantRevise());
        }
        if (req.getMontantEngage() != null) {
            e.setMontantEngage(req.getMontantEngage());
        }
        if (req.getMontantLiquide() != null) {
            e.setMontantLiquide(req.getMontantLiquide());
        }
        if (req.getMontantOrdonnance() != null) {
            e.setMontantOrdonnance(req.getMontantOrdonnance());
        }
        if (req.getMontantPaye() != null) {
            e.setMontantPaye(req.getMontantPaye());
        }
        if (req.getCreditDisponible() != null) {
            e.setCreditDisponible(req.getCreditDisponible());
        }
        if (req.getTauxExecution() != null) {
            e.setTauxExecution(req.getTauxExecution());
        }
        if (req.getCalculeLe() != null) {
            e.setCalculeLe(req.getCalculeLe());
        }
        return e;
    }

    @Override
    public void updateEntity(ExecutionBudgetaire e, ExecutionBudgetaireRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        e.setLigneBudgetaireId(req.getLigneBudgetaireId());
        if (req.getDateSituation() != null) {
            e.setDateSituation(req.getDateSituation());
        }
        if (req.getMontantInitial() != null) {
            e.setMontantInitial(req.getMontantInitial());
        }
        if (req.getMontantRevise() != null) {
            e.setMontantRevise(req.getMontantRevise());
        }
        if (req.getMontantEngage() != null) {
            e.setMontantEngage(req.getMontantEngage());
        }
        if (req.getMontantLiquide() != null) {
            e.setMontantLiquide(req.getMontantLiquide());
        }
        if (req.getMontantOrdonnance() != null) {
            e.setMontantOrdonnance(req.getMontantOrdonnance());
        }
        if (req.getMontantPaye() != null) {
            e.setMontantPaye(req.getMontantPaye());
        }
        if (req.getCreditDisponible() != null) {
            e.setCreditDisponible(req.getCreditDisponible());
        }
        e.setTauxExecution(req.getTauxExecution());
        if (req.getCalculeLe() != null) {
            e.setCalculeLe(req.getCalculeLe());
        }
    }

    @Override
    public ExecutionBudgetaireResponse toResponse(ExecutionBudgetaire e) {
        ExecutionBudgetaireResponse r = new ExecutionBudgetaireResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setLigneBudgetaireId(e.getLigneBudgetaireId());
        r.setDateSituation(e.getDateSituation());
        r.setMontantInitial(e.getMontantInitial());
        r.setMontantRevise(e.getMontantRevise());
        r.setMontantEngage(e.getMontantEngage());
        r.setMontantLiquide(e.getMontantLiquide());
        r.setMontantOrdonnance(e.getMontantOrdonnance());
        r.setMontantPaye(e.getMontantPaye());
        r.setCreditDisponible(e.getCreditDisponible());
        r.setTauxExecution(e.getTauxExecution());
        r.setCalculeLe(e.getCalculeLe());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(ExecutionBudgetaire e) {
        return new OptionResponse(e.getId(), null, "#" + e.getId());
    }

    @Override
    public void applyDefaults(ExecutionBudgetaire e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
        if (e.getCalculeLe() == null) {
            e.setCalculeLe(LocalDateTime.now());
        }
    }

    @Override
    public Long entiteOf(ExecutionBudgetaire e) {
        return e.getEntiteId();
    }
}
