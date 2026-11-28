// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.mapper;

import bi.cefore.rusi.exercice.dto.request.PeriodeComptableRequest;
import bi.cefore.rusi.exercice.dto.response.PeriodeComptableResponse;
import bi.cefore.rusi.exercice.entity.PeriodeComptable;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour périodes comptables.
 */
@Component
public class PeriodeComptableMapper implements EntityMapper<PeriodeComptable, PeriodeComptableRequest, PeriodeComptableResponse> {

    @Override
    public PeriodeComptable toEntity(PeriodeComptableRequest req) {
        PeriodeComptable e = new PeriodeComptable();
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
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
    public void updateEntity(PeriodeComptable e, PeriodeComptableRequest req) {
        e.setExerciceComptableId(req.getExerciceComptableId());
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
    public PeriodeComptableResponse toResponse(PeriodeComptable e) {
        PeriodeComptableResponse r = new PeriodeComptableResponse();
        r.setId(e.getId());
        r.setExerciceComptableId(e.getExerciceComptableId());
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
    public OptionResponse toOption(PeriodeComptable e) {
        return new OptionResponse(e.getId(), String.valueOf(e.getNumero()), e.getLibelle());
    }

    @Override
    public void applyDefaults(PeriodeComptable e, AutoFillContext ctx) {
        if (e.getExerciceComptableId() == null) {
            e.setExerciceComptableId(ctx.exerciceComptableId());
        }
    }

    @Override
    public String statutOf(PeriodeComptable e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(PeriodeComptable e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "OUVERTE";
    }
}
