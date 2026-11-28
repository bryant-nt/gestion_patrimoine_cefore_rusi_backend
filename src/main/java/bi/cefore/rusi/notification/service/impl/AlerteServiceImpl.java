// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.notification.service.impl;

import bi.cefore.rusi.notification.dto.request.AlerteRequest;
import bi.cefore.rusi.notification.dto.response.AlerteResponse;
import bi.cefore.rusi.notification.entity.Alerte;
import bi.cefore.rusi.notification.mapper.AlerteMapper;
import bi.cefore.rusi.notification.repository.AlerteRepository;
import bi.cefore.rusi.notification.service.AlerteService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de alertes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class AlerteServiceImpl extends AbstractCrudService<Alerte, AlerteRequest, AlerteResponse> implements AlerteService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("alertes", "notification", "ALERTES")
            .entite("entiteId")
            .search("codeAlerte", "titre", "moduleSource", "tableSource", "niveauGravite", "statut")
            .field("entiteId", FieldType.LONG)
            .field("regleAlerteId", FieldType.LONG)
            .field("codeAlerte", FieldType.STRING)
            .field("titre", FieldType.STRING)
            .field("message", FieldType.STRING)
            .field("moduleSource", FieldType.STRING)
            .field("tableSource", FieldType.STRING)
            .field("enregistrementId", FieldType.LONG)
            .field("niveauGravite", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("destinataireId", FieldType.LONG)
            .field("dateGeneration", FieldType.DATETIME)
            .field("dateLecture", FieldType.DATETIME)
            .field("dateTraitement", FieldType.DATETIME)
            .field("traiteePar", FieldType.LONG)
            .field("commentaireTraitement", FieldType.STRING)
            .field("donneesContexte", FieldType.STRING)
            .statutsVerrouilles()
            .build();

    public AlerteServiceImpl(AlerteRepository repository, AlerteMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
