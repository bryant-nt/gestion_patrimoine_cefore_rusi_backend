// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.mapper;

import bi.cefore.rusi.budget.dto.request.ProgrammeBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.ProgrammeBudgetaireResponse;
import bi.cefore.rusi.budget.entity.ProgrammeBudgetaire;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour programmes budgétaires.
 */
@Component
public class ProgrammeBudgetaireMapper implements EntityMapper<ProgrammeBudgetaire, ProgrammeBudgetaireRequest, ProgrammeBudgetaireResponse> {

    @Override
    public ProgrammeBudgetaire toEntity(ProgrammeBudgetaireRequest req) {
        ProgrammeBudgetaire e = new ProgrammeBudgetaire();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getProgrammeParentId() != null) {
            e.setProgrammeParentId(req.getProgrammeParentId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeProgramme() != null) {
            e.setTypeProgramme(req.getTypeProgramme());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getObjectif() != null) {
            e.setObjectif(req.getObjectif());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(ProgrammeBudgetaire e, ProgrammeBudgetaireRequest req) {
        e.setEntiteId(req.getEntiteId());
        e.setProgrammeParentId(req.getProgrammeParentId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeProgramme() != null) {
            e.setTypeProgramme(req.getTypeProgramme());
        }
        e.setDescription(req.getDescription());
        e.setObjectif(req.getObjectif());
        e.setDateDebut(req.getDateDebut());
        e.setDateFin(req.getDateFin());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public ProgrammeBudgetaireResponse toResponse(ProgrammeBudgetaire e) {
        ProgrammeBudgetaireResponse r = new ProgrammeBudgetaireResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setProgrammeParentId(e.getProgrammeParentId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setTypeProgramme(e.getTypeProgramme());
        r.setDescription(e.getDescription());
        r.setObjectif(e.getObjectif());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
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
    public OptionResponse toOption(ProgrammeBudgetaire e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(ProgrammeBudgetaire e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(ProgrammeBudgetaire e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(ProgrammeBudgetaire e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(ProgrammeBudgetaire e) {
        return e.getEntiteId();
    }
}
