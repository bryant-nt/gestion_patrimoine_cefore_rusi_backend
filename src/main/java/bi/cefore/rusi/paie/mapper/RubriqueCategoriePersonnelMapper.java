// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.RubriqueCategoriePersonnelRequest;
import bi.cefore.rusi.paie.dto.response.RubriqueCategoriePersonnelResponse;
import bi.cefore.rusi.paie.entity.RubriqueCategoriePersonnel;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour rubriques catégories personnel.
 */
@Component
public class RubriqueCategoriePersonnelMapper implements EntityMapper<RubriqueCategoriePersonnel, RubriqueCategoriePersonnelRequest, RubriqueCategoriePersonnelResponse> {

    @Override
    public RubriqueCategoriePersonnel toEntity(RubriqueCategoriePersonnelRequest req) {
        RubriqueCategoriePersonnel e = new RubriqueCategoriePersonnel();
        if (req.getRubriqueId() != null) {
            e.setRubriqueId(req.getRubriqueId());
        }
        if (req.getCategoriePersonnelId() != null) {
            e.setCategoriePersonnelId(req.getCategoriePersonnelId());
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
    public void updateEntity(RubriqueCategoriePersonnel e, RubriqueCategoriePersonnelRequest req) {
        if (req.getRubriqueId() != null) {
            e.setRubriqueId(req.getRubriqueId());
        }
        if (req.getCategoriePersonnelId() != null) {
            e.setCategoriePersonnelId(req.getCategoriePersonnelId());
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
    public RubriqueCategoriePersonnelResponse toResponse(RubriqueCategoriePersonnel e) {
        RubriqueCategoriePersonnelResponse r = new RubriqueCategoriePersonnelResponse();
        r.setId(e.getId());
        r.setRubriqueId(e.getRubriqueId());
        r.setCategoriePersonnelId(e.getCategoriePersonnelId());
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
    public OptionResponse toOption(RubriqueCategoriePersonnel e) {
        return new OptionResponse(e.getId(), null, "#" + e.getId());
    }

    @Override
    public void applyDefaults(RubriqueCategoriePersonnel e, AutoFillContext ctx) {

    }
}
