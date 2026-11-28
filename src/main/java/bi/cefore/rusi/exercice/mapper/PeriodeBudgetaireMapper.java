// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.mapper;

import bi.cefore.rusi.exercice.dto.request.PeriodeBudgetaireRequest;
import bi.cefore.rusi.exercice.dto.response.PeriodeBudgetaireResponse;
import bi.cefore.rusi.exercice.entity.PeriodeBudgetaire;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour périodes budgétaires.
 */
@Component
public class PeriodeBudgetaireMapper implements EntityMapper<PeriodeBudgetaire, PeriodeBudgetaireRequest, PeriodeBudgetaireResponse> {

    @Override
    public PeriodeBudgetaire toEntity(PeriodeBudgetaireRequest req) {
        PeriodeBudgetaire e = new PeriodeBudgetaire();
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getNumero() != null) {
            e.setNumero(req.getNumero());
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
        return e;
    }

    @Override
    public void updateEntity(PeriodeBudgetaire e, PeriodeBudgetaireRequest req) {
        e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        if (req.getNumero() != null) {
            e.setNumero(req.getNumero());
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
    }

    @Override
    public PeriodeBudgetaireResponse toResponse(PeriodeBudgetaire e) {
        PeriodeBudgetaireResponse r = new PeriodeBudgetaireResponse();
        r.setId(e.getId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setNumero(e.getNumero());
        r.setLibelle(e.getLibelle());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setStatut(e.getStatut());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(PeriodeBudgetaire e) {
        return new OptionResponse(e.getId(), String.valueOf(e.getNumero()), e.getLibelle());
    }

    @Override
    public void applyDefaults(PeriodeBudgetaire e, AutoFillContext ctx) {
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
    }

    @Override
    public String statutOf(PeriodeBudgetaire e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(PeriodeBudgetaire e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "OUVERTE";
    }
}
