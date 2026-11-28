// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.stocks.dto.request.SeuilStockRequest;
import bi.cefore.rusi.stocks.dto.response.SeuilStockResponse;
import bi.cefore.rusi.stocks.entity.SeuilStock;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour seuils stock.
 */
@Component
public class SeuilStockMapper implements EntityMapper<SeuilStock, SeuilStockRequest, SeuilStockResponse> {

    @Override
    public SeuilStock toEntity(SeuilStockRequest req) {
        SeuilStock e = new SeuilStock();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getArticleId() != null) {
            e.setArticleId(req.getArticleId());
        }
        if (req.getEntrepotId() != null) {
            e.setEntrepotId(req.getEntrepotId());
        }
        if (req.getQuantiteMinimale() != null) {
            e.setQuantiteMinimale(req.getQuantiteMinimale());
        }
        if (req.getQuantiteMaximale() != null) {
            e.setQuantiteMaximale(req.getQuantiteMaximale());
        }
        if (req.getStockSecurite() != null) {
            e.setStockSecurite(req.getStockSecurite());
        }
        if (req.getPointCommande() != null) {
            e.setPointCommande(req.getPointCommande());
        }
        if (req.getQuantiteReapprovisionnement() != null) {
            e.setQuantiteReapprovisionnement(req.getQuantiteReapprovisionnement());
        }
        if (req.getDelaiApprovisionnement() != null) {
            e.setDelaiApprovisionnement(req.getDelaiApprovisionnement());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        return e;
    }

    @Override
    public void updateEntity(SeuilStock e, SeuilStockRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getArticleId() != null) {
            e.setArticleId(req.getArticleId());
        }
        if (req.getEntrepotId() != null) {
            e.setEntrepotId(req.getEntrepotId());
        }
        if (req.getQuantiteMinimale() != null) {
            e.setQuantiteMinimale(req.getQuantiteMinimale());
        }
        e.setQuantiteMaximale(req.getQuantiteMaximale());
        if (req.getStockSecurite() != null) {
            e.setStockSecurite(req.getStockSecurite());
        }
        if (req.getPointCommande() != null) {
            e.setPointCommande(req.getPointCommande());
        }
        if (req.getQuantiteReapprovisionnement() != null) {
            e.setQuantiteReapprovisionnement(req.getQuantiteReapprovisionnement());
        }
        e.setDelaiApprovisionnement(req.getDelaiApprovisionnement());
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
    }

    @Override
    public SeuilStockResponse toResponse(SeuilStock e) {
        SeuilStockResponse r = new SeuilStockResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setArticleId(e.getArticleId());
        r.setEntrepotId(e.getEntrepotId());
        r.setQuantiteMinimale(e.getQuantiteMinimale());
        r.setQuantiteMaximale(e.getQuantiteMaximale());
        r.setStockSecurite(e.getStockSecurite());
        r.setPointCommande(e.getPointCommande());
        r.setQuantiteReapprovisionnement(e.getQuantiteReapprovisionnement());
        r.setDelaiApprovisionnement(e.getDelaiApprovisionnement());
        r.setEstActif(e.getEstActif());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(SeuilStock e) {
        return new OptionResponse(e.getId(), null, "#" + e.getId());
    }

    @Override
    public void applyDefaults(SeuilStock e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(SeuilStock e) {
        return e.getEntiteId();
    }
}
