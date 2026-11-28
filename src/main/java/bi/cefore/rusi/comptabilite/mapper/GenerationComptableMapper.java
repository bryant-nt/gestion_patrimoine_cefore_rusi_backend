// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.mapper;

import bi.cefore.rusi.comptabilite.dto.request.GenerationComptableRequest;
import bi.cefore.rusi.comptabilite.dto.response.GenerationComptableResponse;
import bi.cefore.rusi.comptabilite.entity.GenerationComptable;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour générations comptables.
 */
@Component
public class GenerationComptableMapper implements EntityMapper<GenerationComptable, GenerationComptableRequest, GenerationComptableResponse> {

    @Override
    public GenerationComptable toEntity(GenerationComptableRequest req) {
        GenerationComptable e = new GenerationComptable();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getRegleComptabilisationId() != null) {
            e.setRegleComptabilisationId(req.getRegleComptabilisationId());
        }
        if (req.getSourceModule() != null) {
            e.setSourceModule(req.getSourceModule());
        }
        if (req.getSourceTable() != null) {
            e.setSourceTable(req.getSourceTable());
        }
        if (req.getSourceId() != null) {
            e.setSourceId(req.getSourceId());
        }
        if (req.getPieceComptableId() != null) {
            e.setPieceComptableId(req.getPieceComptableId());
        }
        if (req.getDateGeneration() != null) {
            e.setDateGeneration(req.getDateGeneration());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getMessage() != null) {
            e.setMessage(req.getMessage());
        }
        if (req.getGenerePar() != null) {
            e.setGenerePar(req.getGenerePar());
        }
        return e;
    }

    @Override
    public void updateEntity(GenerationComptable e, GenerationComptableRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setRegleComptabilisationId(req.getRegleComptabilisationId());
        if (req.getSourceModule() != null) {
            e.setSourceModule(req.getSourceModule());
        }
        if (req.getSourceTable() != null) {
            e.setSourceTable(req.getSourceTable());
        }
        if (req.getSourceId() != null) {
            e.setSourceId(req.getSourceId());
        }
        e.setPieceComptableId(req.getPieceComptableId());
        if (req.getDateGeneration() != null) {
            e.setDateGeneration(req.getDateGeneration());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setMessage(req.getMessage());
        e.setGenerePar(req.getGenerePar());
    }

    @Override
    public GenerationComptableResponse toResponse(GenerationComptable e) {
        GenerationComptableResponse r = new GenerationComptableResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setRegleComptabilisationId(e.getRegleComptabilisationId());
        r.setSourceModule(e.getSourceModule());
        r.setSourceTable(e.getSourceTable());
        r.setSourceId(e.getSourceId());
        r.setPieceComptableId(e.getPieceComptableId());
        r.setDateGeneration(e.getDateGeneration());
        r.setStatut(e.getStatut());
        r.setMessage(e.getMessage());
        r.setGenerePar(e.getGenerePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(GenerationComptable e) {
        return new OptionResponse(e.getId(), null, e.getSourceModule());
    }

    @Override
    public void applyDefaults(GenerationComptable e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateGeneration() == null) {
            e.setDateGeneration(LocalDateTime.now());
        }
        if (e.getGenerePar() == null) {
            e.setGenerePar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(GenerationComptable e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(GenerationComptable e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "GENEREE";
    }

    @Override
    public Long entiteOf(GenerationComptable e) {
        return e.getEntiteId();
    }
}
