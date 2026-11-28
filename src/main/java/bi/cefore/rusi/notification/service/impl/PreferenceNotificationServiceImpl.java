// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.notification.service.impl;

import bi.cefore.rusi.notification.dto.request.PreferenceNotificationRequest;
import bi.cefore.rusi.notification.dto.response.PreferenceNotificationResponse;
import bi.cefore.rusi.notification.entity.PreferenceNotification;
import bi.cefore.rusi.notification.mapper.PreferenceNotificationMapper;
import bi.cefore.rusi.notification.repository.PreferenceNotificationRepository;
import bi.cefore.rusi.notification.service.PreferenceNotificationService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de préférences notifications (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class PreferenceNotificationServiceImpl extends AbstractCrudService<PreferenceNotification, PreferenceNotificationRequest, PreferenceNotificationResponse> implements PreferenceNotificationService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("preferences_notifications", "notification", "PREFERENCES_NOTIFICATIONS")
            .search("typeEvenement", "module", "canal", "frequence")
            .field("utilisateurId", FieldType.LONG)
            .field("typeEvenement", FieldType.STRING)
            .field("module", FieldType.STRING)
            .field("canal", FieldType.STRING)
            .field("estActive", FieldType.BOOLEAN)
            .field("recevoirImmediatement", FieldType.BOOLEAN)
            .field("frequence", FieldType.STRING)
            .field("heureDebut", FieldType.TIME)
            .field("heureFin", FieldType.TIME)
            .build();

    public PreferenceNotificationServiceImpl(PreferenceNotificationRepository repository, PreferenceNotificationMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
