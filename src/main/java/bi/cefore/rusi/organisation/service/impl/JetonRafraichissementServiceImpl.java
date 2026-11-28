// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.service.impl;

import bi.cefore.rusi.organisation.dto.request.JetonRafraichissementRequest;
import bi.cefore.rusi.organisation.dto.response.JetonRafraichissementResponse;
import bi.cefore.rusi.organisation.entity.JetonRafraichissement;
import bi.cefore.rusi.organisation.mapper.JetonRafraichissementMapper;
import bi.cefore.rusi.organisation.repository.JetonRafraichissementRepository;
import bi.cefore.rusi.organisation.service.JetonRafraichissementService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de jetons rafraîchissement (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class JetonRafraichissementServiceImpl extends AbstractCrudService<JetonRafraichissement, JetonRafraichissementRequest, JetonRafraichissementResponse> implements JetonRafraichissementService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("jetons_rafraichissement", "organisation", "JETONS_RAFRAICHISSEMENT")
            .search("adresseIp")
            .field("utilisateurId", FieldType.LONG)
            .field("sessionUtilisateurId", FieldType.LONG)
            .field("jetonHash", FieldType.STRING)
            .field("dateCreation", FieldType.DATETIME)
            .field("dateExpiration", FieldType.DATETIME)
            .field("dateRevocation", FieldType.DATETIME)
            .field("remplaceParId", FieldType.LONG)
            .field("adresseIp", FieldType.STRING)
            .lectureSeule()
            .sensible()
            .build();

    public JetonRafraichissementServiceImpl(JetonRafraichissementRepository repository, JetonRafraichissementMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
