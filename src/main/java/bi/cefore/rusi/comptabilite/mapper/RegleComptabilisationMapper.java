// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.mapper;

import bi.cefore.rusi.comptabilite.dto.request.RegleComptabilisationRequest;
import bi.cefore.rusi.comptabilite.dto.response.RegleComptabilisationResponse;
import bi.cefore.rusi.comptabilite.entity.RegleComptabilisation;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour règles comptabilisation.
 */
@Component
public class RegleComptabilisationMapper implements EntityMapper<RegleComptabilisation, RegleComptabilisationRequest, RegleComptabilisationResponse> {

    @Override
    public RegleComptabilisation toEntity(RegleComptabilisationRequest req) {
        RegleComptabilisation e = new RegleComptabilisation();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getSourceModule() != null) {
            e.setSourceModule(req.getSourceModule());
        }
        if (req.getTypeOperation() != null) {
            e.setTypeOperation(req.getTypeOperation());
        }
        if (req.getJournalId() != null) {
            e.setJournalId(req.getJournalId());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getComptabilisationAutomatique() != null) {
            e.setComptabilisationAutomatique(req.getComptabilisationAutomatique());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(RegleComptabilisation e, RegleComptabilisationRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getSourceModule() != null) {
            e.setSourceModule(req.getSourceModule());
        }
        if (req.getTypeOperation() != null) {
            e.setTypeOperation(req.getTypeOperation());
        }
        e.setJournalId(req.getJournalId());
        e.setDescription(req.getDescription());
        if (req.getComptabilisationAutomatique() != null) {
            e.setComptabilisationAutomatique(req.getComptabilisationAutomatique());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public RegleComptabilisationResponse toResponse(RegleComptabilisation e) {
        RegleComptabilisationResponse r = new RegleComptabilisationResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setSourceModule(e.getSourceModule());
        r.setTypeOperation(e.getTypeOperation());
        r.setJournalId(e.getJournalId());
        r.setDescription(e.getDescription());
        r.setComptabilisationAutomatique(e.getComptabilisationAutomatique());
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
    public OptionResponse toOption(RegleComptabilisation e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(RegleComptabilisation e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(RegleComptabilisation e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(RegleComptabilisation e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(RegleComptabilisation e) {
        return e.getEntiteId();
    }
}
