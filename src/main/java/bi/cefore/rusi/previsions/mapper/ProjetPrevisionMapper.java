// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.mapper;

import bi.cefore.rusi.previsions.dto.request.ProjetPrevisionRequest;
import bi.cefore.rusi.previsions.dto.response.ProjetPrevisionResponse;
import bi.cefore.rusi.previsions.entity.ProjetPrevision;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour projets prévisions.
 */
@Component
public class ProjetPrevisionMapper implements EntityMapper<ProjetPrevision, ProjetPrevisionRequest, ProjetPrevisionResponse> {

    @Override
    public ProjetPrevision toEntity(ProjetPrevisionRequest req) {
        ProjetPrevision e = new ProjetPrevision();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getSecteurActivite() != null) {
            e.setSecteurActivite(req.getSecteurActivite());
        }
        if (req.getObjectifGeneral() != null) {
            e.setObjectifGeneral(req.getObjectifGeneral());
        }
        if (req.getDateDebutPrevue() != null) {
            e.setDateDebutPrevue(req.getDateDebutPrevue());
        }
        if (req.getDateFinPrevue() != null) {
            e.setDateFinPrevue(req.getDateFinPrevue());
        }
        if (req.getCoutTotalEstime() != null) {
            e.setCoutTotalEstime(req.getCoutTotalEstime());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getResponsableId() != null) {
            e.setResponsableId(req.getResponsableId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(ProjetPrevision e, ProjetPrevisionRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        e.setSecteurActivite(req.getSecteurActivite());
        e.setObjectifGeneral(req.getObjectifGeneral());
        e.setDateDebutPrevue(req.getDateDebutPrevue());
        e.setDateFinPrevue(req.getDateFinPrevue());
        if (req.getCoutTotalEstime() != null) {
            e.setCoutTotalEstime(req.getCoutTotalEstime());
        }
        e.setDeviseId(req.getDeviseId());
        e.setResponsableId(req.getResponsableId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public ProjetPrevisionResponse toResponse(ProjetPrevision e) {
        ProjetPrevisionResponse r = new ProjetPrevisionResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setSecteurActivite(e.getSecteurActivite());
        r.setObjectifGeneral(e.getObjectifGeneral());
        r.setDateDebutPrevue(e.getDateDebutPrevue());
        r.setDateFinPrevue(e.getDateFinPrevue());
        r.setCoutTotalEstime(e.getCoutTotalEstime());
        r.setDeviseId(e.getDeviseId());
        r.setResponsableId(e.getResponsableId());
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
    public OptionResponse toOption(ProjetPrevision e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(ProjetPrevision e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
    }

    @Override
    public String statutOf(ProjetPrevision e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(ProjetPrevision e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(ProjetPrevision e) {
        return e.getEntiteId();
    }
}
