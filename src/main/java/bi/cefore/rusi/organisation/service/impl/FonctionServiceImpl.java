// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.organisation.service.impl;

import bi.cefore.rusi.organisation.dto.request.FonctionRequest;
import bi.cefore.rusi.organisation.dto.response.FonctionResponse;
import bi.cefore.rusi.organisation.entity.Fonction;
import bi.cefore.rusi.organisation.mapper.FonctionMapper;
import bi.cefore.rusi.organisation.repository.FonctionRepository;
import bi.cefore.rusi.organisation.service.FonctionService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de fonctions (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class FonctionServiceImpl extends AbstractCrudService<Fonction, FonctionRequest, FonctionResponse> implements FonctionService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("fonctions", "organisation", "FONCTIONS")
            .search("code", "libelle", "statut")
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles()
            .build();

    public FonctionServiceImpl(FonctionRepository repository, FonctionMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
