// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.mapper;

import bi.cefore.rusi.previsions.dto.request.ProjetPrevisionCoutRequest;
import bi.cefore.rusi.previsions.dto.response.ProjetPrevisionCoutResponse;
import bi.cefore.rusi.previsions.entity.ProjetPrevisionCout;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour projets prévisions coûts.
 */
@Component
public class ProjetPrevisionCoutMapper implements EntityMapper<ProjetPrevisionCout, ProjetPrevisionCoutRequest, ProjetPrevisionCoutResponse> {

    @Override
    public ProjetPrevisionCout toEntity(ProjetPrevisionCoutRequest req) {
        ProjetPrevisionCout e = new ProjetPrevisionCout();
        if (req.getProjetPrevisionId() != null) {
            e.setProjetPrevisionId(req.getProjetPrevisionId());
        }
        if (req.getCategorieCoutId() != null) {
            e.setCategorieCoutId(req.getCategorieCoutId());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getQuantite() != null) {
            e.setQuantite(req.getQuantite());
        }
        if (req.getUniteMesureId() != null) {
            e.setUniteMesureId(req.getUniteMesureId());
        }
        if (req.getCoutUnitaire() != null) {
            e.setCoutUnitaire(req.getCoutUnitaire());
        }
        if (req.getMontantTotal() != null) {
            e.setMontantTotal(req.getMontantTotal());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getDatePrevue() != null) {
            e.setDatePrevue(req.getDatePrevue());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(ProjetPrevisionCout e, ProjetPrevisionCoutRequest req) {
        if (req.getProjetPrevisionId() != null) {
            e.setProjetPrevisionId(req.getProjetPrevisionId());
        }
        if (req.getCategorieCoutId() != null) {
            e.setCategorieCoutId(req.getCategorieCoutId());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        if (req.getQuantite() != null) {
            e.setQuantite(req.getQuantite());
        }
        e.setUniteMesureId(req.getUniteMesureId());
        if (req.getCoutUnitaire() != null) {
            e.setCoutUnitaire(req.getCoutUnitaire());
        }
        if (req.getMontantTotal() != null) {
            e.setMontantTotal(req.getMontantTotal());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        e.setDatePrevue(req.getDatePrevue());
        e.setObservation(req.getObservation());
    }

    @Override
    public ProjetPrevisionCoutResponse toResponse(ProjetPrevisionCout e) {
        ProjetPrevisionCoutResponse r = new ProjetPrevisionCoutResponse();
        r.setId(e.getId());
        r.setProjetPrevisionId(e.getProjetPrevisionId());
        r.setCategorieCoutId(e.getCategorieCoutId());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setQuantite(e.getQuantite());
        r.setUniteMesureId(e.getUniteMesureId());
        r.setCoutUnitaire(e.getCoutUnitaire());
        r.setMontantTotal(e.getMontantTotal());
        r.setDeviseId(e.getDeviseId());
        r.setDatePrevue(e.getDatePrevue());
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
    public OptionResponse toOption(ProjetPrevisionCout e) {
        return new OptionResponse(e.getId(), null, e.getLibelle());
    }

    @Override
    public void applyDefaults(ProjetPrevisionCout e, AutoFillContext ctx) {

    }
}
