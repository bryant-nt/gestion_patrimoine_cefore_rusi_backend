// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.mapper;

import bi.cefore.rusi.previsions.dto.request.PlanFinancementLigneRequest;
import bi.cefore.rusi.previsions.dto.response.PlanFinancementLigneResponse;
import bi.cefore.rusi.previsions.entity.PlanFinancementLigne;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour plans financement lignes.
 */
@Component
public class PlanFinancementLigneMapper implements EntityMapper<PlanFinancementLigne, PlanFinancementLigneRequest, PlanFinancementLigneResponse> {

    @Override
    public PlanFinancementLigne toEntity(PlanFinancementLigneRequest req) {
        PlanFinancementLigne e = new PlanFinancementLigne();
        if (req.getPlanFinancementId() != null) {
            e.setPlanFinancementId(req.getPlanFinancementId());
        }
        if (req.getSourceFinancementId() != null) {
            e.setSourceFinancementId(req.getSourceFinancementId());
        }
        if (req.getBesoinFinancementId() != null) {
            e.setBesoinFinancementId(req.getBesoinFinancementId());
        }
        if (req.getConventionFinancementId() != null) {
            e.setConventionFinancementId(req.getConventionFinancementId());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getMontantPrevu() != null) {
            e.setMontantPrevu(req.getMontantPrevu());
        }
        if (req.getMontantConfirme() != null) {
            e.setMontantConfirme(req.getMontantConfirme());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getDateDebutPrevue() != null) {
            e.setDateDebutPrevue(req.getDateDebutPrevue());
        }
        if (req.getDateFinPrevue() != null) {
            e.setDateFinPrevue(req.getDateFinPrevue());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(PlanFinancementLigne e, PlanFinancementLigneRequest req) {
        if (req.getPlanFinancementId() != null) {
            e.setPlanFinancementId(req.getPlanFinancementId());
        }
        if (req.getSourceFinancementId() != null) {
            e.setSourceFinancementId(req.getSourceFinancementId());
        }
        e.setBesoinFinancementId(req.getBesoinFinancementId());
        e.setConventionFinancementId(req.getConventionFinancementId());
        e.setLibelle(req.getLibelle());
        if (req.getMontantPrevu() != null) {
            e.setMontantPrevu(req.getMontantPrevu());
        }
        if (req.getMontantConfirme() != null) {
            e.setMontantConfirme(req.getMontantConfirme());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        e.setDateDebutPrevue(req.getDateDebutPrevue());
        e.setDateFinPrevue(req.getDateFinPrevue());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setObservation(req.getObservation());
    }

    @Override
    public PlanFinancementLigneResponse toResponse(PlanFinancementLigne e) {
        PlanFinancementLigneResponse r = new PlanFinancementLigneResponse();
        r.setId(e.getId());
        r.setPlanFinancementId(e.getPlanFinancementId());
        r.setSourceFinancementId(e.getSourceFinancementId());
        r.setBesoinFinancementId(e.getBesoinFinancementId());
        r.setConventionFinancementId(e.getConventionFinancementId());
        r.setLibelle(e.getLibelle());
        r.setMontantPrevu(e.getMontantPrevu());
        r.setMontantConfirme(e.getMontantConfirme());
        r.setDeviseId(e.getDeviseId());
        r.setDateDebutPrevue(e.getDateDebutPrevue());
        r.setDateFinPrevue(e.getDateFinPrevue());
        r.setStatut(e.getStatut());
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
    public OptionResponse toOption(PlanFinancementLigne e) {
        return new OptionResponse(e.getId(), null, e.getLibelle());
    }

    @Override
    public void applyDefaults(PlanFinancementLigne e, AutoFillContext ctx) {

    }

    @Override
    public String statutOf(PlanFinancementLigne e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(PlanFinancementLigne e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "PREVU";
    }
}
