// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.mapper;

import bi.cefore.rusi.exercice.dto.request.ClotureComptableRequest;
import bi.cefore.rusi.exercice.dto.response.ClotureComptableResponse;
import bi.cefore.rusi.exercice.entity.ClotureComptable;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour clôtures comptables.
 */
@Component
public class ClotureComptableMapper implements EntityMapper<ClotureComptable, ClotureComptableRequest, ClotureComptableResponse> {

    @Override
    public ClotureComptable toEntity(ClotureComptableRequest req) {
        ClotureComptable e = new ClotureComptable();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getPeriodeComptableId() != null) {
            e.setPeriodeComptableId(req.getPeriodeComptableId());
        }
        if (req.getTypeCloture() != null) {
            e.setTypeCloture(req.getTypeCloture());
        }
        if (req.getDateCloture() != null) {
            e.setDateCloture(req.getDateCloture());
        }
        if (req.getCloturePar() != null) {
            e.setCloturePar(req.getCloturePar());
        }
        if (req.getApprouvePar() != null) {
            e.setApprouvePar(req.getApprouvePar());
        }
        if (req.getDateApprobation() != null) {
            e.setDateApprobation(req.getDateApprobation());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        if (req.getObservations() != null) {
            e.setObservations(req.getObservations());
        }
        return e;
    }

    @Override
    public void updateEntity(ClotureComptable e, ClotureComptableRequest req) {
        e.setEntiteId(req.getEntiteId());
        e.setExerciceComptableId(req.getExerciceComptableId());
        e.setPeriodeComptableId(req.getPeriodeComptableId());
        if (req.getTypeCloture() != null) {
            e.setTypeCloture(req.getTypeCloture());
        }
        e.setDateCloture(req.getDateCloture());
        e.setCloturePar(req.getCloturePar());
        e.setApprouvePar(req.getApprouvePar());
        e.setDateApprobation(req.getDateApprobation());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setMotif(req.getMotif());
        e.setObservations(req.getObservations());
    }

    @Override
    public ClotureComptableResponse toResponse(ClotureComptable e) {
        ClotureComptableResponse r = new ClotureComptableResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceComptableId(e.getExerciceComptableId());
        r.setPeriodeComptableId(e.getPeriodeComptableId());
        r.setTypeCloture(e.getTypeCloture());
        r.setDateCloture(e.getDateCloture());
        r.setCloturePar(e.getCloturePar());
        r.setApprouvePar(e.getApprouvePar());
        r.setDateApprobation(e.getDateApprobation());
        r.setStatut(e.getStatut());
        r.setMotif(e.getMotif());
        r.setObservations(e.getObservations());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(ClotureComptable e) {
        return new OptionResponse(e.getId(), null, e.getTypeCloture());
    }

    @Override
    public void applyDefaults(ClotureComptable e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceComptableId() == null) {
            e.setExerciceComptableId(ctx.exerciceComptableId());
        }
    }

    @Override
    public String statutOf(ClotureComptable e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(ClotureComptable e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(ClotureComptable e) {
        return e.getEntiteId();
    }
}
