// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.mapper;

import bi.cefore.rusi.budget.dto.request.RealisationPhysiqueRequest;
import bi.cefore.rusi.budget.dto.response.RealisationPhysiqueResponse;
import bi.cefore.rusi.budget.entity.RealisationPhysique;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour réalisations physiques.
 */
@Component
public class RealisationPhysiqueMapper implements EntityMapper<RealisationPhysique, RealisationPhysiqueRequest, RealisationPhysiqueResponse> {

    @Override
    public RealisationPhysique toEntity(RealisationPhysiqueRequest req) {
        RealisationPhysique e = new RealisationPhysique();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getActivitePtbaId() != null) {
            e.setActivitePtbaId(req.getActivitePtbaId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getDateRealisation() != null) {
            e.setDateRealisation(req.getDateRealisation());
        }
        if (req.getValeurPrevue() != null) {
            e.setValeurPrevue(req.getValeurPrevue());
        }
        if (req.getValeurRealisee() != null) {
            e.setValeurRealisee(req.getValeurRealisee());
        }
        if (req.getUniteMesureId() != null) {
            e.setUniteMesureId(req.getUniteMesureId());
        }
        if (req.getTauxRealisation() != null) {
            e.setTauxRealisation(req.getTauxRealisation());
        }
        if (req.getObservations() != null) {
            e.setObservations(req.getObservations());
        }
        if (req.getJustificatifDocumentId() != null) {
            e.setJustificatifDocumentId(req.getJustificatifDocumentId());
        }
        if (req.getDeclarePar() != null) {
            e.setDeclarePar(req.getDeclarePar());
        }
        if (req.getValidePar() != null) {
            e.setValidePar(req.getValidePar());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(RealisationPhysique e, RealisationPhysiqueRequest req) {
        e.setEntiteId(req.getEntiteId());
        e.setActivitePtbaId(req.getActivitePtbaId());
        e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        if (req.getDateRealisation() != null) {
            e.setDateRealisation(req.getDateRealisation());
        }
        e.setValeurPrevue(req.getValeurPrevue());
        if (req.getValeurRealisee() != null) {
            e.setValeurRealisee(req.getValeurRealisee());
        }
        e.setUniteMesureId(req.getUniteMesureId());
        e.setTauxRealisation(req.getTauxRealisation());
        e.setObservations(req.getObservations());
        e.setJustificatifDocumentId(req.getJustificatifDocumentId());
        e.setDeclarePar(req.getDeclarePar());
        e.setValidePar(req.getValidePar());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public RealisationPhysiqueResponse toResponse(RealisationPhysique e) {
        RealisationPhysiqueResponse r = new RealisationPhysiqueResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setActivitePtbaId(e.getActivitePtbaId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setDateRealisation(e.getDateRealisation());
        r.setValeurPrevue(e.getValeurPrevue());
        r.setValeurRealisee(e.getValeurRealisee());
        r.setUniteMesureId(e.getUniteMesureId());
        r.setTauxRealisation(e.getTauxRealisation());
        r.setObservations(e.getObservations());
        r.setJustificatifDocumentId(e.getJustificatifDocumentId());
        r.setDeclarePar(e.getDeclarePar());
        r.setValidePar(e.getValidePar());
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
    public OptionResponse toOption(RealisationPhysique e) {
        return new OptionResponse(e.getId(), null, e.getObservations());
    }

    @Override
    public void applyDefaults(RealisationPhysique e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
        if (e.getDeclarePar() == null) {
            e.setDeclarePar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(RealisationPhysique e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(RealisationPhysique e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(RealisationPhysique e) {
        return e.getEntiteId();
    }
}
