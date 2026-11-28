// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.service.impl;

import bi.cefore.rusi.organisation.dto.request.EntiteRequest;
import bi.cefore.rusi.organisation.dto.response.EntiteResponse;
import bi.cefore.rusi.organisation.entity.Entite;
import bi.cefore.rusi.organisation.mapper.EntiteMapper;
import bi.cefore.rusi.organisation.repository.EntiteRepository;
import bi.cefore.rusi.organisation.service.EntiteService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de entités (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class EntiteServiceImpl extends AbstractCrudService<Entite, EntiteRequest, EntiteResponse> implements EntiteService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("entites", "organisation", "ENTITES")
            .search("code", "nom", "sigle", "typeEntite", "adresse", "telephone", "email", "statut")
            .field("organisationId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("nom", FieldType.STRING)
            .field("sigle", FieldType.STRING)
            .field("typeEntite", FieldType.STRING)
            .field("entiteParentId", FieldType.LONG)
            .field("adresse", FieldType.STRING)
            .field("telephone", FieldType.STRING)
            .field("email", FieldType.STRING)
            .field("deviseBaseId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles()
            .build();

    public EntiteServiceImpl(EntiteRepository repository, EntiteMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
