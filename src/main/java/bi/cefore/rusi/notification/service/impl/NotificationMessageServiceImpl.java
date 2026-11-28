// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.notification.service.impl;

import bi.cefore.rusi.notification.dto.request.NotificationMessageRequest;
import bi.cefore.rusi.notification.dto.response.NotificationMessageResponse;
import bi.cefore.rusi.notification.entity.NotificationMessage;
import bi.cefore.rusi.notification.mapper.NotificationMessageMapper;
import bi.cefore.rusi.notification.repository.NotificationMessageRepository;
import bi.cefore.rusi.notification.service.NotificationMessageService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de notifications (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class NotificationMessageServiceImpl extends AbstractCrudService<NotificationMessage, NotificationMessageRequest, NotificationMessageResponse> implements NotificationMessageService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("notifications", "notification", "NOTIFICATIONS")
            .entite("entiteId")
            .search("typeNotification", "canal", "titre", "lienInterne", "statutEnvoi", "referenceExterne")
            .field("entiteId", FieldType.LONG)
            .field("alerteId", FieldType.LONG)
            .field("utilisateurId", FieldType.LONG)
            .field("typeNotification", FieldType.STRING)
            .field("canal", FieldType.STRING)
            .field("titre", FieldType.STRING)
            .field("message", FieldType.STRING)
            .field("lienInterne", FieldType.STRING)
            .field("statutEnvoi", FieldType.STRING)
            .field("nombreTentatives", FieldType.INTEGER)
            .field("datePlanifiee", FieldType.DATETIME)
            .field("dateEnvoi", FieldType.DATETIME)
            .field("dateLecture", FieldType.DATETIME)
            .field("erreurEnvoi", FieldType.STRING)
            .field("referenceExterne", FieldType.STRING)
            .build();

    public NotificationMessageServiceImpl(NotificationMessageRepository repository, NotificationMessageMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
