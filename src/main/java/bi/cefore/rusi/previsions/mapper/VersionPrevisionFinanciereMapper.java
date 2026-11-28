// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.mapper;

import bi.cefore.rusi.previsions.dto.request.VersionPrevisionFinanciereRequest;
import bi.cefore.rusi.previsions.dto.response.VersionPrevisionFinanciereResponse;
import bi.cefore.rusi.previsions.entity.VersionPrevisionFinanciere;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.shared.util.JsonUtils;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour versions prévisions financières.
 */
@Component
public class VersionPrevisionFinanciereMapper implements EntityMapper<VersionPrevisionFinanciere, VersionPrevisionFinanciereRequest, VersionPrevisionFinanciereResponse> {

    @Override
    public VersionPrevisionFinanciere toEntity(VersionPrevisionFinanciereRequest req) {
        VersionPrevisionFinanciere e = new VersionPrevisionFinanciere();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getProjetPrevisionId() != null) {
            e.setProjetPrevisionId(req.getProjetPrevisionId());
        }
        if (req.getNumeroVersion() != null) {
            e.setNumeroVersion(req.getNumeroVersion());
        }
        if (req.getCodeVersion() != null) {
            e.setCodeVersion(req.getCodeVersion());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getTypeScenario() != null) {
            e.setTypeScenario(req.getTypeScenario());
        }
        if (req.getDateElaboration() != null) {
            e.setDateElaboration(req.getDateElaboration());
        }
        if (req.getDateValidation() != null) {
            e.setDateValidation(req.getDateValidation());
        }
        if (JsonUtils.normaliser(req.getHypothesesJson()) != null) {
            e.setHypothesesJson(JsonUtils.normaliser(req.getHypothesesJson()));
        }
        if (req.getEstVersionReference() != null) {
            e.setEstVersionReference(req.getEstVersionReference());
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
        return e;
    }

    @Override
    public void updateEntity(VersionPrevisionFinanciere e, VersionPrevisionFinanciereRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getProjetPrevisionId() != null) {
            e.setProjetPrevisionId(req.getProjetPrevisionId());
        }
        if (req.getNumeroVersion() != null) {
            e.setNumeroVersion(req.getNumeroVersion());
        }
        if (req.getCodeVersion() != null) {
            e.setCodeVersion(req.getCodeVersion());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        if (req.getTypeScenario() != null) {
            e.setTypeScenario(req.getTypeScenario());
        }
        if (req.getDateElaboration() != null) {
            e.setDateElaboration(req.getDateElaboration());
        }
        e.setDateValidation(req.getDateValidation());
        e.setHypothesesJson(JsonUtils.normaliser(req.getHypothesesJson()));
        if (req.getEstVersionReference() != null) {
            e.setEstVersionReference(req.getEstVersionReference());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setCreePar(req.getCreePar());
        e.setValidePar(req.getValidePar());
    }

    @Override
    public VersionPrevisionFinanciereResponse toResponse(VersionPrevisionFinanciere e) {
        VersionPrevisionFinanciereResponse r = new VersionPrevisionFinanciereResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setProjetPrevisionId(e.getProjetPrevisionId());
        r.setNumeroVersion(e.getNumeroVersion());
        r.setCodeVersion(e.getCodeVersion());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setTypeScenario(e.getTypeScenario());
        r.setDateElaboration(e.getDateElaboration());
        r.setDateValidation(e.getDateValidation());
        r.setHypothesesJson(e.getHypothesesJson());
        r.setEstVersionReference(e.getEstVersionReference());
        r.setStatut(e.getStatut());
        r.setCreePar(e.getCreePar());
        r.setValidePar(e.getValidePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(VersionPrevisionFinanciere e) {
        return new OptionResponse(e.getId(), null, e.getLibelle());
    }

    @Override
    public void applyDefaults(VersionPrevisionFinanciere e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateElaboration() == null) {
            e.setDateElaboration(LocalDateTime.now());
        }
        if (e.getCreePar() == null) {
            e.setCreePar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(VersionPrevisionFinanciere e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(VersionPrevisionFinanciere e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(VersionPrevisionFinanciere e) {
        return e.getEntiteId();
    }
}
