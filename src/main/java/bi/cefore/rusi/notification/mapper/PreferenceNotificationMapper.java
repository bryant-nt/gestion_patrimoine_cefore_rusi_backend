// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.notification.mapper;

import bi.cefore.rusi.notification.dto.request.PreferenceNotificationRequest;
import bi.cefore.rusi.notification.dto.response.PreferenceNotificationResponse;
import bi.cefore.rusi.notification.entity.PreferenceNotification;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour préférences notifications.
 */
@Component
public class PreferenceNotificationMapper implements EntityMapper<PreferenceNotification, PreferenceNotificationRequest, PreferenceNotificationResponse> {

    @Override
    public PreferenceNotification toEntity(PreferenceNotificationRequest req) {
        PreferenceNotification e = new PreferenceNotification();
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getTypeEvenement() != null) {
            e.setTypeEvenement(req.getTypeEvenement());
        }
        if (req.getModule() != null) {
            e.setModule(req.getModule());
        }
        if (req.getCanal() != null) {
            e.setCanal(req.getCanal());
        }
        if (req.getEstActive() != null) {
            e.setEstActive(req.getEstActive());
        }
        if (req.getRecevoirImmediatement() != null) {
            e.setRecevoirImmediatement(req.getRecevoirImmediatement());
        }
        if (req.getFrequence() != null) {
            e.setFrequence(req.getFrequence());
        }
        if (req.getHeureDebut() != null) {
            e.setHeureDebut(req.getHeureDebut());
        }
        if (req.getHeureFin() != null) {
            e.setHeureFin(req.getHeureFin());
        }
        return e;
    }

    @Override
    public void updateEntity(PreferenceNotification e, PreferenceNotificationRequest req) {
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getTypeEvenement() != null) {
            e.setTypeEvenement(req.getTypeEvenement());
        }
        e.setModule(req.getModule());
        if (req.getCanal() != null) {
            e.setCanal(req.getCanal());
        }
        if (req.getEstActive() != null) {
            e.setEstActive(req.getEstActive());
        }
        if (req.getRecevoirImmediatement() != null) {
            e.setRecevoirImmediatement(req.getRecevoirImmediatement());
        }
        if (req.getFrequence() != null) {
            e.setFrequence(req.getFrequence());
        }
        e.setHeureDebut(req.getHeureDebut());
        e.setHeureFin(req.getHeureFin());
    }

    @Override
    public PreferenceNotificationResponse toResponse(PreferenceNotification e) {
        PreferenceNotificationResponse r = new PreferenceNotificationResponse();
        r.setId(e.getId());
        r.setUtilisateurId(e.getUtilisateurId());
        r.setTypeEvenement(e.getTypeEvenement());
        r.setModule(e.getModule());
        r.setCanal(e.getCanal());
        r.setEstActive(e.getEstActive());
        r.setRecevoirImmediatement(e.getRecevoirImmediatement());
        r.setFrequence(e.getFrequence());
        r.setHeureDebut(e.getHeureDebut());
        r.setHeureFin(e.getHeureFin());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(PreferenceNotification e) {
        return new OptionResponse(e.getId(), null, e.getTypeEvenement());
    }

    @Override
    public void applyDefaults(PreferenceNotification e, AutoFillContext ctx) {

    }
}
