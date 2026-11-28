// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.mapper;

import bi.cefore.rusi.previsions.dto.request.CompteResultatPrevisionnelRequest;
import bi.cefore.rusi.previsions.dto.response.CompteResultatPrevisionnelResponse;
import bi.cefore.rusi.previsions.entity.CompteResultatPrevisionnel;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour comptes résultat prévisionnels.
 */
@Component
public class CompteResultatPrevisionnelMapper implements EntityMapper<CompteResultatPrevisionnel, CompteResultatPrevisionnelRequest, CompteResultatPrevisionnelResponse> {

    @Override
    public CompteResultatPrevisionnel toEntity(CompteResultatPrevisionnelRequest req) {
        CompteResultatPrevisionnel e = new CompteResultatPrevisionnel();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getProjetPrevisionId() != null) {
            e.setProjetPrevisionId(req.getProjetPrevisionId());
        }
        if (req.getVersionPrevisionId() != null) {
            e.setVersionPrevisionId(req.getVersionPrevisionId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getTotalProduits() != null) {
            e.setTotalProduits(req.getTotalProduits());
        }
        if (req.getTotalCharges() != null) {
            e.setTotalCharges(req.getTotalCharges());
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
        return e;
    }

    @Override
    public void updateEntity(CompteResultatPrevisionnel e, CompteResultatPrevisionnelRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setProjetPrevisionId(req.getProjetPrevisionId());
        e.setVersionPrevisionId(req.getVersionPrevisionId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getTotalProduits() != null) {
            e.setTotalProduits(req.getTotalProduits());
        }
        if (req.getTotalCharges() != null) {
            e.setTotalCharges(req.getTotalCharges());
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
    }

    @Override
    public CompteResultatPrevisionnelResponse toResponse(CompteResultatPrevisionnel e) {
        CompteResultatPrevisionnelResponse r = new CompteResultatPrevisionnelResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setProjetPrevisionId(e.getProjetPrevisionId());
        r.setVersionPrevisionId(e.getVersionPrevisionId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setTotalProduits(e.getTotalProduits());
        r.setTotalCharges(e.getTotalCharges());
        r.setResultatPrevisionnel(e.getResultatPrevisionnel());
        r.setDeviseId(e.getDeviseId());
        r.setStatut(e.getStatut());
        r.setCreePar(e.getCreePar());
        r.setValidePar(e.getValidePar());
        r.setDateValidation(e.getDateValidation());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(CompteResultatPrevisionnel e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(CompteResultatPrevisionnel e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getCreePar() == null) {
            e.setCreePar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(CompteResultatPrevisionnel e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(CompteResultatPrevisionnel e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(CompteResultatPrevisionnel e) {
        return e.getEntiteId();
    }
}
