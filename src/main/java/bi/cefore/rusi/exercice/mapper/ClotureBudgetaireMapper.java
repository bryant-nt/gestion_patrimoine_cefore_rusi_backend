// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.mapper;

import bi.cefore.rusi.exercice.dto.request.ClotureBudgetaireRequest;
import bi.cefore.rusi.exercice.dto.response.ClotureBudgetaireResponse;
import bi.cefore.rusi.exercice.entity.ClotureBudgetaire;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour clôtures budgétaires.
 */
@Component
public class ClotureBudgetaireMapper implements EntityMapper<ClotureBudgetaire, ClotureBudgetaireRequest, ClotureBudgetaireResponse> {

    @Override
    public ClotureBudgetaire toEntity(ClotureBudgetaireRequest req) {
        ClotureBudgetaire e = new ClotureBudgetaire();
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getDateCloture() != null) {
            e.setDateCloture(req.getDateCloture());
        }
        if (req.getCloturePar() != null) {
            e.setCloturePar(req.getCloturePar());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getApprouvePar() != null) {
            e.setApprouvePar(req.getApprouvePar());
        }
        if (req.getDateApprobation() != null) {
            e.setDateApprobation(req.getDateApprobation());
        }
        if (req.getObservations() != null) {
            e.setObservations(req.getObservations());
        }
        return e;
    }

    @Override
    public void updateEntity(ClotureBudgetaire e, ClotureBudgetaireRequest req) {
        e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        e.setEntiteId(req.getEntiteId());
        e.setDateCloture(req.getDateCloture());
        e.setCloturePar(req.getCloturePar());
        e.setMotif(req.getMotif());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setApprouvePar(req.getApprouvePar());
        e.setDateApprobation(req.getDateApprobation());
        e.setObservations(req.getObservations());
    }

    @Override
    public ClotureBudgetaireResponse toResponse(ClotureBudgetaire e) {
        ClotureBudgetaireResponse r = new ClotureBudgetaireResponse();
        r.setId(e.getId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setEntiteId(e.getEntiteId());
        r.setDateCloture(e.getDateCloture());
        r.setCloturePar(e.getCloturePar());
        r.setMotif(e.getMotif());
        r.setStatut(e.getStatut());
        r.setApprouvePar(e.getApprouvePar());
        r.setDateApprobation(e.getDateApprobation());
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
    public OptionResponse toOption(ClotureBudgetaire e) {
        return new OptionResponse(e.getId(), null, e.getMotif());
    }

    @Override
    public void applyDefaults(ClotureBudgetaire e, AutoFillContext ctx) {
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(ClotureBudgetaire e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(ClotureBudgetaire e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(ClotureBudgetaire e) {
        return e.getEntiteId();
    }
}
