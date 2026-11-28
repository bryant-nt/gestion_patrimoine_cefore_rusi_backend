// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.service.impl;

import bi.cefore.rusi.organisation.dto.request.ResponsabiliteRequest;
import bi.cefore.rusi.organisation.dto.response.ResponsabiliteResponse;
import bi.cefore.rusi.organisation.entity.Responsabilite;
import bi.cefore.rusi.organisation.mapper.ResponsabiliteMapper;
import bi.cefore.rusi.organisation.repository.ResponsabiliteRepository;
import bi.cefore.rusi.organisation.service.ResponsabiliteService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de responsabilités (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ResponsabiliteServiceImpl extends AbstractCrudService<Responsabilite, ResponsabiliteRequest, ResponsabiliteResponse> implements ResponsabiliteService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("responsabilites", "organisation", "RESPONSABILITES")
            .entite("entiteId")
            .search("code", "libelle", "statut")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles()
            .build();

    public ResponsabiliteServiceImpl(ResponsabiliteRepository repository, ResponsabiliteMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
