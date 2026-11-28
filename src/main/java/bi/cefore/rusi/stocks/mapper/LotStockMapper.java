// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.stocks.dto.request.LotStockRequest;
import bi.cefore.rusi.stocks.dto.response.LotStockResponse;
import bi.cefore.rusi.stocks.entity.LotStock;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour lots stock.
 */
@Component
public class LotStockMapper implements EntityMapper<LotStock, LotStockRequest, LotStockResponse> {

    @Override
    public LotStock toEntity(LotStockRequest req) {
        LotStock e = new LotStock();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getArticleId() != null) {
            e.setArticleId(req.getArticleId());
        }
        if (req.getEntrepotId() != null) {
            e.setEntrepotId(req.getEntrepotId());
        }
        if (req.getEmplacementId() != null) {
            e.setEmplacementId(req.getEmplacementId());
        }
        if (req.getNumeroLot() != null) {
            e.setNumeroLot(req.getNumeroLot());
        }
        if (req.getDateFabrication() != null) {
            e.setDateFabrication(req.getDateFabrication());
        }
        if (req.getDatePeremption() != null) {
            e.setDatePeremption(req.getDatePeremption());
        }
        if (req.getDateReception() != null) {
            e.setDateReception(req.getDateReception());
        }
        if (req.getFournisseurId() != null) {
            e.setFournisseurId(req.getFournisseurId());
        }
        if (req.getQuantiteInitiale() != null) {
            e.setQuantiteInitiale(req.getQuantiteInitiale());
        }
        if (req.getQuantiteDisponible() != null) {
            e.setQuantiteDisponible(req.getQuantiteDisponible());
        }
        if (req.getCoutUnitaire() != null) {
            e.setCoutUnitaire(req.getCoutUnitaire());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(LotStock e, LotStockRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getArticleId() != null) {
            e.setArticleId(req.getArticleId());
        }
        if (req.getEntrepotId() != null) {
            e.setEntrepotId(req.getEntrepotId());
        }
        e.setEmplacementId(req.getEmplacementId());
        if (req.getNumeroLot() != null) {
            e.setNumeroLot(req.getNumeroLot());
        }
        e.setDateFabrication(req.getDateFabrication());
        e.setDatePeremption(req.getDatePeremption());
        e.setDateReception(req.getDateReception());
        e.setFournisseurId(req.getFournisseurId());
        if (req.getQuantiteInitiale() != null) {
            e.setQuantiteInitiale(req.getQuantiteInitiale());
        }
        if (req.getQuantiteDisponible() != null) {
            e.setQuantiteDisponible(req.getQuantiteDisponible());
        }
        if (req.getCoutUnitaire() != null) {
            e.setCoutUnitaire(req.getCoutUnitaire());
        }
        e.setDeviseId(req.getDeviseId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setObservation(req.getObservation());
    }

    @Override
    public LotStockResponse toResponse(LotStock e) {
        LotStockResponse r = new LotStockResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setArticleId(e.getArticleId());
        r.setEntrepotId(e.getEntrepotId());
        r.setEmplacementId(e.getEmplacementId());
        r.setNumeroLot(e.getNumeroLot());
        r.setDateFabrication(e.getDateFabrication());
        r.setDatePeremption(e.getDatePeremption());
        r.setDateReception(e.getDateReception());
        r.setFournisseurId(e.getFournisseurId());
        r.setQuantiteInitiale(e.getQuantiteInitiale());
        r.setQuantiteDisponible(e.getQuantiteDisponible());
        r.setCoutUnitaire(e.getCoutUnitaire());
        r.setDeviseId(e.getDeviseId());
        r.setStatut(e.getStatut());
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
    public OptionResponse toOption(LotStock e) {
        return new OptionResponse(e.getId(), e.getNumeroLot(), e.getNumeroLot());
    }

    @Override
    public void applyDefaults(LotStock e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getNumeroLot() == null || e.getNumeroLot().isBlank()) {
            e.setNumeroLot(ctx.prochainNumero("lots_stock"));
        }
    }

    @Override
    public String statutOf(LotStock e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(LotStock e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(LotStock e) {
        return e.getEntiteId();
    }
}
