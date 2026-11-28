// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.notification.mapper;

import bi.cefore.rusi.notification.dto.request.NotificationMessageRequest;
import bi.cefore.rusi.notification.dto.response.NotificationMessageResponse;
import bi.cefore.rusi.notification.entity.NotificationMessage;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour notifications.
 */
@Component
public class NotificationMessageMapper implements EntityMapper<NotificationMessage, NotificationMessageRequest, NotificationMessageResponse> {

    @Override
    public NotificationMessage toEntity(NotificationMessageRequest req) {
        NotificationMessage e = new NotificationMessage();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getAlerteId() != null) {
            e.setAlerteId(req.getAlerteId());
        }
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getTypeNotification() != null) {
            e.setTypeNotification(req.getTypeNotification());
        }
        if (req.getCanal() != null) {
            e.setCanal(req.getCanal());
        }
        if (req.getTitre() != null) {
            e.setTitre(req.getTitre());
        }
        if (req.getMessage() != null) {
            e.setMessage(req.getMessage());
        }
        if (req.getLienInterne() != null) {
            e.setLienInterne(req.getLienInterne());
        }
        if (req.getStatutEnvoi() != null) {
            e.setStatutEnvoi(req.getStatutEnvoi());
        }
        if (req.getNombreTentatives() != null) {
            e.setNombreTentatives(req.getNombreTentatives());
        }
        if (req.getDatePlanifiee() != null) {
            e.setDatePlanifiee(req.getDatePlanifiee());
        }
        if (req.getDateEnvoi() != null) {
            e.setDateEnvoi(req.getDateEnvoi());
        }
        if (req.getDateLecture() != null) {
            e.setDateLecture(req.getDateLecture());
        }
        if (req.getErreurEnvoi() != null) {
            e.setErreurEnvoi(req.getErreurEnvoi());
        }
        if (req.getReferenceExterne() != null) {
            e.setReferenceExterne(req.getReferenceExterne());
        }
        return e;
    }

    @Override
    public void updateEntity(NotificationMessage e, NotificationMessageRequest req) {
        e.setEntiteId(req.getEntiteId());
        e.setAlerteId(req.getAlerteId());
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getTypeNotification() != null) {
            e.setTypeNotification(req.getTypeNotification());
        }
        if (req.getCanal() != null) {
            e.setCanal(req.getCanal());
        }
        if (req.getTitre() != null) {
            e.setTitre(req.getTitre());
        }
        if (req.getMessage() != null) {
            e.setMessage(req.getMessage());
        }
        e.setLienInterne(req.getLienInterne());
        if (req.getStatutEnvoi() != null) {
            e.setStatutEnvoi(req.getStatutEnvoi());
        }
        if (req.getNombreTentatives() != null) {
            e.setNombreTentatives(req.getNombreTentatives());
        }
        e.setDatePlanifiee(req.getDatePlanifiee());
        e.setDateEnvoi(req.getDateEnvoi());
        e.setDateLecture(req.getDateLecture());
        e.setErreurEnvoi(req.getErreurEnvoi());
        e.setReferenceExterne(req.getReferenceExterne());
    }

    @Override
    public NotificationMessageResponse toResponse(NotificationMessage e) {
        NotificationMessageResponse r = new NotificationMessageResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setAlerteId(e.getAlerteId());
        r.setUtilisateurId(e.getUtilisateurId());
        r.setTypeNotification(e.getTypeNotification());
        r.setCanal(e.getCanal());
        r.setTitre(e.getTitre());
        r.setMessage(e.getMessage());
        r.setLienInterne(e.getLienInterne());
        r.setStatutEnvoi(e.getStatutEnvoi());
        r.setNombreTentatives(e.getNombreTentatives());
        r.setDatePlanifiee(e.getDatePlanifiee());
        r.setDateEnvoi(e.getDateEnvoi());
        r.setDateLecture(e.getDateLecture());
        r.setErreurEnvoi(e.getErreurEnvoi());
        r.setReferenceExterne(e.getReferenceExterne());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(NotificationMessage e) {
        return new OptionResponse(e.getId(), null, e.getTitre());
    }

    @Override
    public void applyDefaults(NotificationMessage e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(NotificationMessage e) {
        return e.getEntiteId();
    }
}
