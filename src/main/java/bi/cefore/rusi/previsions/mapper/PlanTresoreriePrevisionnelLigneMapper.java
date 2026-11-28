// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.mapper;

import bi.cefore.rusi.previsions.dto.request.PlanTresoreriePrevisionnelLigneRequest;
import bi.cefore.rusi.previsions.dto.response.PlanTresoreriePrevisionnelLigneResponse;
import bi.cefore.rusi.previsions.entity.PlanTresoreriePrevisionnelLigne;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour plans trésorerie prévisionnels lignes.
 */
@Component
public class PlanTresoreriePrevisionnelLigneMapper implements EntityMapper<PlanTresoreriePrevisionnelLigne, PlanTresoreriePrevisionnelLigneRequest, PlanTresoreriePrevisionnelLigneResponse> {

    @Override
    public PlanTresoreriePrevisionnelLigne toEntity(PlanTresoreriePrevisionnelLigneRequest req) {
        PlanTresoreriePrevisionnelLigne e = new PlanTresoreriePrevisionnelLigne();
        if (req.getPlanTresorerieId() != null) {
            e.setPlanTresorerieId(req.getPlanTresorerieId());
        }
        if (req.getRubriqueTresorerieId() != null) {
            e.setRubriqueTresorerieId(req.getRubriqueTresorerieId());
        }
        if (req.getDatePrevue() != null) {
            e.setDatePrevue(req.getDatePrevue());
        }
        if (req.getTypeMouvement() != null) {
            e.setTypeMouvement(req.getTypeMouvement());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getMontantPrevu() != null) {
            e.setMontantPrevu(req.getMontantPrevu());
        }
        if (req.getMontantRealise() != null) {
            e.setMontantRealise(req.getMontantRealise());
        }
        if (req.getEcart() != null) {
            e.setEcart(req.getEcart());
        }
        if (req.getReferenceOperation() != null) {
            e.setReferenceOperation(req.getReferenceOperation());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        if (req.getOrdreAffichage() != null) {
            e.setOrdreAffichage(req.getOrdreAffichage());
        }
        return e;
    }

    @Override
    public void updateEntity(PlanTresoreriePrevisionnelLigne e, PlanTresoreriePrevisionnelLigneRequest req) {
        if (req.getPlanTresorerieId() != null) {
            e.setPlanTresorerieId(req.getPlanTresorerieId());
        }
        if (req.getRubriqueTresorerieId() != null) {
            e.setRubriqueTresorerieId(req.getRubriqueTresorerieId());
        }
        if (req.getDatePrevue() != null) {
            e.setDatePrevue(req.getDatePrevue());
        }
        if (req.getTypeMouvement() != null) {
            e.setTypeMouvement(req.getTypeMouvement());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getMontantPrevu() != null) {
            e.setMontantPrevu(req.getMontantPrevu());
        }
        if (req.getMontantRealise() != null) {
            e.setMontantRealise(req.getMontantRealise());
        }
        if (req.getEcart() != null) {
            e.setEcart(req.getEcart());
        }
        e.setReferenceOperation(req.getReferenceOperation());
        e.setObservation(req.getObservation());
        if (req.getOrdreAffichage() != null) {
            e.setOrdreAffichage(req.getOrdreAffichage());
        }
    }

    @Override
    public PlanTresoreriePrevisionnelLigneResponse toResponse(PlanTresoreriePrevisionnelLigne e) {
        PlanTresoreriePrevisionnelLigneResponse r = new PlanTresoreriePrevisionnelLigneResponse();
        r.setId(e.getId());
        r.setPlanTresorerieId(e.getPlanTresorerieId());
        r.setRubriqueTresorerieId(e.getRubriqueTresorerieId());
        r.setDatePrevue(e.getDatePrevue());
        r.setTypeMouvement(e.getTypeMouvement());
        r.setLibelle(e.getLibelle());
        r.setMontantPrevu(e.getMontantPrevu());
        r.setMontantRealise(e.getMontantRealise());
        r.setEcart(e.getEcart());
        r.setReferenceOperation(e.getReferenceOperation());
        r.setObservation(e.getObservation());
        r.setOrdreAffichage(e.getOrdreAffichage());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(PlanTresoreriePrevisionnelLigne e) {
        return new OptionResponse(e.getId(), null, e.getLibelle());
    }

    @Override
    public void applyDefaults(PlanTresoreriePrevisionnelLigne e, AutoFillContext ctx) {

    }
}
