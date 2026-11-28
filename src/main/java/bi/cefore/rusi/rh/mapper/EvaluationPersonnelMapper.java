// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.mapper;

import bi.cefore.rusi.rh.dto.request.EvaluationPersonnelRequest;
import bi.cefore.rusi.rh.dto.response.EvaluationPersonnelResponse;
import bi.cefore.rusi.rh.entity.EvaluationPersonnel;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour évaluations personnel.
 */
@Component
public class EvaluationPersonnelMapper implements EntityMapper<EvaluationPersonnel, EvaluationPersonnelRequest, EvaluationPersonnelResponse> {

    @Override
    public EvaluationPersonnel toEntity(EvaluationPersonnelRequest req) {
        EvaluationPersonnel e = new EvaluationPersonnel();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getEvaluateurId() != null) {
            e.setEvaluateurId(req.getEvaluateurId());
        }
        if (req.getPeriodeDebut() != null) {
            e.setPeriodeDebut(req.getPeriodeDebut());
        }
        if (req.getPeriodeFin() != null) {
            e.setPeriodeFin(req.getPeriodeFin());
        }
        if (req.getDateEvaluation() != null) {
            e.setDateEvaluation(req.getDateEvaluation());
        }
        if (req.getNoteGlobale() != null) {
            e.setNoteGlobale(req.getNoteGlobale());
        }
        if (req.getObjectifsAtteints() != null) {
            e.setObjectifsAtteints(req.getObjectifsAtteints());
        }
        if (req.getPointsForts() != null) {
            e.setPointsForts(req.getPointsForts());
        }
        if (req.getPointsAmelioration() != null) {
            e.setPointsAmelioration(req.getPointsAmelioration());
        }
        if (req.getRecommandations() != null) {
            e.setRecommandations(req.getRecommandations());
        }
        if (req.getCommentaireEmploye() != null) {
            e.setCommentaireEmploye(req.getCommentaireEmploye());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getValidePar() != null) {
            e.setValidePar(req.getValidePar());
        }
        if (req.getDateValidation() != null) {
            e.setDateValidation(req.getDateValidation());
        }
        return e;
    }

    @Override
    public void updateEntity(EvaluationPersonnel e, EvaluationPersonnelRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        e.setEvaluateurId(req.getEvaluateurId());
        if (req.getPeriodeDebut() != null) {
            e.setPeriodeDebut(req.getPeriodeDebut());
        }
        if (req.getPeriodeFin() != null) {
            e.setPeriodeFin(req.getPeriodeFin());
        }
        if (req.getDateEvaluation() != null) {
            e.setDateEvaluation(req.getDateEvaluation());
        }
        e.setNoteGlobale(req.getNoteGlobale());
        e.setObjectifsAtteints(req.getObjectifsAtteints());
        e.setPointsForts(req.getPointsForts());
        e.setPointsAmelioration(req.getPointsAmelioration());
        e.setRecommandations(req.getRecommandations());
        e.setCommentaireEmploye(req.getCommentaireEmploye());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setValidePar(req.getValidePar());
        e.setDateValidation(req.getDateValidation());
    }

    @Override
    public EvaluationPersonnelResponse toResponse(EvaluationPersonnel e) {
        EvaluationPersonnelResponse r = new EvaluationPersonnelResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setEmployeId(e.getEmployeId());
        r.setEvaluateurId(e.getEvaluateurId());
        r.setPeriodeDebut(e.getPeriodeDebut());
        r.setPeriodeFin(e.getPeriodeFin());
        r.setDateEvaluation(e.getDateEvaluation());
        r.setNoteGlobale(e.getNoteGlobale());
        r.setObjectifsAtteints(e.getObjectifsAtteints());
        r.setPointsForts(e.getPointsForts());
        r.setPointsAmelioration(e.getPointsAmelioration());
        r.setRecommandations(e.getRecommandations());
        r.setCommentaireEmploye(e.getCommentaireEmploye());
        r.setStatut(e.getStatut());
        r.setValidePar(e.getValidePar());
        r.setDateValidation(e.getDateValidation());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(EvaluationPersonnel e) {
        return new OptionResponse(e.getId(), null, e.getObjectifsAtteints());
    }

    @Override
    public void applyDefaults(EvaluationPersonnel e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(EvaluationPersonnel e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(EvaluationPersonnel e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(EvaluationPersonnel e) {
        return e.getEntiteId();
    }
}
