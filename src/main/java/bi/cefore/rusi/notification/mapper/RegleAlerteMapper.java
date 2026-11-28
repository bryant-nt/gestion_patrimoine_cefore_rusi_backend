// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.notification.mapper;

import bi.cefore.rusi.notification.dto.request.RegleAlerteRequest;
import bi.cefore.rusi.notification.dto.response.RegleAlerteResponse;
import bi.cefore.rusi.notification.entity.RegleAlerte;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.shared.util.JsonUtils;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour règles alertes.
 */
@Component
public class RegleAlerteMapper implements EntityMapper<RegleAlerte, RegleAlerteRequest, RegleAlerteResponse> {

    @Override
    public RegleAlerte toEntity(RegleAlerteRequest req) {
        RegleAlerte e = new RegleAlerte();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getModule() != null) {
            e.setModule(req.getModule());
        }
        if (req.getTypeDeclencheur() != null) {
            e.setTypeDeclencheur(req.getTypeDeclencheur());
        }
        if (req.getEvenementDeclencheur() != null) {
            e.setEvenementDeclencheur(req.getEvenementDeclencheur());
        }
        if (JsonUtils.normaliser(req.getConditionDeclenchement()) != null) {
            e.setConditionDeclenchement(JsonUtils.normaliser(req.getConditionDeclenchement()));
        }
        if (req.getSeuilValeur() != null) {
            e.setSeuilValeur(req.getSeuilValeur());
        }
        if (req.getUniteSeuil() != null) {
            e.setUniteSeuil(req.getUniteSeuil());
        }
        if (req.getFrequenceVerification() != null) {
            e.setFrequenceVerification(req.getFrequenceVerification());
        }
        if (req.getNiveauGravite() != null) {
            e.setNiveauGravite(req.getNiveauGravite());
        }
        if (req.getMessageModele() != null) {
            e.setMessageModele(req.getMessageModele());
        }
        if (JsonUtils.normaliser(req.getCanalNotification()) != null) {
            e.setCanalNotification(JsonUtils.normaliser(req.getCanalNotification()));
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getEstActive() != null) {
            e.setEstActive(req.getEstActive());
        }
        if (req.getCreePar() != null) {
            e.setCreePar(req.getCreePar());
        }
        return e;
    }

    @Override
    public void updateEntity(RegleAlerte e, RegleAlerteRequest req) {
        e.setEntiteId(req.getEntiteId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        e.setDescription(req.getDescription());
        if (req.getModule() != null) {
            e.setModule(req.getModule());
        }
        if (req.getTypeDeclencheur() != null) {
            e.setTypeDeclencheur(req.getTypeDeclencheur());
        }
        e.setEvenementDeclencheur(req.getEvenementDeclencheur());
        e.setConditionDeclenchement(JsonUtils.normaliser(req.getConditionDeclenchement()));
        e.setSeuilValeur(req.getSeuilValeur());
        e.setUniteSeuil(req.getUniteSeuil());
        e.setFrequenceVerification(req.getFrequenceVerification());
        if (req.getNiveauGravite() != null) {
            e.setNiveauGravite(req.getNiveauGravite());
        }
        if (req.getMessageModele() != null) {
            e.setMessageModele(req.getMessageModele());
        }
        e.setCanalNotification(JsonUtils.normaliser(req.getCanalNotification()));
        e.setDateDebut(req.getDateDebut());
        e.setDateFin(req.getDateFin());
        if (req.getEstActive() != null) {
            e.setEstActive(req.getEstActive());
        }
        e.setCreePar(req.getCreePar());
    }

    @Override
    public RegleAlerteResponse toResponse(RegleAlerte e) {
        RegleAlerteResponse r = new RegleAlerteResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setNom(e.getNom());
        r.setDescription(e.getDescription());
        r.setModule(e.getModule());
        r.setTypeDeclencheur(e.getTypeDeclencheur());
        r.setEvenementDeclencheur(e.getEvenementDeclencheur());
        r.setConditionDeclenchement(e.getConditionDeclenchement());
        r.setSeuilValeur(e.getSeuilValeur());
        r.setUniteSeuil(e.getUniteSeuil());
        r.setFrequenceVerification(e.getFrequenceVerification());
        r.setNiveauGravite(e.getNiveauGravite());
        r.setMessageModele(e.getMessageModele());
        r.setCanalNotification(e.getCanalNotification());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setEstActive(e.getEstActive());
        r.setCreePar(e.getCreePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(RegleAlerte e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getNom());
    }

    @Override
    public void applyDefaults(RegleAlerte e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getCreePar() == null) {
            e.setCreePar(ctx.utilisateurId());
        }
    }

    @Override
    public Long entiteOf(RegleAlerte e) {
        return e.getEntiteId();
    }
}
