// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.service.impl;

import bi.cefore.rusi.organisation.dto.request.PosteRequest;
import bi.cefore.rusi.organisation.dto.response.PosteResponse;
import bi.cefore.rusi.organisation.entity.Poste;
import bi.cefore.rusi.organisation.mapper.PosteMapper;
import bi.cefore.rusi.organisation.repository.PosteRepository;
import bi.cefore.rusi.organisation.service.PosteService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de postes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class PosteServiceImpl extends AbstractCrudService<Poste, PosteRequest, PosteResponse> implements PosteService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("postes", "organisation", "POSTES")
            .entite("entiteId")
            .search("code", "libelle", "statut")
            .field("entiteId", FieldType.LONG)
            .field("serviceId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("niveauHierarchique", FieldType.INTEGER)
            .field("estResponsable", FieldType.BOOLEAN)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles()
            .build();

    public PosteServiceImpl(PosteRepository repository, PosteMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
