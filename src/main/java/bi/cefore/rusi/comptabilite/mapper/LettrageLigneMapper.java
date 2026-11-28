// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.mapper;

import bi.cefore.rusi.comptabilite.dto.request.LettrageLigneRequest;
import bi.cefore.rusi.comptabilite.dto.response.LettrageLigneResponse;
import bi.cefore.rusi.comptabilite.entity.LettrageLigne;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour lettrages lignes.
 */
@Component
public class LettrageLigneMapper implements EntityMapper<LettrageLigne, LettrageLigneRequest, LettrageLigneResponse> {

    @Override
    public LettrageLigne toEntity(LettrageLigneRequest req) {
        LettrageLigne e = new LettrageLigne();
        if (req.getLettrageId() != null) {
            e.setLettrageId(req.getLettrageId());
        }
        if (req.getPieceComptableLigneId() != null) {
            e.setPieceComptableLigneId(req.getPieceComptableLigneId());
        }
        if (req.getMontantLettrage() != null) {
            e.setMontantLettrage(req.getMontantLettrage());
        }
        return e;
    }

    @Override
    public void updateEntity(LettrageLigne e, LettrageLigneRequest req) {
        e.setLettrageId(req.getLettrageId());
        e.setPieceComptableLigneId(req.getPieceComptableLigneId());
        if (req.getMontantLettrage() != null) {
            e.setMontantLettrage(req.getMontantLettrage());
        }
    }

    @Override
    public LettrageLigneResponse toResponse(LettrageLigne e) {
        LettrageLigneResponse r = new LettrageLigneResponse();
        r.setId(e.getId());
        r.setLettrageId(e.getLettrageId());
        r.setPieceComptableLigneId(e.getPieceComptableLigneId());
        r.setMontantLettrage(e.getMontantLettrage());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(LettrageLigne e) {
        return new OptionResponse(e.getId(), null, "#" + e.getId());
    }

    @Override
    public void applyDefaults(LettrageLigne e, AutoFillContext ctx) {

    }
}
