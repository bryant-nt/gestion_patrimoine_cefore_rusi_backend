// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.stocks.dto.request.MouvementStockLigneRequest;
import bi.cefore.rusi.stocks.dto.response.MouvementStockLigneResponse;
import bi.cefore.rusi.stocks.entity.MouvementStockLigne;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour mouvements stock lignes.
 */
@Component
public class MouvementStockLigneMapper implements EntityMapper<MouvementStockLigne, MouvementStockLigneRequest, MouvementStockLigneResponse> {

    @Override
    public MouvementStockLigne toEntity(MouvementStockLigneRequest req) {
        MouvementStockLigne e = new MouvementStockLigne();
        if (req.getMouvementStockId() != null) {
            e.setMouvementStockId(req.getMouvementStockId());
        }
        if (req.getArticleId() != null) {
            e.setArticleId(req.getArticleId());
        }
        if (req.getEmplacementSourceId() != null) {
            e.setEmplacementSourceId(req.getEmplacementSourceId());
        }
        if (req.getEmplacementDestinationId() != null) {
            e.setEmplacementDestinationId(req.getEmplacementDestinationId());
        }
        if (req.getLotStockId() != null) {
            e.setLotStockId(req.getLotStockId());
        }
        if (req.getQuantite() != null) {
            e.setQuantite(req.getQuantite());
        }
        if (req.getUniteMesureId() != null) {
            e.setUniteMesureId(req.getUniteMesureId());
        }
        if (req.getCoutUnitaire() != null) {
            e.setCoutUnitaire(req.getCoutUnitaire());
        }
        if (req.getMontantTotal() != null) {
            e.setMontantTotal(req.getMontantTotal());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(MouvementStockLigne e, MouvementStockLigneRequest req) {
        if (req.getMouvementStockId() != null) {
            e.setMouvementStockId(req.getMouvementStockId());
        }
        if (req.getArticleId() != null) {
            e.setArticleId(req.getArticleId());
        }
        e.setEmplacementSourceId(req.getEmplacementSourceId());
        e.setEmplacementDestinationId(req.getEmplacementDestinationId());
        e.setLotStockId(req.getLotStockId());
        if (req.getQuantite() != null) {
            e.setQuantite(req.getQuantite());
        }
        if (req.getUniteMesureId() != null) {
            e.setUniteMesureId(req.getUniteMesureId());
        }
        if (req.getCoutUnitaire() != null) {
            e.setCoutUnitaire(req.getCoutUnitaire());
        }
        if (req.getMontantTotal() != null) {
            e.setMontantTotal(req.getMontantTotal());
        }
        e.setDeviseId(req.getDeviseId());
        e.setObservation(req.getObservation());
    }

    @Override
    public MouvementStockLigneResponse toResponse(MouvementStockLigne e) {
        MouvementStockLigneResponse r = new MouvementStockLigneResponse();
        r.setId(e.getId());
        r.setMouvementStockId(e.getMouvementStockId());
        r.setArticleId(e.getArticleId());
        r.setEmplacementSourceId(e.getEmplacementSourceId());
        r.setEmplacementDestinationId(e.getEmplacementDestinationId());
        r.setLotStockId(e.getLotStockId());
        r.setQuantite(e.getQuantite());
        r.setUniteMesureId(e.getUniteMesureId());
        r.setCoutUnitaire(e.getCoutUnitaire());
        r.setMontantTotal(e.getMontantTotal());
        r.setDeviseId(e.getDeviseId());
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
    public OptionResponse toOption(MouvementStockLigne e) {
        return new OptionResponse(e.getId(), null, e.getObservation());
    }

    @Override
    public void applyDefaults(MouvementStockLigne e, AutoFillContext ctx) {

    }
}
