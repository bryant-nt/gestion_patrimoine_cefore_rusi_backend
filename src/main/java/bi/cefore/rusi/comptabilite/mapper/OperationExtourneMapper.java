// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.mapper;

import bi.cefore.rusi.comptabilite.dto.request.OperationExtourneRequest;
import bi.cefore.rusi.comptabilite.dto.response.OperationExtourneResponse;
import bi.cefore.rusi.comptabilite.entity.OperationExtourne;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour opérations extourne.
 */
@Component
public class OperationExtourneMapper implements EntityMapper<OperationExtourne, OperationExtourneRequest, OperationExtourneResponse> {

    @Override
    public OperationExtourne toEntity(OperationExtourneRequest req) {
        OperationExtourne e = new OperationExtourne();
        if (req.getPieceOrigineId() != null) {
            e.setPieceOrigineId(req.getPieceOrigineId());
        }
        if (req.getPieceExtourneId() != null) {
            e.setPieceExtourneId(req.getPieceExtourneId());
        }
        if (req.getDateExtourne() != null) {
            e.setDateExtourne(req.getDateExtourne());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(OperationExtourne e, OperationExtourneRequest req) {
        e.setPieceOrigineId(req.getPieceOrigineId());
        e.setPieceExtourneId(req.getPieceExtourneId());
        if (req.getDateExtourne() != null) {
            e.setDateExtourne(req.getDateExtourne());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        e.setUtilisateurId(req.getUtilisateurId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public OperationExtourneResponse toResponse(OperationExtourne e) {
        OperationExtourneResponse r = new OperationExtourneResponse();
        r.setId(e.getId());
        r.setPieceOrigineId(e.getPieceOrigineId());
        r.setPieceExtourneId(e.getPieceExtourneId());
        r.setDateExtourne(e.getDateExtourne());
        r.setMotif(e.getMotif());
        r.setUtilisateurId(e.getUtilisateurId());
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
    public OptionResponse toOption(OperationExtourne e) {
        return new OptionResponse(e.getId(), null, e.getMotif());
    }

    @Override
    public void applyDefaults(OperationExtourne e, AutoFillContext ctx) {

    }

    @Override
    public String statutOf(OperationExtourne e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(OperationExtourne e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }
}
