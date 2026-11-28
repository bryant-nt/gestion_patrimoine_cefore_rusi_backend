// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.mapper;

import bi.cefore.rusi.patrimoine.dto.request.AmortissementRequest;
import bi.cefore.rusi.patrimoine.dto.response.AmortissementResponse;
import bi.cefore.rusi.patrimoine.entity.Amortissement;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour amortissements.
 */
@Component
public class AmortissementMapper implements EntityMapper<Amortissement, AmortissementRequest, AmortissementResponse> {

    @Override
    public Amortissement toEntity(AmortissementRequest req) {
        Amortissement e = new Amortissement();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getImmobilisationId() != null) {
            e.setImmobilisationId(req.getImmobilisationId());
        }
        if (req.getPlanAmortissementId() != null) {
            e.setPlanAmortissementId(req.getPlanAmortissementId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getPeriodeComptableId() != null) {
            e.setPeriodeComptableId(req.getPeriodeComptableId());
        }
        if (req.getDateAmortissement() != null) {
            e.setDateAmortissement(req.getDateAmortissement());
        }
        if (req.getDateDebutPeriode() != null) {
            e.setDateDebutPeriode(req.getDateDebutPeriode());
        }
        if (req.getDateFinPeriode() != null) {
            e.setDateFinPeriode(req.getDateFinPeriode());
        }
        if (req.getBaseAmortissable() != null) {
            e.setBaseAmortissable(req.getBaseAmortissable());
        }
        if (req.getMontantPeriode() != null) {
            e.setMontantPeriode(req.getMontantPeriode());
        }
        if (req.getCumulAmortissements() != null) {
            e.setCumulAmortissements(req.getCumulAmortissements());
        }
        if (req.getValeurComptableNette() != null) {
            e.setValeurComptableNette(req.getValeurComptableNette());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getPieceComptableId() != null) {
            e.setPieceComptableId(req.getPieceComptableId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getCalculePar() != null) {
            e.setCalculePar(req.getCalculePar());
        }
        if (req.getValidePar() != null) {
            e.setValidePar(req.getValidePar());
        }
        if (req.getDateValidation() != null) {
            e.setDateValidation(req.getDateValidation());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(Amortissement e, AmortissementRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getImmobilisationId() != null) {
            e.setImmobilisationId(req.getImmobilisationId());
        }
        if (req.getPlanAmortissementId() != null) {
            e.setPlanAmortissementId(req.getPlanAmortissementId());
        }
        e.setExerciceComptableId(req.getExerciceComptableId());
        e.setPeriodeComptableId(req.getPeriodeComptableId());
        if (req.getDateAmortissement() != null) {
            e.setDateAmortissement(req.getDateAmortissement());
        }
        if (req.getDateDebutPeriode() != null) {
            e.setDateDebutPeriode(req.getDateDebutPeriode());
        }
        if (req.getDateFinPeriode() != null) {
            e.setDateFinPeriode(req.getDateFinPeriode());
        }
        if (req.getBaseAmortissable() != null) {
            e.setBaseAmortissable(req.getBaseAmortissable());
        }
        if (req.getMontantPeriode() != null) {
            e.setMontantPeriode(req.getMontantPeriode());
        }
        if (req.getCumulAmortissements() != null) {
            e.setCumulAmortissements(req.getCumulAmortissements());
        }
        if (req.getValeurComptableNette() != null) {
            e.setValeurComptableNette(req.getValeurComptableNette());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        e.setPieceComptableId(req.getPieceComptableId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getCalculePar() != null) {
            e.setCalculePar(req.getCalculePar());
        }
        e.setValidePar(req.getValidePar());
        e.setDateValidation(req.getDateValidation());
        e.setObservation(req.getObservation());
    }

    @Override
    public AmortissementResponse toResponse(Amortissement e) {
        AmortissementResponse r = new AmortissementResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setImmobilisationId(e.getImmobilisationId());
        r.setPlanAmortissementId(e.getPlanAmortissementId());
        r.setExerciceComptableId(e.getExerciceComptableId());
        r.setPeriodeComptableId(e.getPeriodeComptableId());
        r.setDateAmortissement(e.getDateAmortissement());
        r.setDateDebutPeriode(e.getDateDebutPeriode());
        r.setDateFinPeriode(e.getDateFinPeriode());
        r.setBaseAmortissable(e.getBaseAmortissable());
        r.setMontantPeriode(e.getMontantPeriode());
        r.setCumulAmortissements(e.getCumulAmortissements());
        r.setValeurComptableNette(e.getValeurComptableNette());
        r.setDeviseId(e.getDeviseId());
        r.setPieceComptableId(e.getPieceComptableId());
        r.setStatut(e.getStatut());
        r.setCalculePar(e.getCalculePar());
        r.setValidePar(e.getValidePar());
        r.setDateValidation(e.getDateValidation());
        r.setObservation(e.getObservation());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(Amortissement e) {
        return new OptionResponse(e.getId(), null, e.getStatut());
    }

    @Override
    public void applyDefaults(Amortissement e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceComptableId() == null) {
            e.setExerciceComptableId(ctx.exerciceComptableId());
        }
        if (e.getCalculePar() == null) {
            e.setCalculePar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(Amortissement e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(Amortissement e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(Amortissement e) {
        return e.getEntiteId();
    }
}
