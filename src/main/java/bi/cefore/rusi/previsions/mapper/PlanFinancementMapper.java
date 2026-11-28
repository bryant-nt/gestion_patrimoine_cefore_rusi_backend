// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.mapper;

import bi.cefore.rusi.previsions.dto.request.PlanFinancementRequest;
import bi.cefore.rusi.previsions.dto.response.PlanFinancementResponse;
import bi.cefore.rusi.previsions.entity.PlanFinancement;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour plans financement.
 */
@Component
public class PlanFinancementMapper implements EntityMapper<PlanFinancement, PlanFinancementRequest, PlanFinancementResponse> {

    @Override
    public PlanFinancement toEntity(PlanFinancementRequest req) {
        PlanFinancement e = new PlanFinancement();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getProjetPrevisionId() != null) {
            e.setProjetPrevisionId(req.getProjetPrevisionId());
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
        if (req.getMontantTotalProjet() != null) {
            e.setMontantTotalProjet(req.getMontantTotalProjet());
        }
        if (req.getMontantTotalFinancement() != null) {
            e.setMontantTotalFinancement(req.getMontantTotalFinancement());
        }
        if (req.getMontantEcart() != null) {
            e.setMontantEcart(req.getMontantEcart());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getDateElaboration() != null) {
            e.setDateElaboration(req.getDateElaboration());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getCreePar() != null) {
            e.setCreePar(req.getCreePar());
        }
        if (req.getValidePar() != null) {
            e.setValidePar(req.getValidePar());
        }
        if (req.getDateValidation() != null) {
            e.setDateValidation(req.getDateValidation());
        }
        if (req.getNumeroVersion() != null) {
            e.setNumeroVersion(req.getNumeroVersion());
        }
        return e;
    }

    @Override
    public void updateEntity(PlanFinancement e, PlanFinancementRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getProjetPrevisionId() != null) {
            e.setProjetPrevisionId(req.getProjetPrevisionId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        if (req.getMontantTotalProjet() != null) {
            e.setMontantTotalProjet(req.getMontantTotalProjet());
        }
        if (req.getMontantTotalFinancement() != null) {
            e.setMontantTotalFinancement(req.getMontantTotalFinancement());
        }
        if (req.getMontantEcart() != null) {
            e.setMontantEcart(req.getMontantEcart());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getDateElaboration() != null) {
            e.setDateElaboration(req.getDateElaboration());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setCreePar(req.getCreePar());
        e.setValidePar(req.getValidePar());
        e.setDateValidation(req.getDateValidation());
        if (req.getNumeroVersion() != null) {
            e.setNumeroVersion(req.getNumeroVersion());
        }
    }

    @Override
    public PlanFinancementResponse toResponse(PlanFinancement e) {
        PlanFinancementResponse r = new PlanFinancementResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setProjetPrevisionId(e.getProjetPrevisionId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setMontantTotalProjet(e.getMontantTotalProjet());
        r.setMontantTotalFinancement(e.getMontantTotalFinancement());
        r.setMontantEcart(e.getMontantEcart());
        r.setDeviseId(e.getDeviseId());
        r.setDateElaboration(e.getDateElaboration());
        r.setStatut(e.getStatut());
        r.setCreePar(e.getCreePar());
        r.setValidePar(e.getValidePar());
        r.setDateValidation(e.getDateValidation());
        r.setNumeroVersion(e.getNumeroVersion());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(PlanFinancement e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(PlanFinancement e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getCreePar() == null) {
            e.setCreePar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(PlanFinancement e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(PlanFinancement e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(PlanFinancement e) {
        return e.getEntiteId();
    }
}
