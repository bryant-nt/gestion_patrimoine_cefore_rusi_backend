// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.RubriqueTypeContratRequest;
import bi.cefore.rusi.paie.dto.response.RubriqueTypeContratResponse;
import bi.cefore.rusi.paie.entity.RubriqueTypeContrat;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour rubriques types contrats.
 */
@Component
public class RubriqueTypeContratMapper implements EntityMapper<RubriqueTypeContrat, RubriqueTypeContratRequest, RubriqueTypeContratResponse> {

    @Override
    public RubriqueTypeContrat toEntity(RubriqueTypeContratRequest req) {
        RubriqueTypeContrat e = new RubriqueTypeContrat();
        if (req.getRubriqueId() != null) {
            e.setRubriqueId(req.getRubriqueId());
        }
        if (req.getTypeContratId() != null) {
            e.setTypeContratId(req.getTypeContratId());
        }
        if (req.getMontantDefaut() != null) {
            e.setMontantDefaut(req.getMontantDefaut());
        }
        if (req.getTauxDefaut() != null) {
            e.setTauxDefaut(req.getTauxDefaut());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getEstObligatoire() != null) {
            e.setEstObligatoire(req.getEstObligatoire());
        }
        return e;
    }

    @Override
    public void updateEntity(RubriqueTypeContrat e, RubriqueTypeContratRequest req) {
        if (req.getRubriqueId() != null) {
            e.setRubriqueId(req.getRubriqueId());
        }
        if (req.getTypeContratId() != null) {
            e.setTypeContratId(req.getTypeContratId());
        }
        e.setMontantDefaut(req.getMontantDefaut());
        e.setTauxDefaut(req.getTauxDefaut());
        e.setDateDebut(req.getDateDebut());
        e.setDateFin(req.getDateFin());
        if (req.getEstObligatoire() != null) {
            e.setEstObligatoire(req.getEstObligatoire());
        }
    }

    @Override
    public RubriqueTypeContratResponse toResponse(RubriqueTypeContrat e) {
        RubriqueTypeContratResponse r = new RubriqueTypeContratResponse();
        r.setId(e.getId());
        r.setRubriqueId(e.getRubriqueId());
        r.setTypeContratId(e.getTypeContratId());
        r.setMontantDefaut(e.getMontantDefaut());
        r.setTauxDefaut(e.getTauxDefaut());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setEstObligatoire(e.getEstObligatoire());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(RubriqueTypeContrat e) {
        return new OptionResponse(e.getId(), null, "#" + e.getId());
    }

    @Override
    public void applyDefaults(RubriqueTypeContrat e, AutoFillContext ctx) {

    }
}
