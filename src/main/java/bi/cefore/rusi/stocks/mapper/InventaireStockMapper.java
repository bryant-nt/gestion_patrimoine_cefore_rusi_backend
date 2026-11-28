// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.stocks.dto.request.InventaireStockRequest;
import bi.cefore.rusi.stocks.dto.response.InventaireStockResponse;
import bi.cefore.rusi.stocks.entity.InventaireStock;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour inventaires stock.
 */
@Component
public class InventaireStockMapper implements EntityMapper<InventaireStock, InventaireStockRequest, InventaireStockResponse> {

    @Override
    public InventaireStock toEntity(InventaireStockRequest req) {
        InventaireStock e = new InventaireStock();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEntrepotId() != null) {
            e.setEntrepotId(req.getEntrepotId());
        }
        if (req.getNumeroInventaire() != null) {
            e.setNumeroInventaire(req.getNumeroInventaire());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getTypeInventaire() != null) {
            e.setTypeInventaire(req.getTypeInventaire());
        }
        if (req.getDateReferenceStock() != null) {
            e.setDateReferenceStock(req.getDateReferenceStock());
        }
        if (req.getResponsableId() != null) {
            e.setResponsableId(req.getResponsableId());
        }
        if (req.getControleurId() != null) {
            e.setControleurId(req.getControleurId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getTotalEcartsPositifs() != null) {
            e.setTotalEcartsPositifs(req.getTotalEcartsPositifs());
        }
        if (req.getTotalEcartsNegatifs() != null) {
            e.setTotalEcartsNegatifs(req.getTotalEcartsNegatifs());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(InventaireStock e, InventaireStockRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEntrepotId() != null) {
            e.setEntrepotId(req.getEntrepotId());
        }
        if (req.getNumeroInventaire() != null) {
            e.setNumeroInventaire(req.getNumeroInventaire());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        e.setDateFin(req.getDateFin());
        if (req.getTypeInventaire() != null) {
            e.setTypeInventaire(req.getTypeInventaire());
        }
        if (req.getDateReferenceStock() != null) {
            e.setDateReferenceStock(req.getDateReferenceStock());
        }
        if (req.getResponsableId() != null) {
            e.setResponsableId(req.getResponsableId());
        }
        e.setControleurId(req.getControleurId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getTotalEcartsPositifs() != null) {
            e.setTotalEcartsPositifs(req.getTotalEcartsPositifs());
        }
        if (req.getTotalEcartsNegatifs() != null) {
            e.setTotalEcartsNegatifs(req.getTotalEcartsNegatifs());
        }
        e.setObservation(req.getObservation());
    }

    @Override
    public InventaireStockResponse toResponse(InventaireStock e) {
        InventaireStockResponse r = new InventaireStockResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setEntrepotId(e.getEntrepotId());
        r.setNumeroInventaire(e.getNumeroInventaire());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setTypeInventaire(e.getTypeInventaire());
        r.setDateReferenceStock(e.getDateReferenceStock());
        r.setResponsableId(e.getResponsableId());
        r.setControleurId(e.getControleurId());
        r.setStatut(e.getStatut());
        r.setTotalEcartsPositifs(e.getTotalEcartsPositifs());
        r.setTotalEcartsNegatifs(e.getTotalEcartsNegatifs());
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
    public OptionResponse toOption(InventaireStock e) {
        return new OptionResponse(e.getId(), e.getNumeroInventaire(), e.getNumeroInventaire());
    }

    @Override
    public void applyDefaults(InventaireStock e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateDebut() == null) {
            e.setDateDebut(LocalDateTime.now());
        }
        if (e.getDateReferenceStock() == null) {
            e.setDateReferenceStock(LocalDateTime.now());
        }
        if (e.getNumeroInventaire() == null || e.getNumeroInventaire().isBlank()) {
            e.setNumeroInventaire(ctx.prochainNumero("inventaires_stock"));
        }
    }

    @Override
    public String statutOf(InventaireStock e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(InventaireStock e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(InventaireStock e) {
        return e.getEntiteId();
    }
}
