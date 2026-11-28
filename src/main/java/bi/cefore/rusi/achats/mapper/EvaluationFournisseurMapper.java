// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.mapper;

import bi.cefore.rusi.achats.dto.request.EvaluationFournisseurRequest;
import bi.cefore.rusi.achats.dto.response.EvaluationFournisseurResponse;
import bi.cefore.rusi.achats.entity.EvaluationFournisseur;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour évaluations fournisseurs.
 */
@Component
public class EvaluationFournisseurMapper implements EntityMapper<EvaluationFournisseur, EvaluationFournisseurRequest, EvaluationFournisseurResponse> {

    @Override
    public EvaluationFournisseur toEntity(EvaluationFournisseurRequest req) {
        EvaluationFournisseur e = new EvaluationFournisseur();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getFournisseurId() != null) {
            e.setFournisseurId(req.getFournisseurId());
        }
        if (req.getCommandeAchatId() != null) {
            e.setCommandeAchatId(req.getCommandeAchatId());
        }
        if (req.getContratFournisseurId() != null) {
            e.setContratFournisseurId(req.getContratFournisseurId());
        }
        if (req.getDateEvaluation() != null) {
            e.setDateEvaluation(req.getDateEvaluation());
        }
        if (req.getQualiteProduitsServices() != null) {
            e.setQualiteProduitsServices(req.getQualiteProduitsServices());
        }
        if (req.getRespectDelais() != null) {
            e.setRespectDelais(req.getRespectDelais());
        }
        if (req.getRespectConditions() != null) {
            e.setRespectConditions(req.getRespectConditions());
        }
        if (req.getRapportQualitePrix() != null) {
            e.setRapportQualitePrix(req.getRapportQualitePrix());
        }
        if (req.getNoteGlobale() != null) {
            e.setNoteGlobale(req.getNoteGlobale());
        }
        if (req.getAppreciation() != null) {
            e.setAppreciation(req.getAppreciation());
        }
        if (req.getPointsForts() != null) {
            e.setPointsForts(req.getPointsForts());
        }
        if (req.getPointsFaibles() != null) {
            e.setPointsFaibles(req.getPointsFaibles());
        }
        if (req.getRecommandations() != null) {
            e.setRecommandations(req.getRecommandations());
        }
        if (req.getEvaluePar() != null) {
            e.setEvaluePar(req.getEvaluePar());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(EvaluationFournisseur e, EvaluationFournisseurRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getFournisseurId() != null) {
            e.setFournisseurId(req.getFournisseurId());
        }
        e.setCommandeAchatId(req.getCommandeAchatId());
        e.setContratFournisseurId(req.getContratFournisseurId());
        if (req.getDateEvaluation() != null) {
            e.setDateEvaluation(req.getDateEvaluation());
        }
        e.setQualiteProduitsServices(req.getQualiteProduitsServices());
        e.setRespectDelais(req.getRespectDelais());
        e.setRespectConditions(req.getRespectConditions());
        e.setRapportQualitePrix(req.getRapportQualitePrix());
        e.setNoteGlobale(req.getNoteGlobale());
        e.setAppreciation(req.getAppreciation());
        e.setPointsForts(req.getPointsForts());
        e.setPointsFaibles(req.getPointsFaibles());
        e.setRecommandations(req.getRecommandations());
        if (req.getEvaluePar() != null) {
            e.setEvaluePar(req.getEvaluePar());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public EvaluationFournisseurResponse toResponse(EvaluationFournisseur e) {
        EvaluationFournisseurResponse r = new EvaluationFournisseurResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setFournisseurId(e.getFournisseurId());
        r.setCommandeAchatId(e.getCommandeAchatId());
        r.setContratFournisseurId(e.getContratFournisseurId());
        r.setDateEvaluation(e.getDateEvaluation());
        r.setQualiteProduitsServices(e.getQualiteProduitsServices());
        r.setRespectDelais(e.getRespectDelais());
        r.setRespectConditions(e.getRespectConditions());
        r.setRapportQualitePrix(e.getRapportQualitePrix());
        r.setNoteGlobale(e.getNoteGlobale());
        r.setAppreciation(e.getAppreciation());
        r.setPointsForts(e.getPointsForts());
        r.setPointsFaibles(e.getPointsFaibles());
        r.setRecommandations(e.getRecommandations());
        r.setEvaluePar(e.getEvaluePar());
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
    public OptionResponse toOption(EvaluationFournisseur e) {
        return new OptionResponse(e.getId(), null, e.getAppreciation());
    }

    @Override
    public void applyDefaults(EvaluationFournisseur e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getEvaluePar() == null) {
            e.setEvaluePar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(EvaluationFournisseur e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(EvaluationFournisseur e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(EvaluationFournisseur e) {
        return e.getEntiteId();
    }
}
