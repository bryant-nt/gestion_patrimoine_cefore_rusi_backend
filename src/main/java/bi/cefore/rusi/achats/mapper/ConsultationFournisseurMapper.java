// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.mapper;

import bi.cefore.rusi.achats.dto.request.ConsultationFournisseurRequest;
import bi.cefore.rusi.achats.dto.response.ConsultationFournisseurResponse;
import bi.cefore.rusi.achats.entity.ConsultationFournisseur;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.shared.util.JsonUtils;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour consultations fournisseurs.
 */
@Component
public class ConsultationFournisseurMapper implements EntityMapper<ConsultationFournisseur, ConsultationFournisseurRequest, ConsultationFournisseurResponse> {

    @Override
    public ConsultationFournisseur toEntity(ConsultationFournisseurRequest req) {
        ConsultationFournisseur e = new ConsultationFournisseur();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getDemandeAchatId() != null) {
            e.setDemandeAchatId(req.getDemandeAchatId());
        }
        if (req.getNumeroConsultation() != null) {
            e.setNumeroConsultation(req.getNumeroConsultation());
        }
        if (req.getObjet() != null) {
            e.setObjet(req.getObjet());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getDateLancement() != null) {
            e.setDateLancement(req.getDateLancement());
        }
        if (req.getDateLimiteReponse() != null) {
            e.setDateLimiteReponse(req.getDateLimiteReponse());
        }
        if (req.getModeConsultation() != null) {
            e.setModeConsultation(req.getModeConsultation());
        }
        if (JsonUtils.normaliser(req.getCriteresEvaluation()) != null) {
            e.setCriteresEvaluation(JsonUtils.normaliser(req.getCriteresEvaluation()));
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getResponsableId() != null) {
            e.setResponsableId(req.getResponsableId());
        }
        if (req.getDateCloture() != null) {
            e.setDateCloture(req.getDateCloture());
        }
        return e;
    }

    @Override
    public void updateEntity(ConsultationFournisseur e, ConsultationFournisseurRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getDemandeAchatId() != null) {
            e.setDemandeAchatId(req.getDemandeAchatId());
        }
        if (req.getNumeroConsultation() != null) {
            e.setNumeroConsultation(req.getNumeroConsultation());
        }
        if (req.getObjet() != null) {
            e.setObjet(req.getObjet());
        }
        e.setDescription(req.getDescription());
        if (req.getDateLancement() != null) {
            e.setDateLancement(req.getDateLancement());
        }
        if (req.getDateLimiteReponse() != null) {
            e.setDateLimiteReponse(req.getDateLimiteReponse());
        }
        if (req.getModeConsultation() != null) {
            e.setModeConsultation(req.getModeConsultation());
        }
        e.setCriteresEvaluation(JsonUtils.normaliser(req.getCriteresEvaluation()));
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getResponsableId() != null) {
            e.setResponsableId(req.getResponsableId());
        }
        e.setDateCloture(req.getDateCloture());
    }

    @Override
    public ConsultationFournisseurResponse toResponse(ConsultationFournisseur e) {
        ConsultationFournisseurResponse r = new ConsultationFournisseurResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setDemandeAchatId(e.getDemandeAchatId());
        r.setNumeroConsultation(e.getNumeroConsultation());
        r.setObjet(e.getObjet());
        r.setDescription(e.getDescription());
        r.setDateLancement(e.getDateLancement());
        r.setDateLimiteReponse(e.getDateLimiteReponse());
        r.setModeConsultation(e.getModeConsultation());
        r.setCriteresEvaluation(e.getCriteresEvaluation());
        r.setStatut(e.getStatut());
        r.setResponsableId(e.getResponsableId());
        r.setDateCloture(e.getDateCloture());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(ConsultationFournisseur e) {
        return new OptionResponse(e.getId(), e.getNumeroConsultation(), e.getObjet());
    }

    @Override
    public void applyDefaults(ConsultationFournisseur e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateLimiteReponse() == null) {
            e.setDateLimiteReponse(LocalDateTime.now());
        }
        if (e.getNumeroConsultation() == null || e.getNumeroConsultation().isBlank()) {
            e.setNumeroConsultation(ctx.prochainNumero("consultations_fournisseurs"));
        }
    }

    @Override
    public String statutOf(ConsultationFournisseur e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(ConsultationFournisseur e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(ConsultationFournisseur e) {
        return e.getEntiteId();
    }
}
