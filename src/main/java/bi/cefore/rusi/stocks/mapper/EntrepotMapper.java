// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.stocks.dto.request.EntrepotRequest;
import bi.cefore.rusi.stocks.dto.response.EntrepotResponse;
import bi.cefore.rusi.stocks.entity.Entrepot;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour entrepôts.
 */
@Component
public class EntrepotMapper implements EntityMapper<Entrepot, EntrepotRequest, EntrepotResponse> {

    @Override
    public Entrepot toEntity(EntrepotRequest req) {
        Entrepot e = new Entrepot();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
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
        if (req.getTypeEntrepot() != null) {
            e.setTypeEntrepot(req.getTypeEntrepot());
        }
        if (req.getAdresse() != null) {
            e.setAdresse(req.getAdresse());
        }
        if (req.getResponsableId() != null) {
            e.setResponsableId(req.getResponsableId());
        }
        if (req.getTelephone() != null) {
            e.setTelephone(req.getTelephone());
        }
        if (req.getCapaciteMaximale() != null) {
            e.setCapaciteMaximale(req.getCapaciteMaximale());
        }
        if (req.getUniteCapaciteId() != null) {
            e.setUniteCapaciteId(req.getUniteCapaciteId());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        return e;
    }

    @Override
    public void updateEntity(Entrepot e, EntrepotRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        e.setTypeEntrepot(req.getTypeEntrepot());
        e.setAdresse(req.getAdresse());
        e.setResponsableId(req.getResponsableId());
        e.setTelephone(req.getTelephone());
        e.setCapaciteMaximale(req.getCapaciteMaximale());
        e.setUniteCapaciteId(req.getUniteCapaciteId());
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
    }

    @Override
    public EntrepotResponse toResponse(Entrepot e) {
        EntrepotResponse r = new EntrepotResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setTypeEntrepot(e.getTypeEntrepot());
        r.setAdresse(e.getAdresse());
        r.setResponsableId(e.getResponsableId());
        r.setTelephone(e.getTelephone());
        r.setCapaciteMaximale(e.getCapaciteMaximale());
        r.setUniteCapaciteId(e.getUniteCapaciteId());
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
    public OptionResponse toOption(Entrepot e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(Entrepot e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(Entrepot e) {
        return e.getEntiteId();
    }
}
