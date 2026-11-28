// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.mapper;

import bi.cefore.rusi.exercice.dto.request.ExerciceBudgetaireRequest;
import bi.cefore.rusi.exercice.dto.response.ExerciceBudgetaireResponse;
import bi.cefore.rusi.exercice.entity.ExerciceBudgetaire;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour exercices budgétaires.
 */
@Component
public class ExerciceBudgetaireMapper implements EntityMapper<ExerciceBudgetaire, ExerciceBudgetaireRequest, ExerciceBudgetaireResponse> {

    @Override
    public ExerciceBudgetaire toEntity(ExerciceBudgetaireRequest req) {
        ExerciceBudgetaire e = new ExerciceBudgetaire();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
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
        if (req.getActif() != null) {
            e.setActif(req.getActif());
        }
        return e;
    }

    @Override
    public void updateEntity(ExerciceBudgetaire e, ExerciceBudgetaireRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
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
        if (req.getActif() != null) {
            e.setActif(req.getActif());
        }
    }

    @Override
    public ExerciceBudgetaireResponse toResponse(ExerciceBudgetaire e) {
        ExerciceBudgetaireResponse r = new ExerciceBudgetaireResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setStatut(e.getStatut());
        r.setActif(e.getActif());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(ExerciceBudgetaire e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(ExerciceBudgetaire e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(ExerciceBudgetaire e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(ExerciceBudgetaire e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "OUVERT";
    }

    @Override
    public Long entiteOf(ExerciceBudgetaire e) {
        return e.getEntiteId();
    }
}
