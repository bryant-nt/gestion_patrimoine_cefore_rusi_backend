// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.service.impl;

import bi.cefore.rusi.rh.dto.request.PresenceRequest;
import bi.cefore.rusi.rh.dto.response.PresenceResponse;
import bi.cefore.rusi.rh.entity.Presence;
import bi.cefore.rusi.rh.mapper.PresenceMapper;
import bi.cefore.rusi.rh.repository.PresenceRepository;
import bi.cefore.rusi.rh.service.PresenceService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de présences (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class PresenceServiceImpl extends AbstractCrudService<Presence, PresenceRequest, PresenceResponse> implements PresenceService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("presences", "rh", "PRESENCES")
            .entite("entiteId")
            .search("statut")
            .field("entiteId", FieldType.LONG)
            .field("employeId", FieldType.LONG)
            .field("datePresence", FieldType.DATE)
            .field("horaireId", FieldType.LONG)
            .field("heureArrivee", FieldType.DATETIME)
            .field("heureDepart", FieldType.DATETIME)
            .field("heuresPrevues", FieldType.DECIMAL)
            .field("heuresEffectuees", FieldType.DECIMAL)
            .field("heuresManquantes", FieldType.DECIMAL)
            .field("statut", FieldType.STRING)
            .field("commentaire", FieldType.STRING)
            .field("validePar", FieldType.LONG)
            .statutsVerrouilles()
            .sensible()
            .build();

    public PresenceServiceImpl(PresenceRepository repository, PresenceMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
