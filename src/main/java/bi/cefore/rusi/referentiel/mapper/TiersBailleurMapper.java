// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.mapper;

import bi.cefore.rusi.referentiel.dto.request.TiersBailleurRequest;
import bi.cefore.rusi.referentiel.dto.response.TiersBailleurResponse;
import bi.cefore.rusi.referentiel.entity.TiersBailleur;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour tiers bailleurs.
 */
@Component
public class TiersBailleurMapper implements EntityMapper<TiersBailleur, TiersBailleurRequest, TiersBailleurResponse> {

    @Override
    public TiersBailleur toEntity(TiersBailleurRequest req) {
        TiersBailleur e = new TiersBailleur();
        if (req.getTiersId() != null) {
            e.setTiersId(req.getTiersId());
        }
        if (req.getCodeBailleur() != null) {
            e.setCodeBailleur(req.getCodeBailleur());
        }
        if (req.getTypeBailleur() != null) {
            e.setTypeBailleur(req.getTypeBailleur());
        }
        if (req.getPaysOrigine() != null) {
            e.setPaysOrigine(req.getPaysOrigine());
        }
        if (req.getPersonneContact() != null) {
            e.setPersonneContact(req.getPersonneContact());
        }
        if (req.getConditionsFinancement() != null) {
            e.setConditionsFinancement(req.getConditionsFinancement());
        }
        return e;
    }

    @Override
    public void updateEntity(TiersBailleur e, TiersBailleurRequest req) {
        if (req.getTiersId() != null) {
            e.setTiersId(req.getTiersId());
        }
        e.setCodeBailleur(req.getCodeBailleur());
        e.setTypeBailleur(req.getTypeBailleur());
        e.setPaysOrigine(req.getPaysOrigine());
        e.setPersonneContact(req.getPersonneContact());
        e.setConditionsFinancement(req.getConditionsFinancement());
    }

    @Override
    public TiersBailleurResponse toResponse(TiersBailleur e) {
        TiersBailleurResponse r = new TiersBailleurResponse();
        r.setId(e.getId());
        r.setTiersId(e.getTiersId());
        r.setCodeBailleur(e.getCodeBailleur());
        r.setTypeBailleur(e.getTypeBailleur());
        r.setPaysOrigine(e.getPaysOrigine());
        r.setPersonneContact(e.getPersonneContact());
        r.setConditionsFinancement(e.getConditionsFinancement());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(TiersBailleur e) {
        return new OptionResponse(e.getId(), null, e.getCodeBailleur());
    }

    @Override
    public void applyDefaults(TiersBailleur e, AutoFillContext ctx) {

    }
}
