// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.mapper;

import bi.cefore.rusi.budget.dto.request.ActivitePtbaRequest;
import bi.cefore.rusi.budget.dto.response.ActivitePtbaResponse;
import bi.cefore.rusi.budget.entity.ActivitePtba;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour activités ptba.
 */
@Component
public class ActivitePtbaMapper implements EntityMapper<ActivitePtba, ActivitePtbaRequest, ActivitePtbaResponse> {

    @Override
    public ActivitePtba toEntity(ActivitePtbaRequest req) {
        ActivitePtba e = new ActivitePtba();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getProgrammeBudgetaireId() != null) {
            e.setProgrammeBudgetaireId(req.getProgrammeBudgetaireId());
        }
        if (req.getProjetId() != null) {
            e.setProjetId(req.getProjetId());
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
        if (req.getObjectif() != null) {
            e.setObjectif(req.getObjectif());
        }
        if (req.getResponsableId() != null) {
            e.setResponsableId(req.getResponsableId());
        }
        if (req.getDateDebutPrevue() != null) {
            e.setDateDebutPrevue(req.getDateDebutPrevue());
        }
        if (req.getDateFinPrevue() != null) {
            e.setDateFinPrevue(req.getDateFinPrevue());
        }
        if (req.getResultatAttendu() != null) {
            e.setResultatAttendu(req.getResultatAttendu());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(ActivitePtba e, ActivitePtbaRequest req) {
        e.setEntiteId(req.getEntiteId());
        e.setProgrammeBudgetaireId(req.getProgrammeBudgetaireId());
        e.setProjetId(req.getProjetId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        e.setObjectif(req.getObjectif());
        e.setResponsableId(req.getResponsableId());
        e.setDateDebutPrevue(req.getDateDebutPrevue());
        e.setDateFinPrevue(req.getDateFinPrevue());
        e.setResultatAttendu(req.getResultatAttendu());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public ActivitePtbaResponse toResponse(ActivitePtba e) {
        ActivitePtbaResponse r = new ActivitePtbaResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setProgrammeBudgetaireId(e.getProgrammeBudgetaireId());
        r.setProjetId(e.getProjetId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setObjectif(e.getObjectif());
        r.setResponsableId(e.getResponsableId());
        r.setDateDebutPrevue(e.getDateDebutPrevue());
        r.setDateFinPrevue(e.getDateFinPrevue());
        r.setResultatAttendu(e.getResultatAttendu());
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
    public OptionResponse toOption(ActivitePtba e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(ActivitePtba e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(ActivitePtba e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(ActivitePtba e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(ActivitePtba e) {
        return e.getEntiteId();
    }
}
