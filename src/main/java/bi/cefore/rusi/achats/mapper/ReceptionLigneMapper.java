// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.mapper;

import bi.cefore.rusi.achats.dto.request.ReceptionLigneRequest;
import bi.cefore.rusi.achats.dto.response.ReceptionLigneResponse;
import bi.cefore.rusi.achats.entity.ReceptionLigne;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour réceptions lignes.
 */
@Component
public class ReceptionLigneMapper implements EntityMapper<ReceptionLigne, ReceptionLigneRequest, ReceptionLigneResponse> {

    @Override
    public ReceptionLigne toEntity(ReceptionLigneRequest req) {
        ReceptionLigne e = new ReceptionLigne();
        if (req.getReceptionId() != null) {
            e.setReceptionId(req.getReceptionId());
        }
        if (req.getCommandeAchatLigneId() != null) {
            e.setCommandeAchatLigneId(req.getCommandeAchatLigneId());
        }
        if (req.getQuantiteAttendue() != null) {
            e.setQuantiteAttendue(req.getQuantiteAttendue());
        }
        if (req.getQuantiteRecue() != null) {
            e.setQuantiteRecue(req.getQuantiteRecue());
        }
        if (req.getQuantiteAcceptee() != null) {
            e.setQuantiteAcceptee(req.getQuantiteAcceptee());
        }
        if (req.getQuantiteRejetee() != null) {
            e.setQuantiteRejetee(req.getQuantiteRejetee());
        }
        if (req.getMotifRejet() != null) {
            e.setMotifRejet(req.getMotifRejet());
        }
        if (req.getEtatConformite() != null) {
            e.setEtatConformite(req.getEtatConformite());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(ReceptionLigne e, ReceptionLigneRequest req) {
        if (req.getReceptionId() != null) {
            e.setReceptionId(req.getReceptionId());
        }
        if (req.getCommandeAchatLigneId() != null) {
            e.setCommandeAchatLigneId(req.getCommandeAchatLigneId());
        }
        if (req.getQuantiteAttendue() != null) {
            e.setQuantiteAttendue(req.getQuantiteAttendue());
        }
        if (req.getQuantiteRecue() != null) {
            e.setQuantiteRecue(req.getQuantiteRecue());
        }
        if (req.getQuantiteAcceptee() != null) {
            e.setQuantiteAcceptee(req.getQuantiteAcceptee());
        }
        if (req.getQuantiteRejetee() != null) {
            e.setQuantiteRejetee(req.getQuantiteRejetee());
        }
        e.setMotifRejet(req.getMotifRejet());
        if (req.getEtatConformite() != null) {
            e.setEtatConformite(req.getEtatConformite());
        }
        e.setObservation(req.getObservation());
    }

    @Override
    public ReceptionLigneResponse toResponse(ReceptionLigne e) {
        ReceptionLigneResponse r = new ReceptionLigneResponse();
        r.setId(e.getId());
        r.setReceptionId(e.getReceptionId());
        r.setCommandeAchatLigneId(e.getCommandeAchatLigneId());
        r.setQuantiteAttendue(e.getQuantiteAttendue());
        r.setQuantiteRecue(e.getQuantiteRecue());
        r.setQuantiteAcceptee(e.getQuantiteAcceptee());
        r.setQuantiteRejetee(e.getQuantiteRejetee());
        r.setMotifRejet(e.getMotifRejet());
        r.setEtatConformite(e.getEtatConformite());
        r.setObservation(e.getObservation());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(ReceptionLigne e) {
        return new OptionResponse(e.getId(), null, e.getMotifRejet());
    }

    @Override
    public void applyDefaults(ReceptionLigne e, AutoFillContext ctx) {

    }
}
