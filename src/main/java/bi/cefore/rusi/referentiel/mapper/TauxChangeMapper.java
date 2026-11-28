// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.mapper;

import bi.cefore.rusi.referentiel.dto.request.TauxChangeRequest;
import bi.cefore.rusi.referentiel.dto.response.TauxChangeResponse;
import bi.cefore.rusi.referentiel.entity.TauxChange;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour taux change.
 */
@Component
public class TauxChangeMapper implements EntityMapper<TauxChange, TauxChangeRequest, TauxChangeResponse> {

    @Override
    public TauxChange toEntity(TauxChangeRequest req) {
        TauxChange e = new TauxChange();
        if (req.getDeviseSourceId() != null) {
            e.setDeviseSourceId(req.getDeviseSourceId());
        }
        if (req.getDeviseCibleId() != null) {
            e.setDeviseCibleId(req.getDeviseCibleId());
        }
        if (req.getTaux() != null) {
            e.setTaux(req.getTaux());
        }
        if (req.getDateApplication() != null) {
            e.setDateApplication(req.getDateApplication());
        }
        if (req.getSourceTaux() != null) {
            e.setSourceTaux(req.getSourceTaux());
        }
        return e;
    }

    @Override
    public void updateEntity(TauxChange e, TauxChangeRequest req) {
        e.setDeviseSourceId(req.getDeviseSourceId());
        e.setDeviseCibleId(req.getDeviseCibleId());
        if (req.getTaux() != null) {
            e.setTaux(req.getTaux());
        }
        if (req.getDateApplication() != null) {
            e.setDateApplication(req.getDateApplication());
        }
        e.setSourceTaux(req.getSourceTaux());
    }

    @Override
    public TauxChangeResponse toResponse(TauxChange e) {
        TauxChangeResponse r = new TauxChangeResponse();
        r.setId(e.getId());
        r.setDeviseSourceId(e.getDeviseSourceId());
        r.setDeviseCibleId(e.getDeviseCibleId());
        r.setTaux(e.getTaux());
        r.setDateApplication(e.getDateApplication());
        r.setSourceTaux(e.getSourceTaux());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(TauxChange e) {
        return new OptionResponse(e.getId(), null, e.getSourceTaux());
    }

    @Override
    public void applyDefaults(TauxChange e, AutoFillContext ctx) {
        if (e.getDateApplication() == null) {
            e.setDateApplication(java.time.LocalDate.now());
        }
    }
}
