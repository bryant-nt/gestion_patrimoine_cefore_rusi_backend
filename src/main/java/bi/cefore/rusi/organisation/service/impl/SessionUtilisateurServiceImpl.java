// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.service.impl;

import bi.cefore.rusi.organisation.dto.request.SessionUtilisateurRequest;
import bi.cefore.rusi.organisation.dto.response.SessionUtilisateurResponse;
import bi.cefore.rusi.organisation.entity.SessionUtilisateur;
import bi.cefore.rusi.organisation.mapper.SessionUtilisateurMapper;
import bi.cefore.rusi.organisation.repository.SessionUtilisateurRepository;
import bi.cefore.rusi.organisation.service.SessionUtilisateurService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de sessions utilisateurs (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class SessionUtilisateurServiceImpl extends AbstractCrudService<SessionUtilisateur, SessionUtilisateurRequest, SessionUtilisateurResponse> implements SessionUtilisateurService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("sessions_utilisateurs", "organisation", "SESSIONS_UTILISATEURS")
            .search("identifiantSession", "adresseIp", "statut")
            .field("utilisateurId", FieldType.LONG)
            .field("identifiantSession", FieldType.STRING)
            .field("adresseIp", FieldType.STRING)
            .field("userAgent", FieldType.STRING)
            .field("dateConnexion", FieldType.DATETIME)
            .field("dateExpiration", FieldType.DATETIME)
            .field("dateDeconnexion", FieldType.DATETIME)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles()
            .lectureSeule()
            .sensible()
            .build();

    public SessionUtilisateurServiceImpl(SessionUtilisateurRepository repository, SessionUtilisateurMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
