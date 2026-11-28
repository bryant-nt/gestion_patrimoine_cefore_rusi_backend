// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.stocks.dto.request.RequisitionStockLigneRequest;
import bi.cefore.rusi.stocks.dto.response.RequisitionStockLigneResponse;
import bi.cefore.rusi.stocks.entity.RequisitionStockLigne;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour réquisitions stock lignes.
 */
@Component
public class RequisitionStockLigneMapper implements EntityMapper<RequisitionStockLigne, RequisitionStockLigneRequest, RequisitionStockLigneResponse> {

    @Override
    public RequisitionStockLigne toEntity(RequisitionStockLigneRequest req) {
        RequisitionStockLigne e = new RequisitionStockLigne();
        if (req.getRequisitionStockId() != null) {
            e.setRequisitionStockId(req.getRequisitionStockId());
        }
        if (req.getArticleId() != null) {
            e.setArticleId(req.getArticleId());
        }
        if (req.getQuantiteDemandee() != null) {
            e.setQuantiteDemandee(req.getQuantiteDemandee());
        }
        if (req.getQuantiteDisponible() != null) {
            e.setQuantiteDisponible(req.getQuantiteDisponible());
        }
        if (req.getQuantiteAccordee() != null) {
            e.setQuantiteAccordee(req.getQuantiteAccordee());
        }
        if (req.getQuantiteServie() != null) {
            e.setQuantiteServie(req.getQuantiteServie());
        }
        if (req.getUniteMesureId() != null) {
            e.setUniteMesureId(req.getUniteMesureId());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(RequisitionStockLigne e, RequisitionStockLigneRequest req) {
        if (req.getRequisitionStockId() != null) {
            e.setRequisitionStockId(req.getRequisitionStockId());
        }
        if (req.getArticleId() != null) {
            e.setArticleId(req.getArticleId());
        }
        if (req.getQuantiteDemandee() != null) {
            e.setQuantiteDemandee(req.getQuantiteDemandee());
        }
        if (req.getQuantiteDisponible() != null) {
            e.setQuantiteDisponible(req.getQuantiteDisponible());
        }
        if (req.getQuantiteAccordee() != null) {
            e.setQuantiteAccordee(req.getQuantiteAccordee());
        }
        if (req.getQuantiteServie() != null) {
            e.setQuantiteServie(req.getQuantiteServie());
        }
        if (req.getUniteMesureId() != null) {
            e.setUniteMesureId(req.getUniteMesureId());
        }
        e.setObservation(req.getObservation());
    }

    @Override
    public RequisitionStockLigneResponse toResponse(RequisitionStockLigne e) {
        RequisitionStockLigneResponse r = new RequisitionStockLigneResponse();
        r.setId(e.getId());
        r.setRequisitionStockId(e.getRequisitionStockId());
        r.setArticleId(e.getArticleId());
        r.setQuantiteDemandee(e.getQuantiteDemandee());
        r.setQuantiteDisponible(e.getQuantiteDisponible());
        r.setQuantiteAccordee(e.getQuantiteAccordee());
        r.setQuantiteServie(e.getQuantiteServie());
        r.setUniteMesureId(e.getUniteMesureId());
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
    public OptionResponse toOption(RequisitionStockLigne e) {
        return new OptionResponse(e.getId(), null, e.getObservation());
    }

    @Override
    public void applyDefaults(RequisitionStockLigne e, AutoFillContext ctx) {

    }
}
