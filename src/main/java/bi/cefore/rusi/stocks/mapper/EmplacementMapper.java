// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.stocks.dto.request.EmplacementRequest;
import bi.cefore.rusi.stocks.dto.response.EmplacementResponse;
import bi.cefore.rusi.stocks.entity.Emplacement;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour emplacements.
 */
@Component
public class EmplacementMapper implements EntityMapper<Emplacement, EmplacementRequest, EmplacementResponse> {

    @Override
    public Emplacement toEntity(EmplacementRequest req) {
        Emplacement e = new Emplacement();
        if (req.getEntrepotId() != null) {
            e.setEntrepotId(req.getEntrepotId());
        }
        if (req.getEmplacementParentId() != null) {
            e.setEmplacementParentId(req.getEmplacementParentId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeEmplacement() != null) {
            e.setTypeEmplacement(req.getTypeEmplacement());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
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
    public void updateEntity(Emplacement e, EmplacementRequest req) {
        if (req.getEntrepotId() != null) {
            e.setEntrepotId(req.getEntrepotId());
        }
        e.setEmplacementParentId(req.getEmplacementParentId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setTypeEmplacement(req.getTypeEmplacement());
        e.setDescription(req.getDescription());
        e.setCapaciteMaximale(req.getCapaciteMaximale());
        e.setUniteCapaciteId(req.getUniteCapaciteId());
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
    }

    @Override
    public EmplacementResponse toResponse(Emplacement e) {
        EmplacementResponse r = new EmplacementResponse();
        r.setId(e.getId());
        r.setEntrepotId(e.getEntrepotId());
        r.setEmplacementParentId(e.getEmplacementParentId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setTypeEmplacement(e.getTypeEmplacement());
        r.setDescription(e.getDescription());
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
    public OptionResponse toOption(Emplacement e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(Emplacement e, AutoFillContext ctx) {

    }
}
