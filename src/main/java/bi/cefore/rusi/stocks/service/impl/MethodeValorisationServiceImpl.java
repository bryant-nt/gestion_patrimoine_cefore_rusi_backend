// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.service.impl;

import bi.cefore.rusi.stocks.dto.request.MethodeValorisationRequest;
import bi.cefore.rusi.stocks.dto.response.MethodeValorisationResponse;
import bi.cefore.rusi.stocks.entity.MethodeValorisation;
import bi.cefore.rusi.stocks.mapper.MethodeValorisationMapper;
import bi.cefore.rusi.stocks.repository.MethodeValorisationRepository;
import bi.cefore.rusi.stocks.service.MethodeValorisationService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de méthodes valorisation (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class MethodeValorisationServiceImpl extends AbstractCrudService<MethodeValorisation, MethodeValorisationRequest, MethodeValorisationResponse> implements MethodeValorisationService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("methodes_valorisation", "stocks", "METHODES_VALORISATION")
            .search("code", "libelle", "methode")
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("methode", FieldType.STRING)
            .field("estMethodeParDefaut", FieldType.BOOLEAN)
            .field("estActive", FieldType.BOOLEAN)
            .build();

    public MethodeValorisationServiceImpl(MethodeValorisationRepository repository, MethodeValorisationMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
