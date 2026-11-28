// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.mapper;

import bi.cefore.rusi.previsions.dto.request.BilanPrevisionnelRequest;
import bi.cefore.rusi.previsions.dto.response.BilanPrevisionnelResponse;
import bi.cefore.rusi.previsions.entity.BilanPrevisionnel;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour bilans prévisionnels.
 */
@Component
public class BilanPrevisionnelMapper implements EntityMapper<BilanPrevisionnel, BilanPrevisionnelRequest, BilanPrevisionnelResponse> {

    @Override
    public BilanPrevisionnel toEntity(BilanPrevisionnelRequest req) {
        BilanPrevisionnel e = new BilanPrevisionnel();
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
        if (req.getDateBilan() != null) {
            e.setDateBilan(req.getDateBilan());
        }
        if (req.getTotalActif() != null) {
            e.setTotalActif(req.getTotalActif());
        }
        if (req.getTotalPassif() != null) {
            e.setTotalPassif(req.getTotalPassif());
        }
        if (req.getResultatPrevisionnel() != null) {
            e.setResultatPrevisionnel(req.getResultatPrevisionnel());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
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
    public void updateEntity(BilanPrevisionnel e, BilanPrevisionnelRequest req) {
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
        if (req.getDateBilan() != null) {
            e.setDateBilan(req.getDateBilan());
        }
        if (req.getTotalActif() != null) {
            e.setTotalActif(req.getTotalActif());
        }
        if (req.getTotalPassif() != null) {
            e.setTotalPassif(req.getTotalPassif());
        }
        if (req.getResultatPrevisionnel() != null) {
            e.setResultatPrevisionnel(req.getResultatPrevisionnel());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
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
    public BilanPrevisionnelResponse toResponse(BilanPrevisionnel e) {
        BilanPrevisionnelResponse r = new BilanPrevisionnelResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setProjetPrevisionId(e.getProjetPrevisionId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDateBilan(e.getDateBilan());
        r.setTotalActif(e.getTotalActif());
        r.setTotalPassif(e.getTotalPassif());
        r.setResultatPrevisionnel(e.getResultatPrevisionnel());
        r.setDeviseId(e.getDeviseId());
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
    public OptionResponse toOption(BilanPrevisionnel e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(BilanPrevisionnel e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getCreePar() == null) {
            e.setCreePar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(BilanPrevisionnel e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(BilanPrevisionnel e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(BilanPrevisionnel e) {
        return e.getEntiteId();
    }
}
