// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.mapper;

import bi.cefore.rusi.exercice.dto.request.ExerciceComptableRequest;
import bi.cefore.rusi.exercice.dto.response.ExerciceComptableResponse;
import bi.cefore.rusi.exercice.entity.ExerciceComptable;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour exercices comptables.
 */
@Component
public class ExerciceComptableMapper implements EntityMapper<ExerciceComptable, ExerciceComptableRequest, ExerciceComptableResponse> {

    @Override
    public ExerciceComptable toEntity(ExerciceComptableRequest req) {
        ExerciceComptable e = new ExerciceComptable();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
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
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getPlanComptableId() != null) {
            e.setPlanComptableId(req.getPlanComptableId());
        }
        return e;
    }

    @Override
    public void updateEntity(ExerciceComptable e, ExerciceComptableRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        e.setLibelle(req.getLibelle());
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setPlanComptableId(req.getPlanComptableId());
    }

    @Override
    public ExerciceComptableResponse toResponse(ExerciceComptable e) {
        ExerciceComptableResponse r = new ExerciceComptableResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setStatut(e.getStatut());
        r.setPlanComptableId(e.getPlanComptableId());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(ExerciceComptable e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(ExerciceComptable e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
    }

    @Override
    public String statutOf(ExerciceComptable e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(ExerciceComptable e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "OUVERT";
    }

    @Override
    public Long entiteOf(ExerciceComptable e) {
        return e.getEntiteId();
    }
}
