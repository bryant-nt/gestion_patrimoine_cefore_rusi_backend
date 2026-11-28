// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.mapper;

import bi.cefore.rusi.referentiel.dto.request.TiersBeneficiaireRequest;
import bi.cefore.rusi.referentiel.dto.response.TiersBeneficiaireResponse;
import bi.cefore.rusi.referentiel.entity.TiersBeneficiaire;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour tiers bénéficiaires.
 */
@Component
public class TiersBeneficiaireMapper implements EntityMapper<TiersBeneficiaire, TiersBeneficiaireRequest, TiersBeneficiaireResponse> {

    @Override
    public TiersBeneficiaire toEntity(TiersBeneficiaireRequest req) {
        TiersBeneficiaire e = new TiersBeneficiaire();
        if (req.getTiersId() != null) {
            e.setTiersId(req.getTiersId());
        }
        if (req.getCategorieBeneficiaire() != null) {
            e.setCategorieBeneficiaire(req.getCategorieBeneficiaire());
        }
        if (req.getNumeroDossier() != null) {
            e.setNumeroDossier(req.getNumeroDossier());
        }
        if (req.getDateInscription() != null) {
            e.setDateInscription(req.getDateInscription());
        }
        if (req.getStatutBeneficiaire() != null) {
            e.setStatutBeneficiaire(req.getStatutBeneficiaire());
        }
        return e;
    }

    @Override
    public void updateEntity(TiersBeneficiaire e, TiersBeneficiaireRequest req) {
        if (req.getTiersId() != null) {
            e.setTiersId(req.getTiersId());
        }
        e.setCategorieBeneficiaire(req.getCategorieBeneficiaire());
        e.setNumeroDossier(req.getNumeroDossier());
        e.setDateInscription(req.getDateInscription());
        if (req.getStatutBeneficiaire() != null) {
            e.setStatutBeneficiaire(req.getStatutBeneficiaire());
        }
    }

    @Override
    public TiersBeneficiaireResponse toResponse(TiersBeneficiaire e) {
        TiersBeneficiaireResponse r = new TiersBeneficiaireResponse();
        r.setId(e.getId());
        r.setTiersId(e.getTiersId());
        r.setCategorieBeneficiaire(e.getCategorieBeneficiaire());
        r.setNumeroDossier(e.getNumeroDossier());
        r.setDateInscription(e.getDateInscription());
        r.setStatutBeneficiaire(e.getStatutBeneficiaire());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(TiersBeneficiaire e) {
        return new OptionResponse(e.getId(), e.getNumeroDossier(), e.getNumeroDossier());
    }

    @Override
    public void applyDefaults(TiersBeneficiaire e, AutoFillContext ctx) {

    }
}
