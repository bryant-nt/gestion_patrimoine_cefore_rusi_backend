// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.mapper;

import bi.cefore.rusi.comptabilite.dto.request.ModeleEcritureRequest;
import bi.cefore.rusi.comptabilite.dto.response.ModeleEcritureResponse;
import bi.cefore.rusi.comptabilite.entity.ModeleEcriture;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour modèles écritures.
 */
@Component
public class ModeleEcritureMapper implements EntityMapper<ModeleEcriture, ModeleEcritureRequest, ModeleEcritureResponse> {

    @Override
    public ModeleEcriture toEntity(ModeleEcritureRequest req) {
        ModeleEcriture e = new ModeleEcriture();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getJournalId() != null) {
            e.setJournalId(req.getJournalId());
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
        if (req.getTypeOperation() != null) {
            e.setTypeOperation(req.getTypeOperation());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        if (req.getCreePar() != null) {
            e.setCreePar(req.getCreePar());
        }
        return e;
    }

    @Override
    public void updateEntity(ModeleEcriture e, ModeleEcritureRequest req) {
        e.setEntiteId(req.getEntiteId());
        e.setJournalId(req.getJournalId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        e.setTypeOperation(req.getTypeOperation());
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        e.setCreePar(req.getCreePar());
    }

    @Override
    public ModeleEcritureResponse toResponse(ModeleEcriture e) {
        ModeleEcritureResponse r = new ModeleEcritureResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setJournalId(e.getJournalId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setTypeOperation(e.getTypeOperation());
        r.setEstActif(e.getEstActif());
        r.setCreePar(e.getCreePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(ModeleEcriture e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(ModeleEcriture e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getCreePar() == null) {
            e.setCreePar(ctx.utilisateurId());
        }
    }

    @Override
    public Long entiteOf(ModeleEcriture e) {
        return e.getEntiteId();
    }
}
