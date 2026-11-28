// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.mapper;

import bi.cefore.rusi.previsions.dto.request.HypotheseFinanciereRequest;
import bi.cefore.rusi.previsions.dto.response.HypotheseFinanciereResponse;
import bi.cefore.rusi.previsions.entity.HypotheseFinanciere;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour hypothèses financières.
 */
@Component
public class HypotheseFinanciereMapper implements EntityMapper<HypotheseFinanciere, HypotheseFinanciereRequest, HypotheseFinanciereResponse> {

    @Override
    public HypotheseFinanciere toEntity(HypotheseFinanciereRequest req) {
        HypotheseFinanciere e = new HypotheseFinanciere();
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
        if (req.getTypeHypothese() != null) {
            e.setTypeHypothese(req.getTypeHypothese());
        }
        if (req.getValeur() != null) {
            e.setValeur(req.getValeur());
        }
        if (req.getUnite() != null) {
            e.setUnite(req.getUnite());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getDateDebutApplication() != null) {
            e.setDateDebutApplication(req.getDateDebutApplication());
        }
        if (req.getDateFinApplication() != null) {
            e.setDateFinApplication(req.getDateFinApplication());
        }
        if (req.getSourceInformation() != null) {
            e.setSourceInformation(req.getSourceInformation());
        }
        if (req.getEstValidee() != null) {
            e.setEstValidee(req.getEstValidee());
        }
        if (req.getValideePar() != null) {
            e.setValideePar(req.getValideePar());
        }
        if (req.getNumeroVersion() != null) {
            e.setNumeroVersion(req.getNumeroVersion());
        }
        return e;
    }

    @Override
    public void updateEntity(HypotheseFinanciere e, HypotheseFinanciereRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setProjetPrevisionId(req.getProjetPrevisionId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        if (req.getTypeHypothese() != null) {
            e.setTypeHypothese(req.getTypeHypothese());
        }
        if (req.getValeur() != null) {
            e.setValeur(req.getValeur());
        }
        e.setUnite(req.getUnite());
        e.setDeviseId(req.getDeviseId());
        e.setDateDebutApplication(req.getDateDebutApplication());
        e.setDateFinApplication(req.getDateFinApplication());
        e.setSourceInformation(req.getSourceInformation());
        if (req.getEstValidee() != null) {
            e.setEstValidee(req.getEstValidee());
        }
        e.setValideePar(req.getValideePar());
        if (req.getNumeroVersion() != null) {
            e.setNumeroVersion(req.getNumeroVersion());
        }
    }

    @Override
    public HypotheseFinanciereResponse toResponse(HypotheseFinanciere e) {
        HypotheseFinanciereResponse r = new HypotheseFinanciereResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setProjetPrevisionId(e.getProjetPrevisionId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setTypeHypothese(e.getTypeHypothese());
        r.setValeur(e.getValeur());
        r.setUnite(e.getUnite());
        r.setDeviseId(e.getDeviseId());
        r.setDateDebutApplication(e.getDateDebutApplication());
        r.setDateFinApplication(e.getDateFinApplication());
        r.setSourceInformation(e.getSourceInformation());
        r.setEstValidee(e.getEstValidee());
        r.setValideePar(e.getValideePar());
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
    public OptionResponse toOption(HypotheseFinanciere e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(HypotheseFinanciere e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(HypotheseFinanciere e) {
        return e.getEntiteId();
    }
}
