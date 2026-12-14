// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.mapper;

import bi.cefore.rusi.referentiel.dto.request.TiersClientRequest;
import bi.cefore.rusi.referentiel.dto.response.TiersClientResponse;
import bi.cefore.rusi.referentiel.entity.TiersClient;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour tiers clients.
 */
@Component
public class TiersClientMapper implements EntityMapper<TiersClient, TiersClientRequest, TiersClientResponse> {

    @Override
    public TiersClient toEntity(TiersClientRequest req) {
        TiersClient e = new TiersClient();
        if (req.getTiersId() != null) {
            e.setTiersId(req.getTiersId());
        }
        if (req.getCompteCollectifId() != null) {
            e.setCompteCollectifId(req.getCompteCollectifId());
        }
        if (req.getCodeClient() != null) {
            e.setCodeClient(req.getCodeClient());
        }
        if (req.getLimiteCredit() != null) {
            e.setLimiteCredit(req.getLimiteCredit());
        }
        if (req.getConditionsPaiement() != null) {
            e.setConditionsPaiement(req.getConditionsPaiement());
        }
        if (req.getSoldeInitial() != null) {
            e.setSoldeInitial(req.getSoldeInitial());
        }
        if (req.getStatutClient() != null) {
            e.setStatutClient(req.getStatutClient());
        }
        return e;
    }

    @Override
    public void updateEntity(TiersClient e, TiersClientRequest req) {
        if (req.getTiersId() != null) {
            e.setTiersId(req.getTiersId());
        }
        if (req.getCompteCollectifId() != null) {
            e.setCompteCollectifId(req.getCompteCollectifId());
        }
        e.setCodeClient(req.getCodeClient());
        e.setLimiteCredit(req.getLimiteCredit());
        e.setConditionsPaiement(req.getConditionsPaiement());
        if (req.getSoldeInitial() != null) {
            e.setSoldeInitial(req.getSoldeInitial());
        }
        if (req.getStatutClient() != null) {
            e.setStatutClient(req.getStatutClient());
        }
    }

    @Override
    public TiersClientResponse toResponse(TiersClient e) {
        TiersClientResponse r = new TiersClientResponse();
        r.setId(e.getId());
        r.setTiersId(e.getTiersId());
        r.setCompteCollectifId(e.getCompteCollectifId());
        r.setCompteAuxiliaire(e.getCompteAuxiliaire());
        r.setCodeClient(e.getCodeClient());
        r.setLimiteCredit(e.getLimiteCredit());
        r.setConditionsPaiement(e.getConditionsPaiement());
        r.setSoldeInitial(e.getSoldeInitial());
        r.setStatutClient(e.getStatutClient());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(TiersClient e) {
        return new OptionResponse(e.getId(), null, e.getCodeClient());
    }

    @Override
    public void applyDefaults(TiersClient e, AutoFillContext ctx) {

    }
}
